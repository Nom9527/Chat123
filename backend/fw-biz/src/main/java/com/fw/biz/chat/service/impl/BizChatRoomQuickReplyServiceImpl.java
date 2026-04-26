package com.fw.biz.chat.service.impl;

import com.fw.biz.chat.entity.BizChatRoomQuickReply;
import com.fw.biz.chat.dao.BizChatRoomQuickReplyMapper;
import com.fw.biz.chat.response.ChatRoomQuickReplyResponse;
import com.fw.biz.chat.service.BizChatRoomQuickReplyService;
import com.github.yulichang.base.MPJBaseServiceImpl;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * <p>
 * 快捷短语 服务实现类
 * </p>
 *
 * @author allen
 * @since 2024-08-21
 */
@Service
public class BizChatRoomQuickReplyServiceImpl extends MPJBaseServiceImpl<BizChatRoomQuickReplyMapper, BizChatRoomQuickReply> implements BizChatRoomQuickReplyService {

    @Override
    public List<ChatRoomQuickReplyResponse> listData(Integer limit, Integer type) {
        return baseMapper.listData(limit, type);
    }

}
