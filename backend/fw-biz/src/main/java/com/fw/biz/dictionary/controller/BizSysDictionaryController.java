package com.fw.biz.dictionary.controller;

import com.fw.biz.dictionary.response.BizSysDictionaryResponse;
import com.fw.biz.dictionary.service.BizSysDictionaryService;
import com.fw.framework.common.web.AbstractController;
import com.fw.framework.common.web.Response;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Operation;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.annotation.Resource;

import java.util.List;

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
@Tag(name = "字典")
public class BizSysDictionaryController extends AbstractController {
    @Resource
    BizSysDictionaryService bizSysDictionaryService;

    @GetMapping("code/{code}")
    @Operation(summary = "根据code获取字典", hidden = true)
    public Response<List<BizSysDictionaryResponse>> getDicByCode(@PathVariable String code) {
        return success(bizSysDictionaryService.getDicByCode(code));
    }

    @GetMapping("parent/{code}")
    @Operation(summary = "根据parentCode获取字典", hidden = true)
    public Response<List<BizSysDictionaryResponse>> getDicByParentCode(@PathVariable("code") String parentCode) {
        return success(bizSysDictionaryService.getDicByParentCode(parentCode));
    }

    @GetMapping("code/{code}/{key}")
    @Operation(summary = "根据code和key获取字典", hidden = true)
    public Response<BizSysDictionaryResponse> getValue(@PathVariable("code") String code, @PathVariable("key") String dicKey) {
        return success(bizSysDictionaryService.getValue(code, dicKey));
    }
}
