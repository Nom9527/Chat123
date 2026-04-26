package com.fw.biz.system.service;

import com.fw.biz.system.request.BizAppletLoginRequest;
import com.fw.biz.system.request.LoginRequest;
import com.fw.biz.system.response.BizAccessTokenResponse;
import com.fw.biz.system.response.LoginResponse;

public interface BizLoginService {

    /**
     * 登录
     *
     * @param request
     * @author Jiangshijian
     * @date 2024/1/16
     */
    LoginResponse login(LoginRequest request);

    /**
     * 刷新token
     * @return
     */
    LoginResponse refreshToken();

    /**
     * 小程序登录
     *
     * @param request
     * @author Jiangshijian
     * @date 2024/3/7
     */
    LoginResponse appletLogin(BizAppletLoginRequest request);

    /**
     * 获取AccessToken
     *
     * @param refresh 默认为false，true：是；false：否
     * @author Jiangshijian
     * @date 2024/3/8
     */
    BizAccessTokenResponse getAccessToken(boolean refresh);
}
