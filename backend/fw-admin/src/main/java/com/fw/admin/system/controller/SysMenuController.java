package com.fw.admin.system.controller;

import com.fw.admin.system.enums.MenuTypeEnum;
import com.fw.admin.system.request.SysMenuRequest;
import com.fw.admin.system.response.SysMenuResponse;
import com.fw.admin.system.service.SysMenuService;
import com.fw.admin.system.service.SysUserService;
import com.fw.framework.common.web.AbstractController;
import com.fw.framework.common.web.Response;
import com.fw.framework.security.core.util.SecurityUtils;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.enums.ParameterIn;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * <p>
 * 菜单管理 前端控制器
 * </p>
 *
 * @author Jiangshijian
 * @since 2024-03-14
 */
@RestController
@RequestMapping("/sys/menu")
@Tag(name = "菜单管理接口")
public class SysMenuController extends AbstractController {
    @Resource
    SysMenuService sysMenuService;

    @Resource
    SysUserService sysUserService;

    @GetMapping("nav")
    @Operation(summary = "导航")
    public Response<List<SysMenuResponse>> nav() {
        return success(sysMenuService.getUserMenuList(SecurityUtils.getLoginUserId(), MenuTypeEnum.MENU.value()));
    }

    @GetMapping("permissions")
    @Operation(summary = "权限标识")
    public Response<List<String>> permissions() {
        return success(sysUserService.getPermissions(SecurityUtils.getLoginUserId()));
    }

    @GetMapping("list")
    @Operation(summary = "列表")
    @Parameter(in = ParameterIn.QUERY, name = "type", description = "菜单类型 0：菜单 1：按钮  null：全部", schema = @Schema(type = "int"))
    @PreAuthorize("@ss.hasPermission('sys:menu:list')")
    public Response<List<SysMenuResponse>> list(Integer type) {
        return success(sysMenuService.getAllMenuList(type));
    }

    @GetMapping("{id}")
    @Operation(summary = "信息")
    @PreAuthorize("@ss.hasPermission('sys:menu:info')")
    public Response<SysMenuResponse> get(@PathVariable("id") Long id) {
        return success(sysMenuService.get(id));
    }

    @PostMapping
    @Operation(summary = "保存")
    @PreAuthorize("@ss.hasPermission('sys:menu:save')")
    public Response save(@RequestBody SysMenuRequest dto) {
        sysMenuService.save(dto);
        return success();
    }

    @PutMapping
    @Operation(summary = "修改")
    @PreAuthorize("@ss.hasPermission('sys:menu:update')")
    public Response update(@RequestBody SysMenuRequest dto) {
        sysMenuService.update(dto);
        return success();
    }

    @DeleteMapping("{id}")
    @Operation(summary = "删除")
    @PreAuthorize("@ss.hasPermission('sys:menu:delete')")
    public Response delete(@PathVariable("id") Long id) {
        sysMenuService.delete(id);
        return success();
    }

    @GetMapping("select")
    @Operation(summary = "角色菜单权限")
//    @PreAuthorize("@ss.hasPermission('sys:menu:select')")
    public Response<List<SysMenuResponse>> select() {
        return success(sysMenuService.getUserMenuList(SecurityUtils.getLoginUserId(), null));
    }
}
