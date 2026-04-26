package com.fw.admin.system.controller;

import com.fw.admin.system.request.LoginRequest;
import com.fw.admin.system.response.LoginResponse;
import com.fw.admin.system.service.AdminLoginService;
import com.fw.framework.common.exception.ErrorCode;
import com.fw.framework.common.exception.ExceptionTool;
import com.fw.framework.common.web.AbstractController;
import com.fw.framework.common.web.Response;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.enums.ParameterIn;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.annotation.security.PermitAll;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.web.bind.annotation.*;

/**
 * @Author jiang
 * @Date 2023/5/8
 */
@RestController
@RequestMapping("login")
@Tag(name = "登录相关")
public class AdminLoginController extends AbstractController {
    @Resource
    AdminLoginService adminLoginService;

    @GetMapping(value = "captcha", produces = "application/octet-stream")
    @Operation(summary = "获取验证码")
    @Parameter(in = ParameterIn.QUERY, name = "uuid", required = true, schema = @Schema(type = "string"))
    @PermitAll
    public void captcha(HttpServletResponse response, String uuid) {
        ExceptionTool.assertNotBlank(uuid, ErrorCode.BUSINESS_ERROR, "uuid不能为空");
        //生成验证码
        adminLoginService.createCaptcha(response, uuid);
    }

    @PostMapping
    @Operation(summary = "登录")
    public Response<LoginResponse> login(@RequestBody LoginRequest request) {
        return success(adminLoginService.login(request));
    }

    @PostMapping("logout")
    @Operation(summary = "退出")
    public Response<LoginResponse> loginOut() {
        adminLoginService.loginOut();
        return success();
    }
}
