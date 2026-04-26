package com.fw.admin.system.controller;

import com.fw.admin.system.request.SysDeptRequest;
import com.fw.admin.system.response.SysDeptResponse;
import com.fw.admin.system.service.SysDeptService;
import com.fw.framework.common.web.AbstractController;
import com.fw.framework.common.web.Response;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * <p>
 * 部门管理 前端控制器
 * </p>
 *
 * @author Jiangshijian
 * @since 2024-03-14
 */
@RestController
@RequestMapping("/sys/dept")
@Tag(name = "部门管理")
public class SysDeptController extends AbstractController {
    @Resource
    SysDeptService sysDeptService;

    @GetMapping("list")
    @Operation(summary = "列表")
    @PreAuthorize("@ss.hasPermission('sys:dept:list')")
    public Response<List<SysDeptResponse>> list() {
        return success(sysDeptService.all());
    }

    @GetMapping("{id}")
    @Operation(summary = "信息")
    @PreAuthorize("@ss.hasPermission('sys:dept:info')")
    public Response<SysDeptResponse> get(@PathVariable("id") Long id) {
        return success(sysDeptService.get(id));
    }

    @PostMapping
    @Operation(summary = "保存")
    @PreAuthorize("@ss.hasPermission('sys:dept:save')")
    public Response save(@RequestBody SysDeptRequest request) {
        sysDeptService.save(request);
        return success();
    }

    @PutMapping
    @Operation(summary = "修改")
    @PreAuthorize("@ss.hasPermission('sys:dept:update')")
    public Response update(@RequestBody SysDeptRequest request) {
        sysDeptService.update(request);
        return success();
    }

    @DeleteMapping("{id}")
    @Operation(summary = "删除")
    @PreAuthorize("@ss.hasPermission('sys:dept:delete')")
    public Response delete(@PathVariable("id") Long id) {
        sysDeptService.delete(id);
        return success();
    }
}
