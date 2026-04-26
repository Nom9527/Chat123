package com.fw.admin.chat.service;

import com.fw.admin.chat.entity.BizChatRoomLog;
import com.fw.admin.user.request.BizChatRoomLogQryRequest;
import com.fw.admin.user.request.BizUserQryRequest;
import com.fw.admin.user.response.BizUserResponse;
import com.fw.framework.mybatis.plus.page.PageInfo;
import com.github.yulichang.base.MPJBaseService;

/**
 * <p>
 * 聊天记录 服务类
 * </p>
 *
 * @author allen
 * @since 2024-08-22
 */
public interface BizChatRoomLogService extends MPJBaseService<BizChatRoomLog> {

    /**
     * 分页查询
     *
     * @param request
     * @author allen
     * @date 2024/3/14
     */
    PageInfo<BizChatRoomLog> page(BizChatRoomLogQryRequest request);

    /**
     * 删除信息
     * @param ids
     */
    void deleteInfo(Long[] ids);


    /**
     * 删除信息
     * @param ids
     */
    void deleteAll();

}
