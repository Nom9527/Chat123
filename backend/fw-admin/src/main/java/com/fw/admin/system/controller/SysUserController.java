package com.fw.admin.system.controller;

import com.fw.admin.system.dto.SysUserExcelDto;
import com.fw.admin.system.request.SysUserQryRequest;
import com.fw.admin.system.request.SysUserRequest;
import com.fw.admin.system.request.SysUserUpdatePasswordRequest;
import com.fw.admin.system.response.SysUserResponse;
import com.fw.admin.system.service.SysUserService;
import com.fw.framework.common.excel.ExcelUtils;
import com.fw.framework.common.web.AbstractController;
import com.fw.framework.common.web.Response;
import com.fw.framework.mybatis.plus.page.PageInfo;
import com.fw.framework.security.core.util.SecurityUtils;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.enums.ParameterIn;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.Arrays;
import java.util.List;

/**
 * <p>
 * 系统用户 前端控制器
 * </p>
 *
 * @author Jiangshijian
 * @since 2024-03-14
 */
@RestController
@RequestMapping("/sys/user")
@Tag(name = "系统用户管理接口")
public class SysUserController extends AbstractController {

    @Resource
    SysUserService sysUserService;

    @GetMapping("page")
    @Operation(summary = "分页")
    @PreAuthorize("@ss.hasPermission('sys:user:page')")
    public Response<PageInfo<SysUserResponse>> page(SysUserQryRequest request) {
        return success(sysUserService.page(request));
    }

    @GetMapping("{id}")
    @Operation(summary = "信息")
    @PreAuthorize("@ss.hasPermission('sys:user:info')")
    public Response<SysUserResponse> get(@PathVariable("id") Long id) {
        return success(sysUserService.get(id));
    }

    @GetMapping("info")
    @Operation(summary = "登录用户信息")
    public Response<SysUserResponse> info() {
        return success(sysUserService.get(SecurityUtils.getLoginUserId()));
    }

    @PutMapping("password")
    @Operation(summary = "修改密码")
    public Response password(@RequestBody SysUserUpdatePasswordRequest request) {
        sysUserService.updatePassword(request);
        return success();
    }

    @PostMapping
    @Operation(summary = "保存")
    @PreAuthorize("@ss.hasPermission('sys:user:save')")
    public Response save(@RequestBody SysUserRequest request) {
        sysUserService.save(request);
        return success();
    }

    @PutMapping
    @Operation(summary = "修改")
    @PreAuthorize("@ss.hasPermission('sys:user:update')")
    public Response update(@RequestBody SysUserRequest request) {
        sysUserService.update(request);
        return success();
    }

    @DeleteMapping
    @Operation(summary = "删除")
    @PreAuthorize("@ss.hasPermission('sys:user:delete')")
    public Response delete(@RequestBody Long[] ids) {
        //效验数据
        sysUserService.delete(Arrays.asList(ids));
        return success();
    }

    @GetMapping("export")
    @Operation(summary = "导出")
    @PreAuthorize("@ss.hasPermission('sys:user:export')")
    @Parameter(in = ParameterIn.QUERY, name = "username", description = "用户名", schema = @Schema(type = "String"))
    public void export(SysUserQryRequest request, HttpServletResponse response) throws Exception {
        List<SysUserResponse> list = sysUserService.list(request);
        ExcelUtils.exportExcelToTarget(response, null, "用户管理", list, SysUserExcelDto.class);
    }
}
