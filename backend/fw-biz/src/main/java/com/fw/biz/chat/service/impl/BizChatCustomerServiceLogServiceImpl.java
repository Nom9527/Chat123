package com.fw.biz.chat.service.impl;

import com.alibaba.fastjson.JSON;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.fw.biz.chat.entity.*;
import com.fw.biz.chat.dao.BizChatCustomerServiceLogMapper;
import com.fw.biz.chat.request.SendMessageRequest;
import com.fw.biz.chat.response.GroupMessageResponse;
import com.fw.biz.chat.response.GroupQuoteResponse;
import com.fw.biz.chat.response.MessageResponse;
import com.fw.biz.chat.service.BizChatCustomerServiceLogService;
import com.fw.biz.chat.service.BizChatCustomerServiceService;
import com.fw.biz.chat.service.MQService;
import com.fw.biz.dictionary.response.BizSysDictionaryResponse;
import com.fw.biz.dictionary.service.BizSysDictionaryService;
import com.fw.biz.system.entity.BizUserInfo;
import com.fw.biz.system.service.BizUserInfoService;
import com.fw.framework.common.exception.BizException;
import com.fw.framework.common.util.BeanUtil;
import com.fw.framework.mybatis.plus.page.PageInfo;
import com.fw.framework.mybatis.plus.page.PageUtil;
import com.fw.framework.redis.core.RedisUtil;
import com.fw.framework.security.core.util.SecurityUtils;
import com.github.pagehelper.page.PageMethod;
import com.github.yulichang.base.MPJBaseServiceImpl;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;

import java.util.Date;
import java.util.List;
import java.util.Objects;

/**
 * <p>
 * 聊天，客服聊天记录 服务实现类
 * </p>
 *
 * @author allen
 * @since 2024-09-19
 */
@Slf4j
@Service
public class BizChatCustomerServiceLogServiceImpl extends MPJBaseServiceImpl<BizChatCustomerServiceLogMapper, BizChatCustomerServiceLog> implements BizChatCustomerServiceLogService {

    @Lazy
    @Resource
    private BizChatCustomerServiceService bizChatCustomerServiceService;

    @Resource
    private MQService mqService;

    @Resource
    private BizUserInfoService bizUserInfoService;

    @Resource
    private BizSysDictionaryService bizSysDictionaryService;

