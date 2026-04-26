package com.fw.admin.chat.service;

import com.fw.admin.chat.entity.BizChatRoomQuickReply;
import com.fw.admin.chat.request.BizChatRoomQuickReplyQryRequest;
import com.fw.framework.mybatis.plus.page.PageInfo;
import com.github.yulichang.base.MPJBaseService;
import org.springframework.web.bind.annotation.RequestBody;

/**
 * <p>
 * 快捷短语 服务类
 * </p>
 *
 * @author allen
 * @since 2024-08-22
 */
public interface BizChatRoomQuickReplyService extends MPJBaseService<BizChatRoomQuickReply> {

    /**
     * 分页
     * @param request
     * @return
     */
    PageInfo<BizChatRoomQuickReply> page(BizChatRoomQuickReplyQryRequest request);

    /**
     * 删除信息
     * @param ids
     */
    void deleteInfo(Long[] ids);

}
