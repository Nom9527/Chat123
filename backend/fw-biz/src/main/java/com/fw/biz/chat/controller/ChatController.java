package com.fw.biz.chat.controller;


import com.fw.biz.chat.entity.BizChatCustomerService;
import com.fw.biz.chat.entity.BizChatRoomUser;
import com.fw.biz.chat.request.DeleteChatRequest;
import com.fw.biz.chat.request.SendGroupMessageRequest;
import com.fw.biz.chat.request.SendMessageRequest;
import com.fw.biz.chat.response.ChatRoomQuickReplyResponse;
import com.fw.biz.chat.response.ChatRoomResponse;
import com.fw.biz.chat.response.GroupMessageResponse;
import com.fw.biz.chat.response.MessageResponse;
import com.fw.biz.chat.service.*;
import com.fw.biz.system.entity.BizUserInfo;
import com.fw.biz.system.service.BizUserInfoService;
import com.fw.framework.common.exception.ErrorCode;
import com.fw.framework.common.exception.ExceptionTool;
import com.fw.framework.common.web.AbstractController;
import com.fw.framework.common.web.Response;
import com.fw.framework.mybatis.plus.page.PageInfo;
import com.fw.framework.security.core.util.SecurityUtils;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.Parameters;
import io.swagger.v3.oas.annotations.enums.ParameterIn;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.annotation.security.PermitAll;
import lombok.extern.slf4j.Slf4j;
import org.springframework.integration.redis.util.RedisLockRegistry;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.concurrent.locks.Lock;

/**
 * 聊天室
 */
@Slf4j
@RestController
@RequestMapping("/api/chat")
@Tag(name = "客服聊天")
public class ChatController extends AbstractController {

    @Resource
    private RedisLockRegistry redisLockRegistry;

    @Resource
    private BizChatRoomLogService bizChatRoomLogService;

    @Resource
    private BizUserInfoService bizUserInfoService;

    @Resource
    private BizChatCustomerServiceService bizChatCustomerServiceService;

    @Resource
    private BizChatCustomerServiceLogService bizChatCustomerServiceLogService;


    @GetMapping("list")
    @Operation(summary = "聊天列表")
    @Parameters({
            @Parameter(name = "page", description = "页码", in = ParameterIn.QUERY, schema = @Schema(type = "int")),
            @Parameter(name = "limit", description = "查询的条数", in = ParameterIn.QUERY, schema = @Schema(type = "int"))
    })
    public Response<PageInfo<BizChatCustomerService>> list(@RequestParam Integer page, @RequestParam Integer limit) {
        return success(bizChatCustomerServiceService.list(page, limit));
    }

    @DeleteMapping("deleteChat")
    @Operation(summary = "删除聊天")
    public Response<Void> deleteChat(@RequestBody DeleteChatRequest request) {
        bizChatCustomerServiceService.deleteChat(request);
        return success();
    }

    @DeleteMapping("deleteChatAll")
    @Operation(summary = "删除所有聊天")
    public Response<Void> deleteChatAll() {
        bizChatCustomerServiceService.deleteChatAll();
        return success();
    }


    @GetMapping("record")
    @Operation(summary = "单聊记录")
    @Parameters({
            @Parameter(name = "csId", description = "列表id", in = ParameterIn.QUERY, schema = @Schema(type = "long")),
            @Parameter(name = "userId", description = "用户id", in = ParameterIn.QUERY, schema = @Schema(type = "long")),
            @Parameter(name = "page", description = "页码", in = ParameterIn.QUERY, schema = @Schema(type = "int")),
            @Parameter(name = "limit", description = "查询的条数", in = ParameterIn.QUERY, schema = @Schema(type = "int"))
    })
    public Response<PageInfo<MessageResponse>> record(@RequestParam Long csId, @RequestParam Long userId, @RequestParam Integer page, @RequestParam Integer limit) {
        return success(bizChatCustomerServiceLogService.record(csId, userId, page, limit));
    }

    @PostMapping("sendMessage")
    @Operation(summary = "发送消息")
    public Response<MessageResponse> sendMessage(@RequestBody SendMessageRequest request) {
        Lock lock = redisLockRegistry.obtain("chat:user:send:message:" + SecurityUtils.getLoginUserId());
        try {
            lock.lock();
            BizUserInfo userEntity = bizUserInfoService.getByUserId(SecurityUtils.getLoginUserId());
            MessageResponse messageResponse = bizChatCustomerServiceLogService.sendMessage(request, userEntity);
            return success(messageResponse);
        } finally {
            lock.unlock();
        }
    }

    @PostMapping("noSpeaking/{userId}/{status}")
    @Operation(summary = "禁言")
    @Parameters({
            @Parameter(name = "userId", description = "用户id", in = ParameterIn.PATH, schema = @Schema(type = "long")),
            @Parameter(name = "status", description = "状态 0-解禁 1-禁言", in = ParameterIn.PATH, schema = @Schema(type = "long"))
    })
    public Response<Void> noSpeaking(@PathVariable Long userId, @PathVariable Integer status) {
        Lock lock = redisLockRegistry.obtain("chat:user:no:speaking:" + userId);
        try {
            lock.lock();
            BizUserInfo bizUserInfo = bizUserInfoService.getByUserId(userId);
            BizUserInfo adminUser = bizUserInfoService.getByUserId(SecurityUtils.getLoginUserId());
            bizChatCustomerServiceService.noSpeaking(bizUserInfo, adminUser, status);
            return success();
        } finally {
            lock.unlock();
        }
    }

}