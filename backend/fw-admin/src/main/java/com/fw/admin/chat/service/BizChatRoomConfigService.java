package com.fw.admin.chat.service;

import com.fw.admin.chat.entity.BizChatRoomConfig;
import com.github.yulichang.base.MPJBaseService;

import java.util.List;

/**
 * <p>
 * 聊天室参数设置 服务类
 * </p>
 *
 * @author allen
 * @since 2024-08-22
 */
public interface BizChatRoomConfigService extends MPJBaseService<BizChatRoomConfig> {

    /**
     * 查询所有
     * @return
     */
    List<BizChatRoomConfig> getAll();

    /**
     * 根据语言查询
     * @param type
     * @return
     */
    BizChatRoomConfig selectByLanguage(Integer type);

}
