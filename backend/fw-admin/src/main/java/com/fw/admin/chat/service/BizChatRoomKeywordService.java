package com.fw.admin.chat.service;

import com.fw.admin.chat.entity.BizChatRoomKeyword;
import com.fw.framework.common.page.PageCondition;
import com.fw.framework.mybatis.plus.page.PageInfo;
import com.github.yulichang.base.MPJBaseService;

/**
 * <p>
 * 聊天室关键字 服务类
 * </p>
 *
 * @author allen
 * @since 2024-08-22
 */
public interface BizChatRoomKeywordService extends MPJBaseService<BizChatRoomKeyword> {

    /**
     * 分页查询数据
     * @param request
     * @return
     */
    PageInfo<BizChatRoomKeyword> page(PageCondition request);

    /**
     * 根据类型获取数据
     */
    BizChatRoomKeyword getByType(Integer type);

}
