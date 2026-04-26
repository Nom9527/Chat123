package com.fw.biz.chat.service;

import com.fw.biz.chat.entity.BizChatRoomQuickReply;
import com.fw.biz.chat.response.ChatRoomQuickReplyResponse;
import com.github.yulichang.base.MPJBaseService;

import java.util.List;

/**
 * <p>
 * 快捷短语 服务类
 * </p>
 *
 * @author allen
 * @since 2024-08-21
 */
public interface BizChatRoomQuickReplyService extends MPJBaseService<BizChatRoomQuickReply> {

    /**
     * 查询数据
     *
     * @param limit
     * @return
     */
    List<ChatRoomQuickReplyResponse> listData(Integer limit, Integer type);


}
