package com.fw.biz.system.controller;

import com.fw.biz.system.request.BizAppletLoginRequest;
import com.fw.biz.system.request.LoginRequest;
import com.fw.biz.system.response.BizAccessTokenResponse;
import com.fw.biz.system.response.LoginResponse;
import com.fw.biz.system.service.BizLoginService;
import com.fw.framework.common.util.ReqUtils;
import com.fw.framework.common.web.AbstractController;
import com.fw.framework.common.web.Response;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.enums.ParameterIn;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.annotation.security.PermitAll;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.bind.annotation.*;

import java.util.Objects;

/**
 * @Author jiangshijian
 * @Date 2024/1/16
 */
@RestController
@RequestMapping("login")
@Tag(name = "登录相关")
public class BizLoginController extends AbstractController {
    @Resource
    BizLoginService bizLoginService;

    @PermitAll
    @PostMapping
    @Operation(summary = "登录")
    public Response<LoginResponse> login(@RequestBody LoginRequest request) {
        return success(bizLoginService.login(request));
    }

    @PostMapping("refreshToken")
    @Operation(summary = "刷新token")
    public Response<LoginResponse> refreshToken() {
        return success(bizLoginService.refreshToken());
    }


//    @PostMapping("applet")
//    @Operation(summary = "小程序授权登录")
//    public Response<LoginResponse> appletLogin(@RequestBody BizAppletLoginRequest request) {
//        return success(bizLoginService.appletLogin(request));
//    }

//    @GetMapping("accessToken")
//    @Operation(summary = "获取AccessToken")
//    @Parameter(in = ParameterIn.QUERY, name = "refresh", description = "是否刷新，默认为0，1：是；0：否", required = true, schema = @Schema(type = "int"))
//    public Response<BizAccessTokenResponse> accessToken(Integer refresh) {
//        return success(bizLoginService.getAccessToken(Objects.equals(refresh, 1)));
//    }

}