    @Override
    public PageInfo<MessageResponse> record(Long csId, Long userId, Integer pageNum, Integer limit) {
        BizChatCustomerService chatCustomerService = bizChatCustomerServiceService.findByCsId(csId, userId);
        Long csId1 = chatCustomerService.getCsId();
        LambdaQueryWrapper<BizChatCustomerServiceLog> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(BizChatCustomerServiceLog::getCsId, csId1);
        wrapper.eq(BizChatCustomerServiceLog::getUserId, userId);
        wrapper.orderByDesc(BizChatCustomerServiceLog::getCreateTime);
        PageMethod.startPage(pageNum, limit, "id desc");
        List<BizChatCustomerServiceLog> list = baseMapper.selectList(wrapper);
        //未读数据，全部处理成已读
        baseMapper.readMsg(chatCustomerService.getCsId(), userId, SecurityUtils.getLoginUserId());
        return new PageInfo<>(list, this::build);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public MessageResponse sendMessage(SendMessageRequest request, BizUserInfo userEntity) {
        //1文字 2图片 3语音 4系统消息
        Integer messageType = request.getMessageType();

        BizChatCustomerServiceLog serviceLog = new BizChatCustomerServiceLog();
        if (messageType == 1) {
            serviceLog.setContent(request.getContent());
        } else if (messageType == 2) {
            serviceLog.setContent(request.getUrl());
            serviceLog.setWidth(request.getWidth());
            serviceLog.setHigh(request.getHigh());
        } else {
            serviceLog.setContent(request.getMemeId().toString());
        }
        serviceLog.setMessageType(messageType);
        serviceLog.setCreateTime(new Date());
        serviceLog.setFromNickname(userEntity.getNickName());
        serviceLog.setFromUserId(userEntity.getId());
        serviceLog.setFromUserName(userEntity.getPhone());
        serviceLog.setFromUserPhoto(userEntity.getPhoto());
        serviceLog.setCsId(request.getCsId());

//        BizSysDictionaryResponse dictionaryResponse = bizSysDictionaryService.getValue("cs", "username");
//        String dicValue = dictionaryResponse.getDicValue();
        BizUserInfo info = bizUserInfoService.getByUserId(request.getCsId());
        Long id = info.getId();
        if (!Objects.equals(id, userEntity.getId())) {
            serviceLog.setUserId(userEntity.getId());
        } else {
            serviceLog.setUserId(request.getToUserId());
        }

        BizUserInfo bizUserInfo = bizUserInfoService.getById(request.getToUserId());
        serviceLog.setToUserName(bizUserInfo.getPhone());
        serviceLog.setToNickname(bizUserInfo.getNickName());
        serviceLog.setToUserId(bizUserInfo.getId());
        serviceLog.setToUserPhoto(bizUserInfo.getPhoto());
        serviceLog.setIsRead(false);

        log.info("csId:{},userId:{}", serviceLog.getCsId(), serviceLog.getUserId());
        BizChatCustomerService chatCustomerService = bizChatCustomerServiceService.findByCsId(serviceLog.getCsId(), serviceLog.getUserId());
        chatCustomerService.setLastMsgTime(System.currentTimeMillis());
        if (serviceLog.getCsId() != userEntity.getId()) {
            if (chatCustomerService.getNoSpeaking()) {
                throw new BizException(-1, "禁言中");
            }
        }
        if (chatCustomerService.getIsDelete()) {
            chatCustomerService.setIsDelete(false);
        }
        bizChatCustomerServiceService.updateById(chatCustomerService);

        Long recoverId = request.getRecoverId();
        if (recoverId != null) {
            BizChatCustomerServiceLog roomLogEntity = baseMapper.selectById(request.getRecoverId());
            serviceLog.setRecoverContent(roomLogEntity.getContent());
            serviceLog.setRecoverContentType(roomLogEntity.getMessageType());
            serviceLog.setRecoverId(recoverId);
        }
        baseMapper.insert(serviceLog);

        //发送消息 到 redis 队列
        MessageResponse groupMessageVo = new MessageResponse();
        groupMessageVo.setMsgId(serviceLog.getId());
        groupMessageVo.setContent(serviceLog.getContent());
        groupMessageVo.setRole(3);
        groupMessageVo.setSendTime(serviceLog.getCreateTime().getTime());
        groupMessageVo.setFromUserId(serviceLog.getFromUserId());
        groupMessageVo.setFromUserNickName(serviceLog.getFromNickname());
        groupMessageVo.setFromUserPhoto(serviceLog.getFromUserPhoto());
        groupMessageVo.setMessageType(serviceLog.getMessageType());
        groupMessageVo.setWidth(serviceLog.getWidth());
        groupMessageVo.setHigh(serviceLog.getHigh());
        groupMessageVo.setToUserName(bizUserInfo.getUserName());
        groupMessageVo.setToNickname(bizUserInfo.getNickName());
        groupMessageVo.setToUserId(bizUserInfo.getId());

        if (recoverId != null) {
            GroupQuoteResponse quote = new GroupQuoteResponse();
            BizChatCustomerServiceLog logEntity = baseMapper.selectById(recoverId);
            if (logEntity != null) {
                quote.setMsgId(recoverId);
                quote.setStatus(1);
                quote.setFromUserId(logEntity.getFromUserId());
                quote.setFromName(logEntity.getFromNickname());
                quote.setType(logEntity.getMessageType());
                // 1文字 2图片 3语音 4系统消息
                Integer contentType = logEntity.getMessageType();
                if (contentType == 1 || contentType == 4) {
                    GroupQuoteResponse.TextMsgBody textMsgBody = new GroupQuoteResponse.TextMsgBody();
                    textMsgBody.setContent(logEntity.getContent());
                    quote.setBody(textMsgBody);
                } else if (contentType == 2) {
                    GroupQuoteResponse.ImageMsgBody imageMsgBody = new GroupQuoteResponse.ImageMsgBody();
                    imageMsgBody.setContent(logEntity.getContent());
                    imageMsgBody.setHigh(logEntity.getHigh());
                    imageMsgBody.setWidth(logEntity.getWidth());
                    imageMsgBody.setUrl(logEntity.getContent());
                    quote.setBody(imageMsgBody);
                }
                groupMessageVo.setQuote(quote);
            }
        }
        mqService.produceChatUserMsg(JSON.toJSONString(groupMessageVo));

        RedisUtil.set("chat:user:send:message:limit:" + userEntity.getId(), "1", 3);

        return groupMessageVo;
    }

    @Override
    public Integer countUnreadNum(Long csId, Long userId, Long toUserId) {
        LambdaQueryWrapper<BizChatCustomerServiceLog> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(BizChatCustomerServiceLog::getCsId, csId);
        wrapper.eq(BizChatCustomerServiceLog::getUserId, userId);
        wrapper.eq(BizChatCustomerServiceLog::getToUserId, toUserId);
        wrapper.eq(BizChatCustomerServiceLog::getIsRead, false);
        return baseMapper.selectCount(wrapper).intValue();
    }

    private MessageResponse build(BizChatCustomerServiceLog log) {
        MessageResponse bizUserResponse = BeanUtil.copyProperties(log, MessageResponse.class);
        bizUserResponse.setMsgId(log.getId());
        bizUserResponse.setFromUserNickName(log.getFromNickname());
        bizUserResponse.setToUserName(log.getToUserName());
        bizUserResponse.setSysInfoType(0);
        bizUserResponse.setRole(3);
        bizUserResponse.setSendTime(log.getCreateTime().getTime());

        Long recoverId = log.getRecoverId();
        if (recoverId != null) {
            GroupQuoteResponse quote = new GroupQuoteResponse();
            BizChatCustomerServiceLog customerServiceLog = baseMapper.selectById(recoverId);
            if (customerServiceLog != null) {
                quote.setMsgId(recoverId);
                quote.setStatus(1);
                quote.setFromUserId(customerServiceLog.getFromUserId());
                quote.setFromName(customerServiceLog.getFromNickname());
                quote.setType(customerServiceLog.getMessageType());
                // 1文字 2图片 3语音 4系统消息
                Integer contentType = customerServiceLog.getMessageType();
                if (contentType == 1 || contentType == 4) {
                    GroupQuoteResponse.TextMsgBody textMsgBody = new GroupQuoteResponse.TextMsgBody();
                    textMsgBody.setContent(customerServiceLog.getContent());
                    quote.setBody(textMsgBody);
                } else if (contentType == 2) {
                    GroupQuoteResponse.ImageMsgBody imageMsgBody = new GroupQuoteResponse.ImageMsgBody();
                    imageMsgBody.setContent(customerServiceLog.getContent());
                    imageMsgBody.setHigh(customerServiceLog.getHigh());
                    imageMsgBody.setWidth(customerServiceLog.getWidth());
                    imageMsgBody.setUrl(customerServiceLog.getContent());
                    quote.setBody(imageMsgBody);
                }
                bizUserResponse.setQuote(quote);
            }
        }

        return bizUserResponse;
    }

}
