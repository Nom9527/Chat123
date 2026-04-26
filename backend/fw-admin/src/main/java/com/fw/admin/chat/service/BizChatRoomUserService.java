package com.fw.admin.chat.service;

import com.fw.admin.chat.entity.BizChatRoomUser;
import com.fw.admin.user.request.BizUserChatMangeRequest;
import com.github.yulichang.base.MPJBaseService;

/**
 * <p>
 * 聊天室成员 服务类
 * </p>
 *
 * @author allen
 * @since 2024-08-22
 */
public interface BizChatRoomUserService extends MPJBaseService<BizChatRoomUser> {

    /**
     * 设置/取消管理员
     */
    void setMange(BizUserChatMangeRequest request);

    /**
     * 查询数据
     *
     * @param userId
     * @return
     */
    BizChatRoomUser findByUserId(Long userId, Integer type);

}
