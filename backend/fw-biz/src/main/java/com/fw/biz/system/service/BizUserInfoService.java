package com.fw.biz.system.service;

import com.fw.biz.system.entity.BizUserInfo;
import com.fw.biz.system.request.UserInfoRequest;
import com.fw.biz.system.request.UserPasswordChangeRequest;
import com.fw.biz.system.request.UserPasswordResetRequest;
import com.fw.biz.system.request.UserRegisterRequest;
import com.fw.biz.system.response.BizUserInfoResponse;
import com.github.yulichang.base.MPJBaseService;

/**
 * <p>
 * 用户基本信息 服务类
 * </p>
 *
 * @author Jiangshijian
 * @since 2024-03-06
 */
public interface BizUserInfoService extends MPJBaseService<BizUserInfo> {

    /**
     * 根据用户编号查询用户信息
     * @param userNo
     * @return
     */
    BizUserInfo findByUserNo(String userNo);

    /**
     * 更新用户信息
     *
     * @param request
     * @author Jiangshijian
     * @date 2024/3/1
     */
    void update(UserInfoRequest request);

    /**
     * 修改密码
     *
     * @param request
     * @author Jiangshijian
     * @date 2024/3/1
     */
    void changePassWord(UserPasswordChangeRequest request);

    /**
     * 根据userId查询用户信息
     *
     * @param userId
     * @author Jiangshijian
     * @date 2024/4/8
     */
    BizUserInfo getByUserId(long userId);

    /**
     * 根据手机号码查询用户信息
     *
     * @param phone
     * @author Jiangshijian
     * @date 2024/4/8
     */
    BizUserInfo getByPhone(String phone);

    /**
     * 根据用户名查询用户信息
     * @param username
     * @return
     */
    BizUserInfo getByUsername(String username);


    /**
     * 获取当前登录用户信息
     * @return
     */
    BizUserInfoResponse getCurrentUserInfo();

    /**
     * 重置密码
     *
     * @param request
     * @author Jiangshijian
     * @date 2024/4/8
     */
    void resetPassWord(UserPasswordResetRequest request);

    /**
     * 手机号注册
     *
     * @param request
     * @author Jiangshijian
     * @date 2024/4/8
     */
    void register(UserRegisterRequest request);

    /**
     * 随机生成一个6-8位的数字作为用户编号
     * @author Jiangshijian
     * @date 2024/4/8
     */
    long randomUserNo();
}
