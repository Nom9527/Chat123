package com.fw.biz.system.authenticate.service.impl;

import com.fw.biz.system.authenticate.service.BizTokenService;
import com.fw.biz.system.config.BizSystemConfig;
import com.fw.biz.system.entity.BizUserInfo;
import com.fw.biz.system.service.BizUserInfoService;
import com.fw.framework.common.enums.UserTypeEnum;
import com.fw.framework.security.core.reponse.AuthenticateResponse;
import com.fw.framework.security.core.service.SysTokenService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import jakarta.annotation.Resource;

/**
 * @Author jiangshijian
 * @Date 2023/12/30
 */
@Service
public class BizTokenServiceImpl implements BizTokenService {

    @Autowired
    SysTokenService sysTokenService;

    @Resource
    BizSystemConfig bizSystemConfig;

    @Resource
    BizUserInfoService bizUserInfoService;

    @Override
    public AuthenticateResponse createToken(Long userId) {
        return this.createToken(bizUserInfoService.getById(userId));
    }

    @Override
    public AuthenticateResponse createToken(BizUserInfo userInfo) {
        if (null == userInfo) {
            return null;
        }
        return sysTokenService.createToken(userInfo.getId(), UserTypeEnum.APP.getValue(), bizSystemConfig.getToken_expires(), userInfo.getNickName());
    }

    @Override
    public AuthenticateResponse removeToken(String token) {
        return sysTokenService.removeToken(token);
    }

    @Override
    public AuthenticateResponse checkToken(String token) {
        return sysTokenService.checkToken(token);
    }

    @Override
    public AuthenticateResponse removeUserId(Long userId) {
        return sysTokenService.removeUserId(userId, UserTypeEnum.APP.getValue());
    }

    @Override
    public AuthenticateResponse checkUserId(Long userId) {
        return sysTokenService.checkUserId(userId, UserTypeEnum.APP.getValue());
    }

    @Override
    public AuthenticateResponse refreshTokenByUserId(Long userId) {
        return sysTokenService.refreshTokenByUserId(userId, UserTypeEnum.APP.getValue(), bizSystemConfig.getToken_expires());
    }

    @Override
    public AuthenticateResponse refreshToken(String token) {
        return sysTokenService.refreshToken(token, bizSystemConfig.getToken_expires());
    }
}
