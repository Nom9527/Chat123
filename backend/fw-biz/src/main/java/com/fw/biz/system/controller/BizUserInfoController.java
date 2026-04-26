package com.fw.biz.system.controller;

import com.fw.biz.chat.service.BizUserPhotoService;
import com.fw.biz.system.request.UserInfoRequest;
import com.fw.biz.system.request.UserPasswordChangeRequest;
import com.fw.biz.system.request.UserPasswordResetRequest;
import com.fw.biz.system.request.UserRegisterRequest;
import com.fw.biz.system.response.BizUserInfoResponse;
import com.fw.biz.system.service.BizUserInfoService;
import com.fw.framework.common.web.AbstractController;
import com.fw.framework.common.web.Response;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.annotation.security.PermitAll;
import org.springframework.web.bind.annotation.*;

import jakarta.annotation.Resource;

import java.util.List;

/**
 * <p>
 * 用户基本信息 前端控制器
 * </p>
 *
 * @author Jiangshijian
 * @since 2024-03-06
 */
@RestController
@RequestMapping("/userInfo")
@Tag(name = "用户基础信息")
public class BizUserInfoController extends AbstractController {
    @Resource
    BizUserInfoService bizUserInfoService;


    @Resource
    BizUserPhotoService bizUserPhotoService;

    @GetMapping("photos")
    @Operation(summary ="头像")
    public Response<List<String>> photos() {
        List<String> listUrls = bizUserPhotoService.listUrls();
        return success(listUrls);
    }

    @PutMapping("update")
    @Operation(summary ="修改用户信息")
    public Response update(@RequestBody UserInfoRequest request) {
        bizUserInfoService.update(request);
        return success();
    }

    @PutMapping("changePassWord")
    @Operation(summary ="修改密码", hidden = true)
    public Response changePassWord(@RequestBody UserPasswordChangeRequest request) {
        bizUserInfoService.changePassWord(request);
        return success();
    }

    @PermitAll
    @PutMapping("resetPassWord")
    @Operation(summary ="重置密码", hidden = true)
    public Response resetPassWord(@RequestBody UserPasswordResetRequest request) {
        bizUserInfoService.resetPassWord(request);
        return success();
    }

    @GetMapping
    @Operation(summary ="用户信息")
    public Response<BizUserInfoResponse> userInfo() {
        BizUserInfoResponse currentUserInfo = bizUserInfoService.getCurrentUserInfo();
        return success(currentUserInfo);
    }


    @PermitAll
    @PostMapping("register")
    @Operation(summary ="注册", hidden = true)
    public Response register(@RequestBody UserRegisterRequest request) {
        bizUserInfoService.register(request);
        return success();
    }
}
