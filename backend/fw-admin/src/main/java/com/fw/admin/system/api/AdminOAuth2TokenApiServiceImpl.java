package com.fw.admin.system.api;

import com.fw.admin.api.request.OAuth2AccessTokenCreateRequest;
import com.fw.admin.api.response.OAuth2AccessTokenCheckResponse;
import com.fw.admin.api.response.OAuth2AccessTokenResponse;
import com.fw.admin.api.service.AdminOAuth2TokenApiService;
import com.fw.admin.system.authenticate.service.AdminTokenService;
import com.fw.framework.security.core.reponse.AuthenticateResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * @Author jiangshijian
 * @Date 2023/12/30
 */
@Service
public class AdminOAuth2TokenApiServiceImpl implements AdminOAuth2TokenApiService {
    @Autowired
    AdminTokenService adminTokenService;

    @Override
    public OAuth2AccessTokenResponse createAccessToken(OAuth2AccessTokenCreateRequest request) {
        return this.buildOAuth2AccessTokenResponse(adminTokenService.createToken(request.getUserId()));
    }

    @Override
    public OAuth2AccessTokenCheckResponse checkAccessToken(String accessToken) {
        return this.build(adminTokenService.checkToken(accessToken));

    }

    @Override
    public OAuth2AccessTokenResponse removeAccessToken(String accessToken) {
        return this.buildOAuth2AccessTokenResponse(adminTokenService.removeToken(accessToken));
    }

    @Override
    public OAuth2AccessTokenResponse refreshAccessToken(String refreshToken) {
        return this.buildOAuth2AccessTokenResponse(adminTokenService.refreshToken(refreshToken));
    }

    private OAuth2AccessTokenResponse buildOAuth2AccessTokenResponse(AuthenticateResponse response) {
        if (null == response) {
            return null;
        }
        return OAuth2AccessTokenResponse
                .builder()
                .userType(1)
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
                .userType(response.getUserType())
                .userId(response.getUserId())
                .scopes(response.getScopes())
                .roles(response.getRoles())
                .permissions(response.getPermissions())
                .build();
    }
}
