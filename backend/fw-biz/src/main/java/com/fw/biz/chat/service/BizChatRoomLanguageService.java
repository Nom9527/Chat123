package com.fw.biz.chat.service;

import com.fw.biz.chat.entity.BizChatRoomLanguage;
import com.fw.biz.chat.response.ChatRoomResponse;
import com.github.yulichang.base.MPJBaseService;

import java.util.List;

/**
 * <p>
 * 开通语系 服务类
 * </p>
 *
 * @author allen
 * @since 2024-08-21
 */
public interface BizChatRoomLanguageService extends MPJBaseService<BizChatRoomLanguage> {

    /**
     * 查询所有开放的聊天室
     * @return
     */
    List<ChatRoomResponse> listConfig();

    /**
     * 查询所有
     * @return
     */
    List<BizChatRoomLanguage> getAll();

}
