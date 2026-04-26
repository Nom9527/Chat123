package com.fw.biz.chat.service;

import com.fw.biz.chat.entity.BizChatCustomerService;
import com.fw.biz.chat.request.DeleteChatRequest;
import com.fw.biz.system.entity.BizUserInfo;
import com.fw.framework.mybatis.plus.page.PageInfo;
import com.github.yulichang.base.MPJBaseService;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;

/**
 * <p>
 * 聊天，客服 服务类
 * </p>
 *
 * @author allen
 * @since 2024-09-19
 */
public interface BizChatCustomerServiceService extends MPJBaseService<BizChatCustomerService> {

    /**
     * 分页查询
     *
     * @param page
     * @param limit
     * @return
     */
    PageInfo<BizChatCustomerService> list(Integer page, Integer limit);

    /**
     * 删除聊天
     * @param request
     */
    void deleteChat(DeleteChatRequest request);

    /**
     * 删除所有聊天
     */
    void deleteChatAll();

    /**
     * 查询客服数量
     *
     * @param userId
     * @return
     */
    Long countByUserId(Long userId, Long csId);

    /**
     * 查询客服
     *
     * @param csId
     * @return
     */
    BizChatCustomerService findByCsId(Long csId, Long userId);

    /**
     * 禁言
     *
     * @param noSpeakUser
     * @param adminUser
     */
    void noSpeaking(BizUserInfo noSpeakUser, BizUserInfo adminUser, Integer status);

}
