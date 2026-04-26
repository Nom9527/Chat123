package com.fw.admin.dictionary.controller;

import com.fw.admin.dictionary.response.SysDictionaryResponse;
import com.fw.admin.dictionary.request.SysDictionaryPageRequest;
import com.fw.admin.dictionary.request.SysDictionaryRequest;
import com.fw.admin.dictionary.service.SysDictionaryService;
import com.fw.framework.common.web.AbstractController;
import com.fw.framework.common.web.Response;
import com.fw.framework.mybatis.plus.page.PageInfo;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.enums.ParameterIn;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.*;

/**
 * <p>
 * 字典表 前端控制器
 * </p>
 *
 * @author Jiangshijian
 * @since 2024-04-11
 */
@RestController
@RequestMapping("/sys/dictionary")
@Tag(name = "数据字典")
public class SysDictionaryController extends AbstractController {
    @Resource
    SysDictionaryService sysDictionaryService;

    @PostMapping
    @Operation(summary = "添加/修改")
    public Response save(@RequestBody SysDictionaryRequest request) {
        sysDictionaryService.save(request);
        return success();
    }

    @DeleteMapping("{id}")
    @Operation(summary = "删除")
    @Parameter(in = ParameterIn.PATH, name = "id", description = "分页列表的id", required = true, schema = @Schema(type = "Long"))
    public Response del(@PathVariable long id) {
        sysDictionaryService.del(id);
        return success();
    }

    @PutMapping("enable/{id}")
    @Operation(summary = "启用/停用")
    @Parameter(in = ParameterIn.PATH, name = "id", description = "分页列表的id", required = true, schema = @Schema(type = "Long"))
    public Response enable(@PathVariable long id) {
        sysDictionaryService.enable(id);
        return success();
    }

    @GetMapping
    @Operation(summary = "分页查询")
    public Response<PageInfo<SysDictionaryResponse>> page(SysDictionaryPageRequest request) {
        return success(sysDictionaryService.page(request));
    }
}
