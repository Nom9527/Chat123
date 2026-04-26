package com.fw.biz.chat.service;

import com.fw.biz.chat.entity.BizChatRoomUser;
import com.fw.biz.system.entity.BizUserInfo;
import com.github.yulichang.base.MPJBaseService;

/**
 * <p>
 * 聊天室成员 服务类
 * </p>
 *
 * @author allen
 * @since 2024-08-21
 */
public interface BizChatRoomUserService extends MPJBaseService<BizChatRoomUser> {

    /**
     * 查询聊天室用户信息
     *
     * @param userId
     * @return
     */
    BizChatRoomUser findByUserId(Long userId);

    /**
     * 封号
     * @param userId
     */
    void closeUser(Long userId);

    /**
     * 根据用户id和类型查询
     * @param userId
     * @param type
     * @return
     */
    BizChatRoomUser findUser(Long userId, Integer type);

    /**
     * 初始化聊天室用户
     *
     * @param bizUserInfo
     */
    void initChatUser(BizUserInfo bizUserInfo);

    /**
     * 禁言
     *
     * @param noSpeakUser
     * @param adminUser
     */
    void noSpeaking(BizUserInfo noSpeakUser, BizUserInfo adminUser, Long groupId, Integer status);

}
