//package com.fw.biz.system.controller;
//
//import com.fw.biz.system.response.BizAreaInfoResponse;
//import com.fw.biz.system.response.BizAreaInfoTreeResponse;
//import com.fw.biz.system.service.BizAreaInfoService;
//import com.fw.framework.common.web.AbstractController;
//import com.fw.framework.common.web.Response;
//import io.swagger.v3.oas.annotations.Operation;
//import io.swagger.v3.oas.annotations.tags.Tag;
//import jakarta.annotation.Resource;
//import org.springframework.web.bind.annotation.GetMapping;
//import org.springframework.web.bind.annotation.PathVariable;
//import org.springframework.web.bind.annotation.RequestMapping;
//import org.springframework.web.bind.annotation.RestController;
//
//import java.util.List;
//
///**
// * <p>
// * 地域信息 前端控制器
// * </p>
// *
// * @author Jiangshijian
// * @since 2024-02-02
// */
//@RestController
//@RequestMapping("/areaInfo")
//@Tag(name = "地域信息")
//public class BizAreaInfoController extends AbstractController {
//    @Resource
//    BizAreaInfoService bizAreaInfoService;
//
//    @GetMapping("/list")
//    @Operation(summary = "获取中国的省份")
//    public Response<List<BizAreaInfoResponse>> get() {
//        return success(bizAreaInfoService.list(1L));
//    }
//
//    @GetMapping("/list/{parentId}")
//    @Operation(summary = "获取parentId获取下级地域信息")
//    public Response<List<BizAreaInfoResponse>> get(@PathVariable("parentId") Long parentId) {
//        return success(bizAreaInfoService.list(parentId));
//    }
//
//    @GetMapping("/tree")
//    @Operation(summary = "获取中国的省份,树形结果,默认到市")
//    public Response<List<BizAreaInfoTreeResponse>> tree() {
//        return success(bizAreaInfoService.tree(1L, 3));
//    }
//
//    @GetMapping("/tree/{parentId}")
//    @Operation(summary = "获取parentId获取下级地域信息,树形结果,默认到市")
//    public Response<List<BizAreaInfoTreeResponse>> tree(@PathVariable("parentId") Long parentId) {
//        return success(bizAreaInfoService.tree(parentId, 3));
//    }
//
//    @GetMapping("/tree/{parentId}/{lastType}")
//    @Operation(summary = "获取parentId和最大层级lastType获取下级地域信息,树形结果", description = "lastType:类型 1国家，2省，3市，4区")
//    public Response<List<BizAreaInfoTreeResponse>> tree(@PathVariable("parentId") Long parentId, @PathVariable("lastType") Integer lastType) {
//        return success(bizAreaInfoService.tree(parentId, lastType));
//    }
//}
