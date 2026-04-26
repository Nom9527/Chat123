package com.fw.admin.system.controller;

import com.fw.admin.system.request.SysRoleQryRequest;
import com.fw.admin.system.request.SysRoleRequest;
import com.fw.admin.system.response.SysRoleResponse;
import com.fw.admin.system.service.SysRoleService;
import com.fw.framework.common.web.AbstractController;
import com.fw.framework.common.web.Response;
import com.fw.framework.mybatis.plus.page.PageInfo;
import com.google.common.collect.Lists;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * <p>
 * 角色管理 前端控制器
 * </p>
 *
 * @author Jiangshijian
 * @since 2024-03-14
 */
@RestController
@RequestMapping("/sys/role")
@Tag(name = "角色管理接口")
public class SysRoleController extends AbstractController {
    @Resource
    SysRoleService sysRoleService;

    @GetMapping("page")
    @Operation(summary = "分页")
    @PreAuthorize("@ss.hasPermission('sys:role:page')")
    public Response<PageInfo<SysRoleResponse>> page(SysRoleQryRequest params) {
        return success(sysRoleService.page(params));
    }

    @GetMapping("list")
    @Operation(summary = "列表")
    @PreAuthorize("@ss.hasPermission('sys:role:list')")
    public Response<List<SysRoleResponse>> list() {
        return success(sysRoleService.all());
    }

    @GetMapping("{id}")
    @Operation(summary = "信息")
    @PreAuthorize("@ss.hasPermission('sys:role:info')")
    public Response<SysRoleResponse> get(@PathVariable("id") Long id) {
        return success(sysRoleService.get(id));
    }

    @PostMapping
    @Operation(summary = "保存")
    @PreAuthorize("@ss.hasPermission('sys:role:save')")
    public Response save(@RequestBody SysRoleRequest dto) {
        sysRoleService.save(dto);
        return success();
    }

    @PutMapping
    @Operation(summary = "修改")
    @PreAuthorize("@ss.hasPermission('sys:role:update')")
    public Response update(@RequestBody SysRoleRequest dto) {
        sysRoleService.update(dto);
        return success();
    }

    @DeleteMapping
    @Operation(summary = "删除")
    @PreAuthorize("@ss.hasPermission('sys:role:delete')")
    public Response delete(@RequestBody Long[] ids) {
        sysRoleService.delete(Lists.newArrayList(ids));
        return success();
    }
}
