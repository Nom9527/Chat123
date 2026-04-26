package com.fw.admin.system.authenticate.service.impl;

import com.fw.admin.system.authenticate.service.AdminTokenService;
import com.fw.admin.system.config.AdminSystemConfig;
import com.fw.admin.system.entity.SysUser;
import com.fw.admin.system.service.SysRoleUserService;
import com.fw.admin.system.service.SysUserService;
import com.fw.framework.common.enums.UserTypeEnum;
import com.fw.framework.security.core.reponse.AuthenticateResponse;
import com.fw.framework.security.core.service.SysTokenService;
import com.google.common.collect.Lists;
import org.springframework.stereotype.Service;

import jakarta.annotation.Resource;
import java.util.List;

/**
 * @Author jiangshijian
 * @Date 2023/12/30
 */
@Service
public class AdminTokenServiceImpl implements AdminTokenService {

    @Resource
    SysTokenService sysTokenService;

    @Resource
    SysUserService sysUserService;

    @Resource
    SysRoleUserService sysUserRoleService;

    @Resource
    AdminSystemConfig adminSystemConfig;

    @Override
    public AuthenticateResponse createToken(Long userId) {
        return this.createToken(sysUserService.getById(userId));
    }

    @Override
    public AuthenticateResponse createToken(SysUser sysUser) {
        if (null == sysUser) {
            return null;
        }
        List<String> roles = sysUserRoleService.getRoleCodes(sysUser.getId());
        List<String> permissions = sysUserService.getPermissions(sysUser);
        return sysTokenService.createToken(sysUser.getId(), UserTypeEnum.ADMIN.getValue(), adminSystemConfig.getToken_expires(), sysUser.getUsername(), Lists.newArrayList(), roles, permissions, sysUser.getSuperAdmin());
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
        return sysTokenService.removeUserId(userId, UserTypeEnum.ADMIN.getValue());
    }

    @Override
    public AuthenticateResponse checkUserId(Long userId) {
        return sysTokenService.checkUserId(userId, UserTypeEnum.ADMIN.getValue());
    }

    @Override
    public AuthenticateResponse refreshTokenByUserId(Long userId) {
        return sysTokenService.refreshTokenByUserId(userId, UserTypeEnum.ADMIN.getValue(), adminSystemConfig.getToken_expires());
    }

    @Override
    public AuthenticateResponse refreshToken(String token) {
        return sysTokenService.refreshToken(token, adminSystemConfig.getToken_expires());
    }
}
