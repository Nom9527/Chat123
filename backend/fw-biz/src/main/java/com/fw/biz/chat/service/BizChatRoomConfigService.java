package com.fw.biz.chat.service;

import com.fw.biz.chat.entity.BizChatRoomConfig;
import com.fw.biz.chat.response.ChatRoomResponse;
import com.github.yulichang.base.MPJBaseService;

import java.util.List;

/**
 * <p>
 * 聊天室参数设置 服务类
 * </p>
 *
 * @author allen
 * @since 2024-08-21
 */
public interface BizChatRoomConfigService extends MPJBaseService<BizChatRoomConfig> {

    /**
     * 查询所有开放的聊天室
     * @return
     */
    ChatRoomResponse getConfig(Integer type);

    /**
     * 根据类型查询
     * @param type
     * @return
     */
    BizChatRoomConfig findByType(Integer type);

    /**
     * 获取所有聊天室
     * @return
     */
    List<BizChatRoomConfig> getAll();

    /**
     * 群 禁言
     * @param groupId
     */
    void prohibitSpeak(Long groupId,Integer status);
}
