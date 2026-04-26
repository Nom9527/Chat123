package com.fw.biz.chat.service;

import com.fw.biz.chat.entity.BizChatRoomKeyword;
import com.github.yulichang.base.MPJBaseService;

import java.util.List;

/**
 * <p>
 * 聊天室关键字 服务类
 * </p>
 *
 * @author allen
 * @since 2024-08-21
 */
public interface BizChatRoomKeywordService extends MPJBaseService<BizChatRoomKeyword> {

    /**
     *  查询所有聊天室设置的关键字
     * @param type
     * @return
     */
    List<BizChatRoomKeyword> getAll(Integer type);


}
