package com.fw.biz.system.api;

import com.fw.biz.api.request.OAuth2AccessTokenCreateRequest;
import com.fw.biz.api.response.OAuth2AccessTokenCheckResponse;
import com.fw.biz.api.response.OAuth2AccessTokenResponse;
import com.fw.biz.api.service.BizOAuth2TokenApiService;
import com.fw.biz.system.authenticate.service.BizTokenService;
import com.fw.framework.security.core.reponse.AuthenticateResponse;
import org.springframework.stereotype.Service;

import jakarta.annotation.Resource;

/**
 * @Author jiangshijian
 * @Date 2024/1/4
 */
@Service
public class BizOAuth2TokenApiServiceImpl implements BizOAuth2TokenApiService {

    @Resource
    BizTokenService bizTokenService;

    @Override
    public OAuth2AccessTokenResponse createAccessToken(OAuth2AccessTokenCreateRequest request) {
        return this.buildOAuth2AccessTokenResponse(bizTokenService.createToken(request.getUserId()));
    }

    @Override
    public OAuth2AccessTokenCheckResponse checkAccessToken(String accessToken) {
        return this.build(bizTokenService.checkToken(accessToken));
    }

    @Override
    public OAuth2AccessTokenResponse removeAccessToken(String accessToken) {
        return this.buildOAuth2AccessTokenResponse(bizTokenService.removeToken(accessToken));
    }

    @Override
    public OAuth2AccessTokenResponse refreshAccessToken(String refreshToken) {
        return this.buildOAuth2AccessTokenResponse(bizTokenService.refreshToken(refreshToken));
    }

    private OAuth2AccessTokenResponse buildOAuth2AccessTokenResponse(AuthenticateResponse response) {
        if (null == response) {
            return null;
        }
        return OAuth2AccessTokenResponse
                .builder()
                .userType(2)
                .userId(response.getUserId())
                .accessToken(response.getToken())
                .expiresTime(response.getExpireTime())
                .build();
    }

    private OAuth2AccessTokenCheckResponse build(AuthenticateResponse response) {
        if (null == response) {
            return null;
        }
        return OAuth2AccessTokenCheckResponse
                .builder()
                .userType(2)
                .userId(response.getUserId())
                .scopes(response.getScopes())
                .build();
    }
}
