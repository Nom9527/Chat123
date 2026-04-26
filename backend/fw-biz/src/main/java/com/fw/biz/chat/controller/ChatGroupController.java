package com.fw.biz.chat.controller;


import com.fw.biz.chat.entity.BizChatRoomUser;
import com.fw.biz.chat.request.SendGroupMessageRequest;
import com.fw.biz.chat.response.ChatRoomQuickReplyResponse;
import com.fw.biz.chat.response.ChatRoomResponse;
import com.fw.biz.chat.response.GroupMessageResponse;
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
@RequestMapping("/api/chat/group")
@Tag(name = "聊天室")
public class ChatGroupController extends AbstractController {

    @Resource
    private RedisLockRegistry redisLockRegistry;

    @Resource
    private BizChatRoomUserService bizChatRoomUserService;

    @Resource
    private BizChatRoomLogService bizChatRoomLogService;

    @Resource
    private BizUserInfoService bizUserInfoService;

    @Resource
    private BizChatRoomQuickReplyService bizChatRoomQuickReplyService;

    @Resource
    private BizChatRoomLanguageService bizChatRoomLanguageService;

    @Resource
    private BizChatRoomConfigService bizChatRoomConfigService;

    @GetMapping("openLanguage")
    @Operation(summary = "开通语系", hidden = true)
    public Response<List<ChatRoomResponse>> openLanguage() {
        List<ChatRoomResponse> chatRoomVos = bizChatRoomLanguageService.listConfig();
        return success(chatRoomVos);
    }

    @GetMapping("quickReply/{limit}/{type}")
    @Operation(summary = "快捷短语", hidden = true)
    @Parameters({@Parameter(in = ParameterIn.PATH, name = "limit", description = "查询的条数", schema = @Schema(type = "int")),
            @Parameter(in = ParameterIn.PATH, name = "type", description = "类型 1英语 2中文 3日语 4葡萄牙语 5法语 6德语 7俄语 8韩语", schema = @Schema(type = "int"))})
    public Response<List<ChatRoomQuickReplyResponse>> quickReply(@PathVariable Integer limit, @PathVariable Integer type) {
        List<ChatRoomQuickReplyResponse> chatRoomQuickReplyVos = bizChatRoomQuickReplyService.listData(limit, type);
        return success(chatRoomQuickReplyVos);
    }

    @PermitAll
    @GetMapping("groupMessage")
    @Operation(summary = "群聊消息")
    @Parameters({
            @Parameter(name = "groupId", description = "聊天室id", in = ParameterIn.QUERY, schema = @Schema(type = "long")),
            @Parameter(name = "page", description = "页码", in = ParameterIn.QUERY, schema = @Schema(type = "int")),
            @Parameter(name = "limit", description = "查询的条数", in = ParameterIn.QUERY, schema = @Schema(type = "int"))
    })
    public Response<PageInfo<GroupMessageResponse>> groupMessage(@RequestParam Long groupId, @RequestParam Integer page, @RequestParam Integer limit) {
        return success(bizChatRoomLogService.pl(groupId, page, limit));
    }

    @PostMapping("sendMessage")
    @Operation(summary = "发送消息")
    public Response<GroupMessageResponse> sendMessage(@RequestBody SendGroupMessageRequest request) {
        Lock lock = redisLockRegistry.obtain("chat:group:send:message:" + SecurityUtils.getLoginUserId());
        try {
            lock.lock();
            BizUserInfo userEntity = bizUserInfoService.getByUserId(SecurityUtils.getLoginUserId());
            GroupMessageResponse groupMessageVo = bizChatRoomLogService.sendMessage(request, userEntity);
            return success(groupMessageVo);
        } finally {
            lock.unlock();
        }
    }

    @DeleteMapping("deleteMsg/{msgId}")
    @Operation(summary = "删除指定的消息", hidden = true)
    @Parameter(name = "msgId", description = "消息id", in = ParameterIn.PATH, schema = @Schema(type = "long"))
    public Response<Void> deleteMsg(@PathVariable Long msgId) {
        BizChatRoomUser chatRoomUserEntity = bizChatRoomUserService.findByUserId(SecurityUtils.getLoginUserId());
        ExceptionTool.assertTrue(chatRoomUserEntity.getManage() == 1, ErrorCode.INSUFFICIENT_PERMISSION);
        BizUserInfo adminUser = bizUserInfoService.getByUserId(SecurityUtils.getLoginUserId());
        bizChatRoomLogService.deleteByMsgId(msgId, adminUser);
        return success();
    }

    @DeleteMapping("deleteUserAllMsg/{userId}")
    @Operation(summary = "删除指定用户，发送的所有消息", hidden = true)
    @Parameter(name = "userId", description = "用户id", in = ParameterIn.PATH, schema = @Schema(type = "long"))
    public Response<Void> deleteUserAllMsg(@PathVariable Long userId) {
        BizChatRoomUser chatRoomUserEntity = bizChatRoomUserService.findByUserId(SecurityUtils.getLoginUserId());
        ExceptionTool.assertTrue(chatRoomUserEntity.getManage() == 1, ErrorCode.INSUFFICIENT_PERMISSION);
        BizUserInfo adminUser = bizUserInfoService.getByUserId(SecurityUtils.getLoginUserId());
        bizChatRoomLogService.deleteByFromUserId(userId, adminUser);
        return success();
    }

    @PostMapping("prohibit/{groupId}/{status}")
    @Operation(summary = "禁言(群)")
    @Parameters({
            @Parameter(name = "groupId", description = "聊天室id", in = ParameterIn.PATH, schema = @Schema(type = "long"))
    })
    public Response<Void> prohibit(@PathVariable Long groupId, @PathVariable Integer status) {
        bizChatRoomConfigService.prohibitSpeak(groupId, status);
        return success();
    }

    @PostMapping("close/{groupId}/{userId}")
    @Operation(summary = "封号(群)")
    @Parameters({
            @Parameter(name = "groupId", description = "聊天室id", in = ParameterIn.PATH, schema = @Schema(type = "long")),
            @Parameter(name = "userId", description = "用户id", in = ParameterIn.PATH, schema = @Schema(type = "long"))
    })
    public Response<Void> close(@PathVariable Long groupId, @PathVariable Long userId) {
        bizChatRoomUserService.closeUser(userId);
        return success();
    }

    @PostMapping("noSpeaking/{userId}/{groupId}/{status}")
    @Operation(summary = "禁言用户")
    @Parameters({
            @Parameter(name = "userId", description = "用户id", in = ParameterIn.PATH, schema = @Schema(type = "long")),
            @Parameter(name = "groupId", description = "聊天室id", in = ParameterIn.PATH, schema = @Schema(type = "long"))
    })
    public Response<Void> noSpeaking(@PathVariable Long userId, @PathVariable Long groupId, @PathVariable Integer status) {
        Lock lock = redisLockRegistry.obtain("chat:group:no:speaking:" + userId);
        try {
            lock.lock();
            BizUserInfo bizUserInfo = bizUserInfoService.getByUserId(userId);
            BizUserInfo adminUser = bizUserInfoService.getByUserId(SecurityUtils.getLoginUserId());
            bizChatRoomUserService.noSpeaking(bizUserInfo, adminUser, groupId, status);
            return success();
        } finally {
            lock.unlock();
        }
    }

}