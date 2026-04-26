package com.fw.biz.chat.service;

import com.fw.biz.chat.entity.BizChatRoomLog;
import com.fw.biz.chat.request.SendGroupMessageRequest;
import com.fw.biz.chat.response.GroupMessageResponse;
import com.fw.biz.system.entity.BizUserInfo;
import com.fw.framework.mybatis.plus.page.PageInfo;
import com.github.yulichang.base.MPJBaseService;

/**
 * <p>
 * 聊天记录 服务类
 * </p>
 *
 * @author allen
 * @since 2024-08-21
 */
public interface BizChatRoomLogService extends MPJBaseService<BizChatRoomLog> {

    /**
     * 分页查询聊天室 聊天记录
     *
     * @param groupId
     * @param page
     * @param limit
     * @return
     */
    PageInfo<GroupMessageResponse> pl(Long groupId, Integer page, Integer limit);

    /**
     * 删除用户所有的发言
     *
     * @param fromUserId
     */
    void deleteByFromUserId(Long fromUserId, BizUserInfo userEntity);

    /**
     * 删除指定消息
     *
     * @param msgId
     */
    void deleteByMsgId(Long msgId, BizUserInfo userEntity);

    /**
     * 发送消息
     *
     * @param sendGroupMessageDto
     * @param userEntity
     */
    GroupMessageResponse sendMessage(SendGroupMessageRequest sendGroupMessageDto, BizUserInfo userEntity);

}
