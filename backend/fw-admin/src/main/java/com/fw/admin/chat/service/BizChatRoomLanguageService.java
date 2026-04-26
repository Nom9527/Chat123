package com.fw.admin.chat.service;

import com.fw.admin.chat.entity.BizChatRoomLanguage;
import com.github.yulichang.base.MPJBaseService;

/**
 * <p>
 * 开通语系 服务类
 * </p>
 *
 * @author allen
 * @since 2024-08-22
 */
public interface BizChatRoomLanguageService extends MPJBaseService<BizChatRoomLanguage> {

    /**
     * 根据类型查询
     * @param type
     * @return
     */
    BizChatRoomLanguage findByType(Integer type );

}
