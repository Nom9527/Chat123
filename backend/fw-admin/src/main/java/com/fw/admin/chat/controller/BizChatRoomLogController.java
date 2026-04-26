package com.fw.admin.chat.controller;

import com.alibaba.fastjson2.JSON;
import com.fw.admin.chat.entity.BizChatRoomConfig;
import com.fw.admin.chat.entity.BizChatRoomLog;
import com.fw.admin.chat.entity.BizChatRoomUser;
import com.fw.admin.chat.service.BizChatRoomConfigService;
import com.fw.admin.chat.service.BizChatRoomLogService;
import com.fw.admin.chat.service.BizChatRoomUserService;
import com.fw.admin.chat.service.MQService;
import com.fw.admin.user.request.BizChatRoomLogQryRequest;
import com.fw.admin.user.request.GroupMessageRequest;
import com.fw.admin.user.request.GroupQuoteRequest;
import com.fw.framework.common.web.Response;
import com.fw.framework.mybatis.plus.page.PageInfo;
import com.fw.framework.security.core.LoginUser;
import com.fw.framework.security.core.util.SecurityUtils;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.util.CollectionUtils;
import org.springframework.web.bind.annotation.*;
import com.fw.framework.common.web.AbstractController;

import java.util.Arrays;
import java.util.List;

/**
 * <p>
 * 聊天记录 前端控制器
 * </p>
 *
 * @author allen
 * @since 2024-08-22
 */
@Tag(name = "聊天记录")
@RestController
@RequestMapping("/chatRoomLog")
public class BizChatRoomLogController extends AbstractController {

    @Resource
    private BizChatRoomLogService chatRoomLogService;

    @Resource
    private BizChatRoomUserService chatRoomUserService;

    @Resource
    private BizChatRoomConfigService bizChatRoomConfigService;

    @Resource
    private MQService mqService;

    @GetMapping("page")
    @Operation(summary = "分页")
//    @PreAuthorize("@ss.hasPermission('biz:chatRoomLog:page')")
    public Response<PageInfo<BizChatRoomLog>> page(BizChatRoomLogQryRequest request) {
        PageInfo<BizChatRoomLog> page = chatRoomLogService.page(request);
        List<BizChatRoomLog> list = page.getList();
        if (!CollectionUtils.isEmpty(list)) {
            for (BizChatRoomLog dto : list) {
                BizChatRoomUser d = chatRoomUserService.findByUserId(dto.getFromUserId(), 2);
                if (d != null) {
                    if (StringUtils.isNotBlank(d.getBlackListType())) {
                        List<String> list1 = Arrays.asList(d.getBlackListType().split(","));
                        if (list1.contains(dto.getType() + "")) {
                            dto.setBlackList(true);
                        } else {
                            dto.setBlackList(false);
                        }
                    }
                } else {
                    dto.setBlackList(true);
                }
            }
        }
        return success(page);
    }

    @PostMapping("replyMsg")
    @Operation(summary = "后台回复消息")
//    @PreAuthorize("@ss.hasPermission('biz:chatRoomLog:reply')")
    public Response replyMsg(@RequestBody BizChatRoomLog dto) {
        LoginUser loginUser = SecurityUtils.getLoginUser();
        dto.setContentType(dto.getMessageType());
        dto.setFromUserId(loginUser.getId());
        dto.setDeleted(0);
        dto.setCreateTime(System.currentTimeMillis());
        dto.setFromNickname("系统消息");
        dto.setFromUserId(-1L);
        dto.setFromUserName("系统消息");
        //系统头像
        dto.setFromUserPhoto("");
        dto.setSysInfoType(5);


        List<BizChatRoomConfig> all = bizChatRoomConfigService.getAll();
        if (!CollectionUtils.isEmpty(all)) {
            for (BizChatRoomConfig roomConfigEntity : all) {
                BizChatRoomLog logEntity = new BizChatRoomLog();
                BeanUtils.copyProperties(dto, logEntity);
                logEntity.setGroupId(roomConfigEntity.getId());
                logEntity.setType(roomConfigEntity.getType());
                logEntity.setId(null);

                Long recoverId = dto.getRecoverId();
                if (recoverId != null) {
                    BizChatRoomLog roomLogEntity = chatRoomLogService.getById(recoverId);
                    logEntity.setRecoverContent(roomLogEntity.getContent());
                    logEntity.setRecoverContentType(roomLogEntity.getContentType());
                    logEntity.setRecoverId(recoverId);
                }
                chatRoomLogService.save(logEntity);

                GroupMessageRequest groupMessageVo = new GroupMessageRequest();
                groupMessageVo.setGroupId(logEntity.getGroupId());
                groupMessageVo.setMsgId(logEntity.getId());
                groupMessageVo.setContent(logEntity.getContent());
                groupMessageVo.setRole(99);
                groupMessageVo.setSendTime(logEntity.getCreateTime());
                groupMessageVo.setFromUserId(logEntity.getFromUserId());
                groupMessageVo.setFromUserNickName(logEntity.getFromNickname());
                groupMessageVo.setFromUserPhoto(logEntity.getFromUserPhoto());
                groupMessageVo.setWidth(logEntity.getWidth());
                groupMessageVo.setHigh(logEntity.getHigh());
                groupMessageVo.setMessageType(dto.getMessageType());
                if (dto.getRecoverId() != null) {
                    GroupQuoteRequest quote = new GroupQuoteRequest();
                    BizChatRoomLog roomLogEntity = chatRoomLogService.getById(dto.getRecoverId());
                    if (roomLogEntity != null) {
                        quote.setMsgId(dto.getRecoverId());
                        quote.setStatus(1);
                        quote.setFromUserId(roomLogEntity.getFromUserId());
                        quote.setFromName(roomLogEntity.getFromNickname());
                        quote.setType(roomLogEntity.getContentType());
                        // 1文字 2图片 3语音 4系统消息
                        Integer contentType = roomLogEntity.getContentType();
                        if (contentType == 1 || contentType == 4) {
                            GroupQuoteRequest.TextMsgBody textMsgBody = new GroupQuoteRequest.TextMsgBody();
                            textMsgBody.setContent(roomLogEntity.getContent());
                            quote.setBody(textMsgBody);
                        } else if (contentType == 2) {
                            GroupQuoteRequest.ImageMsgBody imageMsgBody = new GroupQuoteRequest.ImageMsgBody();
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
            }
        }

        return success();
    }

    @DeleteMapping
    @Operation(summary = "删除")
//    @PreAuthorize("@ss.hasPermission('biz:chatRoomLog:delete')")
    public Response<Void> delete(@RequestBody Long[] ids) {
        chatRoomLogService.deleteInfo(ids);
        return success();
    }

    @DeleteMapping("deleteAll")
    @Operation(summary = "删除所有")
//    @PreAuthorize("@ss.hasPermission('biz:chatRoomLog:delete')")
    public Response<Void> deleteAll() {
        chatRoomLogService.deleteAll();
        return success();
    }

}
