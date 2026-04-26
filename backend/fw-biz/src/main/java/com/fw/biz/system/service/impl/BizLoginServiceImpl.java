package com.fw.biz.system.service.impl;

import cn.hutool.core.util.RandomUtil;
import cn.hutool.crypto.digest.BCrypt;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.fw.biz.system.authenticate.service.BizTokenService;
import com.fw.biz.system.config.AppIdConfig;
import com.fw.biz.system.config.AppIdConfigUtil;
import com.fw.biz.system.entity.BizUserInfo;
import com.fw.biz.system.enums.SmsType;
import com.fw.biz.system.request.BizAppletLoginRequest;
import com.fw.biz.system.request.LoginRequest;
import com.fw.biz.system.response.BizAccessTokenResponse;
import com.fw.biz.system.response.LoginResponse;
import com.fw.biz.system.service.BizCommonService;
import com.fw.biz.system.service.BizLoginService;
import com.fw.biz.system.service.BizUserInfoService;
import com.fw.framework.common.enums.AppType;
import com.fw.framework.common.exception.ErrorCode;
import com.fw.framework.common.exception.ExceptionTool;
import com.fw.framework.common.util.ReqUtils;
import com.fw.framework.security.core.reponse.AuthenticateResponse;
import com.fw.framework.security.core.util.SecurityUtils;
import com.fw.framework.thirdLogin.core.entity.BizOpenUser;
import com.fw.framework.thirdLogin.core.qq.request.QQAppletLoginRequest;
import com.fw.framework.thirdLogin.core.qq.service.QQLoginService;
import com.fw.framework.thirdLogin.core.service.BizOpenUserService;
import com.fw.framework.thirdLogin.core.tiktok.request.TiktokAppletLoginRequest;
import com.fw.framework.thirdLogin.core.tiktok.service.TiktokLoginService;
import com.fw.framework.thirdLogin.core.wechat.request.WechatAppletLoginRequest;
import com.fw.framework.thirdLogin.core.wechat.service.WechatLoginService;
import org.apache.commons.lang3.StringUtils;
import org.apache.poi.hssf.record.DVALRecord;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Service;

import jakarta.annotation.Resource;
import org.springframework.transaction.annotation.Transactional;

import java.util.Objects;

/**
 * @Author jiangshijian
 * @Date 2024/1/16
 */
@Service
public class BizLoginServiceImpl implements BizLoginService {
    @Resource
    BizUserInfoService bizUserInfoService;

    @Resource
    BizTokenService bizTokenService;

    @Resource
    QQLoginService qqLoginService;

    @Resource
    WechatLoginService wechatLoginService;

    @Resource
    TiktokLoginService tiktokLoginService;

    @Resource
    BizOpenUserService bizOpenUserService;

    @Resource
    BizCommonService bizCommonService;

