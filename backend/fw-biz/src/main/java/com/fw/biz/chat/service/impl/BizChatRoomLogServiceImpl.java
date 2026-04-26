package com.fw.biz.chat.service.impl;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson2.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.fw.biz.chat.entity.*;
import com.fw.biz.chat.dao.BizChatRoomLogMapper;
import com.fw.biz.chat.request.SendGroupMessageRequest;
import com.fw.biz.chat.response.GroupMessageResponse;
import com.fw.biz.chat.response.GroupQuoteResponse;
import com.fw.biz.chat.service.*;
import com.fw.biz.system.entity.BizUserInfo;
import com.fw.biz.system.service.BizUserInfoService;
import com.fw.framework.common.exception.BizException;
import com.fw.framework.common.exception.ErrorCode;
import com.fw.framework.common.exception.ExceptionTool;
import com.fw.framework.common.util.DateUtils;
import com.fw.framework.mybatis.plus.page.PageInfo;
import com.fw.framework.redis.core.RedisUtil;
import com.github.yulichang.base.MPJBaseServiceImpl;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/**
 * <p>
 * 聊天记录 服务实现类
 * </p>
 *
 * @author allen
 * @since 2024-08-21
 */
@Slf4j
@Service
public class BizChatRoomLogServiceImpl extends MPJBaseServiceImpl<BizChatRoomLogMapper, BizChatRoomLog> implements BizChatRoomLogService {

    @Resource
    private BizChatRoomUserService bizChatRoomUserService;

    @Resource
    private BizChatRoomOperatorLogService bizChatRoomOperatorLogService;

    @Resource
    private BizChatRoomConfigService bizChatRoomConfigService;

    @Resource
    private BizChatRoomKeywordService bizChatRoomKeywordService;

    @Resource
    private BizUserInfoService bizUserInfoService;

    @Resource
    private MQService mqService;


