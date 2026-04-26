package com.fw.admin.system.service.impl;

import cn.hutool.cache.impl.TimedCache;
import cn.hutool.captcha.CaptchaUtil;
import cn.hutool.captcha.LineCaptcha;
import cn.hutool.crypto.digest.BCrypt;
import cn.hutool.json.JSONUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.fw.admin.system.authenticate.service.AdminTokenService;
import com.fw.admin.system.entity.SysUser;
import com.fw.admin.system.request.LoginRequest;
import com.fw.admin.system.response.LoginResponse;
import com.fw.admin.system.service.AdminLoginService;
import com.fw.admin.system.service.SysUserService;
import com.fw.framework.common.enums.Status;
import com.fw.framework.common.exception.ErrorCode;
import com.fw.framework.common.exception.ExceptionTool;
import com.fw.framework.security.core.reponse.AuthenticateResponse;
import com.fw.framework.security.core.util.SecurityUtils;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletResponse;
import lombok.SneakyThrows;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;

import java.util.Objects;

/**
 * @Author jiang
 * @Date 2023/5/8
 */
@Service
@Slf4j
public class AdminLoginServiceImpl implements AdminLoginService {
    //5分钟过期
    TimedCache<String, String> captcha = new TimedCache<>(300000);

    @Resource
    SysUserService sysUserService;

    @Resource
    AdminTokenService adminTokenService;

    @Override
    @SneakyThrows
    public void createCaptcha(HttpServletResponse response, String uuid) {
        response.setContentType("image/gif");
        response.setHeader("Pragma", "No-cache");
        response.setHeader("Cache-Control", "no-cache");
        response.setDateHeader("Expires", 0);

        //生成验证码
        LineCaptcha lineCaptcha = CaptchaUtil.createLineCaptcha(150, 40, 4, 0);
        lineCaptcha.createCode();
        lineCaptcha.write(response.getOutputStream());
        captcha.put(uuid, lineCaptcha.getCode().toLowerCase());
    }

    @Override
    public boolean checkCaptcha(String uuid, String code) {
        code = code.toLowerCase();
        log.info(JSONUtil.toJsonStr(captcha));
        String serverCode = captcha.get(uuid, false);
        ExceptionTool.assertNotNull(serverCode, ErrorCode.LOGIN_ERROR, "验证码已过期");
        ExceptionTool.assertTrue(code.equals(serverCode), ErrorCode.LOGIN_ERROR, "验证码错误");
        captcha.remove(uuid);
        return true;
    }

    @Override
    public LoginResponse login(LoginRequest request) {
        if (StringUtils.isNotBlank(request.getCode())) {
            this.checkCaptcha(request.getUuid(), request.getCode());
        }
        ExceptionTool.assertNotNull(request.getUserName(), ErrorCode.PARAM_ERROR);
        SysUser user = sysUserService.getOne(new LambdaQueryWrapper<SysUser>().eq(SysUser::getStatus, Status.normal).eq(SysUser::getUsername, request.getUserName()));
        ExceptionTool.assertNotNull(user, ErrorCode.LOGIN_USER_NOT_EXIST);
        //本地账户登录
        ExceptionTool.assertTrue(BCrypt.checkpw(request.getPassword(), user.getPassword()), ErrorCode.LOGIN_PASSWORD_ERROR);
        ExceptionTool.assertTrue(Objects.equals(user.getStatus(), 1), ErrorCode.LOGIN_USER_NOT_EXIST);
        AuthenticateResponse auth = adminTokenService.createToken(user);
        ExceptionTool.assertNotNull(auth, ErrorCode.BUSINESS_ERROR, "登录失败");
        return LoginResponse
                .builder()
                .token(auth.getToken())
                .userName(auth.getUserName())
                .userId(auth.getUserId())
                .expire(auth.getExpireTime())
                .build();
    }

    @Override
    public void loginOut() {
        adminTokenService.removeUserId(SecurityUtils.getLoginUserId());
    }
}
