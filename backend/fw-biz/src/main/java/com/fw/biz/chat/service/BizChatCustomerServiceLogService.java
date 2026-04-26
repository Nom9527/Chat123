package com.fw.biz.chat.service;

import com.fw.biz.chat.entity.BizChatCustomerServiceLog;
import com.fw.biz.chat.request.SendGroupMessageRequest;
import com.fw.biz.chat.request.SendMessageRequest;
import com.fw.biz.chat.response.GroupMessageResponse;
import com.fw.biz.chat.response.MessageResponse;
import com.fw.biz.system.entity.BizUserInfo;
import com.fw.framework.mybatis.plus.page.PageInfo;
import com.github.yulichang.base.MPJBaseService;
import org.springframework.web.bind.annotation.RequestParam;

/**
 * <p>
 * 聊天，客服聊天记录 服务类
 * </p>
 *
 * @author allen
 * @since 2024-09-19
 */
public interface BizChatCustomerServiceLogService extends MPJBaseService<BizChatCustomerServiceLog> {

    /**
     * 查询客服聊天记录
     *
     * @param csId
     * @param page
     * @param limit
     * @return
     */
    PageInfo<MessageResponse> record(Long csId, Long userId, Integer page, Integer limit);

    /**
     * 发送消息
     *
     * @param request
     * @param userEntity
     */
    MessageResponse sendMessage(SendMessageRequest request, BizUserInfo userEntity);

    /**
     * 查询未读消息数量
     *
     * @return
     */
    Integer countUnreadNum(Long csId, Long userId, Long toUserId);


}