    @Override
    public LoginResponse login(LoginRequest request) {
        if (StringUtils.equals(request.getUserName(), "0")) {
            request.setUserName(null);
        }
        ExceptionTool.assertNotNull(request.getUserName(), ErrorCode.PARAM_ERROR);
        Integer type = request.getType();
        BizUserInfo user;
        if (type == 1) {
            user = bizUserInfoService.getOne(new LambdaQueryWrapper<BizUserInfo>().eq(BizUserInfo::getUserName, request.getUserName()));
            if (user == null) {
                ExceptionTool.assertNotNull(user,
                        ErrorCode.BUSINESS_ERROR,
                        "账号不存在");
            }
            ExceptionTool.assertTrue(BCrypt.checkpw(request.getPassword(), user.getPassword()), ErrorCode.LOGIN_PASSWORD_ERROR);
        } else {
            user = bizUserInfoService.getOne(new LambdaQueryWrapper<BizUserInfo>().eq(BizUserInfo::getPhone, request.getUserName()));
            if (user == null) {
                ExceptionTool.assertNotNull(user,
                        ErrorCode.BUSINESS_ERROR,
                        "账号不存在");
            }
            ExceptionTool.assertTrue(BCrypt.checkpw(request.getPassword(), user.getPassword()), ErrorCode.LOGIN_PASSWORD_ERROR);
        }
        ExceptionTool.assertNotNull(user, ErrorCode.LOGIN_USER_NOT_EXIST);
        return this.buildToken(user);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public LoginResponse refreshToken() {
        String token = ReqUtils.getToken();
        AuthenticateResponse auth = bizTokenService.refreshToken(token);
        return LoginResponse
                .builder()
                .token(auth.getToken())
                .userName(auth.getUserName())
                .userId(auth.getUserId())
                .expireTime(auth.getExpireTime())
                .build();
    }

    @Override
    public LoginResponse appletLogin(BizAppletLoginRequest request) {
        BizOpenUser openUser = null;
        AppType appType = ReqUtils.getAppType();
        String appName = ReqUtils.getAppName();
        AppIdConfig.AppConfig appIdConfig = AppIdConfigUtil.getByAppName(appName);
        switch (appType) {
            case QQ -> openUser = qqLoginService.appletLogin(QQAppletLoginRequest
                    .builder()
                    .appId(appIdConfig.getAppId())
                    .code(request.getCode())
                    .encryptedData(request.getEncryptedData())
                    .iv(request.getIv())
                    .build());
            case WECHAT -> openUser = wechatLoginService.appletLogin(WechatAppletLoginRequest
                    .builder()
                    .appId(appIdConfig.getAppId())
                    .code(request.getCode())
                    .encryptedData(request.getEncryptedData())
                    .iv(request.getIv())
                    .build());
            case TIKTOK -> openUser = tiktokLoginService.appletLogin(TiktokAppletLoginRequest
                    .builder()
                    .appId(appIdConfig.getAppId())
                    .code(request.getCode())
                    .encryptedData(request.getEncryptedData())
                    .iv(request.getIv())
                    .build());
            default -> ExceptionTool.createBizException(ErrorCode.BUSINESS_ERROR, "不支持的应用平台");
        }
        return this.buildToken(this.checkUserInfo(openUser));
    }

    @Override
    public BizAccessTokenResponse getAccessToken(boolean refresh) {
        String accessToken = null;
        AppType appType = ReqUtils.getAppType();
        String appName = ReqUtils.getAppName();
        AppIdConfig.AppConfig appIdConfig = AppIdConfigUtil.getByAppName(appName);

        switch (appType) {
            case QQ -> accessToken = qqLoginService.getAccessToken(appIdConfig.getAppId(), refresh);
            case WECHAT -> accessToken = wechatLoginService.getAccessToken(appIdConfig.getAppId(), refresh);
            case TIKTOK -> accessToken = tiktokLoginService.getAccessToken(appIdConfig.getAppId(), refresh);
            default -> ExceptionTool.createBizException(ErrorCode.BUSINESS_ERROR, "不支持的应用平台");
        }
        return BizAccessTokenResponse
                .builder()
                .accessToken(accessToken)
                .appId(appIdConfig.getAppId())
                .build();
    }

    /**
     * 构造token
     *
     * @param user
     * @author Jiangshijian
     * @date 2024/3/7
     */
    private LoginResponse buildToken(BizUserInfo user) {
        ExceptionTool.assertTrue(Objects.equals(user.getEnabled(), 1), ErrorCode.LOGIN_USER_NOT_EXIST);
        ExceptionTool.assertTrue(Objects.equals(user.getStatus(), 1), ErrorCode.LOGIN_USER_NOT_EXIST);
        AuthenticateResponse auth = bizTokenService.createToken(user);
        ExceptionTool.assertNotNull(auth, ErrorCode.BUSINESS_ERROR, "登录失败");
        return LoginResponse
                .builder()
                .token(auth.getToken())
                .userName(auth.getUserName())
                .userId(auth.getUserId())
                .expireTime(auth.getExpireTime())
                .build();
    }

    /**
     * 更新用户信息
     *
     * @param openUser
     * @author Jiangshijian
     * @date 2024/3/7
     */
    private BizUserInfo checkUserInfo(BizOpenUser openUser) {
        ExceptionTool.assertNotNull(openUser, ErrorCode.BUSINESS_ERROR, "openUser不能为空");
        BizUserInfo userInfo = null;
        if (null != openUser.getUserId()) {
            userInfo = bizUserInfoService.getById(openUser.getUserId());
        }
        if (null == userInfo) {
            //生成一个userNo
            //需要创建一个用户
            userInfo = new BizUserInfo();
            userInfo.setAppName(ReqUtils.getAppName());
            userInfo.setUserNo(bizUserInfoService.randomUserNo() + "");
            userInfo.setNickName(openUser.getNickName());
            userInfo.setPhoto(openUser.getPhoto());
            userInfo.setSource(openUser.getOpenType());
            bizUserInfoService.save(userInfo);
            //反向更新openUser
            BizOpenUser update = new BizOpenUser();
            update.setUserId(userInfo.getId());
            update.setId(openUser.getId());
            bizOpenUserService.updateById(update);
        }
        return userInfo;
    }
}
