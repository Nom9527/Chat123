package com.fw.admin.system.service;

import com.fw.admin.system.request.LoginRequest;
import com.fw.admin.system.response.LoginResponse;

import jakarta.servlet.http.HttpServletResponse;

public interface AdminLoginService {
    /**
     * 生成验证码
     *
     * @param response
     * @param uuid
     * @author Jiangshijian
     * @date 2024/3/15
     */
    void createCaptcha(HttpServletResponse response, String uuid);

    /**
     * 校验验证码
     * @param uuid
     * @param code
     * @author Jiangshijian
     * @date 2024/3/15
     */
    boolean checkCaptcha(String uuid, String code);

    /**
     * 登录
     *
     * @param request
     * @author jiang
     * @date 2023/5/8
     */
    LoginResponse login(LoginRequest request);

    /**
     * 退出登录
     *
     * @param
     * @author Jiangshijian
     * @date 2024/3/15
     */
    void loginOut();
}
