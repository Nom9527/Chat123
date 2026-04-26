package com.fw.admin.user.service;

import com.fw.admin.user.entity.BizUserInfo;
import com.fw.admin.user.request.BizUserQryRequest;
import com.fw.admin.user.response.BizUserResponse;
import com.fw.framework.mybatis.plus.page.PageInfo;
import com.github.yulichang.base.MPJBaseService;

/**
 * <p>
 * 用户基本信息 服务类
 * </p>
 *
 * @author allen
 * @since 2024-08-22
 */
public interface BizUserInfoService extends MPJBaseService<BizUserInfo> {

    /**
     * 分页查询
     *
     * @param request
     * @author allen
     * @date 2024/3/14
     */
    PageInfo<BizUserResponse> page(BizUserQryRequest request);

    /**
     * 处理用户 封禁-解封
     * @param userId
     */
    void handleUser(Long userId);

    /**
     * 根据用户编号查询用户信息
     * @param userNo
     * @return
     */
    BizUserInfo findByUserNo(String userNo);
}
