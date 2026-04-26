package com.fw.admin.chat.service;

import com.fw.admin.chat.entity.BizChatCustomerServiceLog;
import com.fw.admin.chat.entity.BizChatRoomLog;
import com.fw.admin.user.request.BizChatCustomerLogQryRequest;
import com.fw.admin.user.request.BizChatRoomLogQryRequest;
import com.fw.framework.mybatis.plus.page.PageInfo;
import com.github.yulichang.base.MPJBaseService;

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
     * 分页查询
     *
     * @param request
     * @author allen
     * @date 2024/3/14
     */
    PageInfo<BizChatCustomerServiceLog> page(BizChatCustomerLogQryRequest request);

    /**
     * 删除所有
     */
    void deleteAll();

}