    @Transactional(rollbackFor = Exception.class)
    @Override
    public void deleteByFromUserId(Long fromUserId, BizUserInfo userEntity) {
        LambdaQueryWrapper<BizChatRoomLog> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(BizChatRoomLog::getFromUserId, fromUserId);
        List<BizChatRoomLog> chatRoomLogEntities = baseMapper.selectList(wrapper);
        if (!CollectionUtils.isEmpty(chatRoomLogEntities)) {
            for (BizChatRoomLog logEntity : chatRoomLogEntities) {
                deleteByMsgId(logEntity.getId(), userEntity);
            }
        }
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void deleteByMsgId(Long msgId, BizUserInfo userEntity) {
        BizChatRoomLog chatRoomLogEntity = baseMapper.selectById(msgId);
        if (chatRoomLogEntity == null) {
            return;
        }
        BizChatRoomOperatorLog logEntity = new BizChatRoomOperatorLog();
        logEntity.setUserId(chatRoomLogEntity.getId());
        logEntity.setNickname(chatRoomLogEntity.getFromNickname());
        logEntity.setUserName(chatRoomLogEntity.getFromUserName());
        logEntity.setType(1);
        logEntity.setChatType(chatRoomLogEntity.getType());
        //内容类型 1文字 2图片 3语音 4系统消息
        Integer contentType = chatRoomLogEntity.getContentType();
        if (contentType == 1 || contentType == 4) {
            logEntity.setOperatorContent("删除用户[" + chatRoomLogEntity.getFromNickname() + "]的聊天内容[" + chatRoomLogEntity.getContent() + "]");
        } else {
            logEntity.setOperatorContent("删除用户[" + chatRoomLogEntity.getFromNickname() + "]的聊天内容");
        }
        logEntity.setOperatorId(userEntity.getId());
        logEntity.setOperatorName(userEntity.getNickName());
        logEntity.setContent(chatRoomLogEntity.getContent());
        logEntity.setTitleId(msgId);
        logEntity.setContentType(chatRoomLogEntity.getContentType());
        logEntity.setCreateTime(System.currentTimeMillis());
        bizChatRoomOperatorLogService.save(logEntity);
        baseMapper.deleteById(msgId);
        //推送消息
        JSONObject jsonObject = new JSONObject();
        jsonObject.put("deleteType", "1");
        jsonObject.put("userId", chatRoomLogEntity.getFromUserId());
        jsonObject.put("msgId", msgId);
        mqService.produceChatGroupDeleteMsg(jsonObject.toJSONString());
    }

    @Override
    public PageInfo<GroupMessageResponse> pl(Long groupId, Integer page, Integer limit) {
        //开始索引
        Integer beginIndex = (page - 1) * limit;
        List<BizChatRoomLog> pl = baseMapper.pl(groupId, beginIndex, limit);
        Integer count = baseMapper.count(groupId);
        if (count == 0) {
            return new PageInfo<>(page, 0, limit, null);
        }
        List<GroupMessageResponse> vos = new ArrayList<>();
        for (BizChatRoomLog logEntity : pl) {
            BizChatRoomUser roomUserEntity = bizChatRoomUserService.findByUserId(logEntity.getFromUserId());
            BizUserInfo bizUserInfo = bizUserInfoService.getByUserId(logEntity.getFromUserId());
            GroupMessageResponse messageVo = new GroupMessageResponse();
            messageVo.setFromUserId(logEntity.getFromUserId());
            messageVo.setFromUserNickName(logEntity.getFromNickname());
            messageVo.setFromUserPhoto(logEntity.getFromUserPhoto());

            String blackListType = roomUserEntity.getBlackListType();
            messageVo.setNoSpeaking(StringUtils.isNotBlank(blackListType));
            if (bizUserInfo == null) {
                messageVo.setFromUserName("");
            } else {
                messageVo.setFromUserName(StringUtils.isNotBlank(bizUserInfo.getPhone()) ? bizUserInfo.getPhone() : bizUserInfo.getUserName());
            }
            messageVo.setGroupId(logEntity.getGroupId());
            messageVo.setMsgId(logEntity.getId());
            messageVo.setContent(logEntity.getContent());
            messageVo.setSendTime(logEntity.getCreateTime());
            messageVo.setRole(logEntity.getFromUserId() == -1 ? 99 : (logEntity.getContentType() == 4 ? 99 : (roomUserEntity.getManage() == 1 ? 1 : 2)));
            messageVo.setSysInfoType(logEntity.getSysInfoType());
            messageVo.setMessageType(logEntity.getContentType());
            messageVo.setWidth(logEntity.getWidth());
            messageVo.setHigh(logEntity.getHigh());
            messageVo.setGroupType(logEntity.getType());
            if (logEntity.getFromUserId() != -1) {
                messageVo.setHonor(roomUserEntity.getHonor());
            }

            Long recoverId = logEntity.getRecoverId();
            if (recoverId != null) {
                GroupQuoteResponse quote = new GroupQuoteResponse();
                BizChatRoomLog chatRoomLogEntity = baseMapper.selectById(recoverId);
                if (chatRoomLogEntity != null) {
                    quote.setMsgId(recoverId);
                    quote.setStatus(1);
                    quote.setFromUserId(chatRoomLogEntity.getFromUserId());
                    quote.setFromName(chatRoomLogEntity.getFromNickname());
                    quote.setType(chatRoomLogEntity.getContentType());
                    // 1文字 2图片 3语音 4系统消息
                    Integer contentType = chatRoomLogEntity.getContentType();
                    if (contentType == 1 || contentType == 4) {
                        GroupQuoteResponse.TextMsgBody textMsgBody = new GroupQuoteResponse.TextMsgBody();
                        textMsgBody.setContent(chatRoomLogEntity.getContent());
                        quote.setBody(textMsgBody);
                    } else if (contentType == 2) {
                        GroupQuoteResponse.ImageMsgBody imageMsgBody = new GroupQuoteResponse.ImageMsgBody();
                        imageMsgBody.setContent(chatRoomLogEntity.getContent());
                        imageMsgBody.setHigh(chatRoomLogEntity.getHigh());
                        imageMsgBody.setWidth(chatRoomLogEntity.getWidth());
                        imageMsgBody.setUrl(chatRoomLogEntity.getContent());
                        quote.setBody(imageMsgBody);
                    }
                    messageVo.setQuote(quote);
                }
            }
            vos.add(messageVo);
        }
        return new PageInfo<>(page, count, limit, vos);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public GroupMessageResponse sendMessage(SendGroupMessageRequest sendGroupMessageDto, BizUserInfo userEntity) {
//        String s = RedisUtil.get("chat:group:send:message:limit:" + userEntity.getId());
//        if (StringUtils.isNotBlank(s)) {
//            throw new BizException(-1, "发言频繁");
//        }

        //1文字 2图片 3语音 4系统消息
        Integer messageType = sendGroupMessageDto.getMessageType();

        BizChatRoomConfig chatRoomConfigEntity = bizChatRoomConfigService.getById(sendGroupMessageDto.getGroupId());
        if (chatRoomConfigEntity == null) {
            log.info("未查询到聊天室...");
            throw new BizException(-1, "参数错误");
        }
        BizChatRoomUser roomUserEntity = bizChatRoomUserService.findByUserId(userEntity.getId());
        Byte manage = roomUserEntity.getManage();

        Boolean prohibitSpeak = chatRoomConfigEntity.getProhibitSpeak();
        if (prohibitSpeak && manage != 1) {
            throw new BizException(-1, "禁言中");
        }

        String blackList = roomUserEntity.getBlackListType();
        if (StringUtils.isNotBlank(blackList) && blackList.contains(chatRoomConfigEntity.getType().toString())) {
            throw new BizException(-1, "禁言中");
        }

        if (messageType == 2 && manage != 1) {
            throw new BizException(-1, "非管理员,不能发生图片");
        }


        if (messageType == 1) {
            List<BizChatRoomKeyword> all = bizChatRoomKeywordService.getAll(sendGroupMessageDto.getGroupType());
            if (!CollectionUtils.isEmpty(all)) {
                String content = sendGroupMessageDto.getContent();
                for (BizChatRoomKeyword keywordEntity : all) {
                    String keyword = keywordEntity.getContent();
                    String[] split = keyword.split(",");
                    for (String data : split) {
                        content = content.replaceAll(data, "***");
                    }
                }
                sendGroupMessageDto.setContent(content);
            }
        }

        BizChatRoomLog chatRoomLogEntity = new BizChatRoomLog();
        if (messageType == 1) {
            chatRoomLogEntity.setContent(sendGroupMessageDto.getContent());
        } else if (messageType == 2) {
            chatRoomLogEntity.setContent(sendGroupMessageDto.getUrl());
            chatRoomLogEntity.setWidth(sendGroupMessageDto.getWidth());
            chatRoomLogEntity.setHigh(sendGroupMessageDto.getHigh());
        } else {
            chatRoomLogEntity.setContent(sendGroupMessageDto.getMemeId().toString());
        }
        chatRoomLogEntity.setGroupId(sendGroupMessageDto.getGroupId());
        chatRoomLogEntity.setType(sendGroupMessageDto.getGroupType());
        chatRoomLogEntity.setContentType(messageType);
        chatRoomLogEntity.setCreateTime(System.currentTimeMillis());
        chatRoomLogEntity.setDeleted(0);
        chatRoomLogEntity.setFromGroup(roomUserEntity.getHonor());
        chatRoomLogEntity.setFromNickname(userEntity.getNickName());
        chatRoomLogEntity.setFromUserId(userEntity.getId());
        chatRoomLogEntity.setFromUserName(userEntity.getUserName());
        chatRoomLogEntity.setFromUserPhoto(userEntity.getPhoto());

        Long recoverId = sendGroupMessageDto.getRecoverId();
        if (recoverId != null) {
            BizChatRoomLog roomLogEntity = baseMapper.selectById(sendGroupMessageDto.getRecoverId());
            if (roomLogEntity != null){
                chatRoomLogEntity.setRecoverContent(roomLogEntity.getContent());
                chatRoomLogEntity.setRecoverContentType(roomLogEntity.getContentType());
                chatRoomLogEntity.setRecoverId(recoverId);
            }
        }
        baseMapper.insert(chatRoomLogEntity);

        //发送消息 到 redis 队列
        GroupMessageResponse groupMessageVo = new GroupMessageResponse();
        groupMessageVo.setGroupId(chatRoomLogEntity.getGroupId());
        groupMessageVo.setMsgId(chatRoomLogEntity.getId());
        groupMessageVo.setContent(chatRoomLogEntity.getContent());
        groupMessageVo.setRole(chatRoomLogEntity.getContentType() == 4 ? 99 : (roomUserEntity.getManage() == 1 ? 1 : 2));
        groupMessageVo.setSendTime(chatRoomLogEntity.getCreateTime());
        groupMessageVo.setFromUserId(chatRoomLogEntity.getFromUserId());
        groupMessageVo.setFromUserNickName(chatRoomLogEntity.getFromNickname());
        groupMessageVo.setFromUserPhoto(chatRoomLogEntity.getFromUserPhoto());
        groupMessageVo.setMessageType(chatRoomLogEntity.getContentType());
        groupMessageVo.setWidth(chatRoomLogEntity.getWidth());
        groupMessageVo.setHigh(chatRoomLogEntity.getHigh());
        groupMessageVo.setHonor(roomUserEntity.getHonor());

        if (recoverId != null) {
            GroupQuoteResponse quote = new GroupQuoteResponse();
            BizChatRoomLog roomLogEntity = baseMapper.selectById(recoverId);
            if (roomLogEntity != null) {
                quote.setMsgId(recoverId);
                quote.setStatus(1);
                quote.setFromUserId(roomLogEntity.getFromUserId());
                quote.setFromName(roomLogEntity.getFromNickname());
                quote.setType(roomLogEntity.getContentType());
                // 1文字 2图片 3语音 4系统消息
                Integer contentType = roomLogEntity.getContentType();
                if (contentType == 1 || contentType == 4) {
                    GroupQuoteResponse.TextMsgBody textMsgBody = new GroupQuoteResponse.TextMsgBody();
                    textMsgBody.setContent(roomLogEntity.getContent());
                    quote.setBody(textMsgBody);
                } else if (contentType == 2) {
                    GroupQuoteResponse.ImageMsgBody imageMsgBody = new GroupQuoteResponse.ImageMsgBody();
                    imageMsgBody.setContent(roomLogEntity.getContent());
                    imageMsgBody.setHigh(roomLogEntity.getHigh());
                    imageMsgBody.setWidth(roomLogEntity.getWidth());
                    imageMsgBody.setUrl(roomLogEntity.getContent());
                    quote.setBody(imageMsgBody);
                }
                groupMessageVo.setQuote(quote);
            }
        }
        mqService.produceChatGroupMsg(JSON.toJSONString(groupMessageVo));

//        RedisUtil.set("chat:group:send:message:limit:" + userEntity.getId(), "1", 3);

        return groupMessageVo;
    }

}
