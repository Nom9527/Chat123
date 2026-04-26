package com.fw.admin.user.controller;

import com.fw.admin.chat.service.BizChatRoomUserService;
import com.fw.admin.user.entity.BizUserInfo;
import com.fw.admin.user.request.BizUpdateInviteCodeRequest;
import com.fw.admin.user.request.BizUserChatMangeRequest;
import com.fw.admin.user.request.BizUserQryRequest;
import com.fw.admin.user.response.BizUserResponse;
import com.fw.admin.user.service.BizUserInfoService;
import com.fw.framework.common.exception.BizException;
import com.fw.framework.common.web.Response;
import com.fw.framework.mybatis.plus.page.PageInfo;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.enums.ParameterIn;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;
import com.fw.framework.common.web.AbstractController;

/**
 * <p>
 * 用户基本信息 前端控制器
 * </p>
 *
 * @author allen
 * @since 2024-08-22
 */
@Slf4j
@RestController
@RequestMapping("/user")
@Tag(name = "用户信息")
public class BizUserInfoController extends AbstractController {

    @Resource
    private BizUserInfoService bizUserInfoService;

    @Resource
    private BizChatRoomUserService chatRoomUserService;

    @GetMapping("page")
    @Operation(summary = "分页")
//    @PreAuthorize("@ss.hasPermission('biz:user:page')")
    public Response<PageInfo<BizUserResponse>> page(BizUserQryRequest request) {
        return success(bizUserInfoService.page(request));
    }

    @PostMapping("handleUser/{id}")
    @Operation(summary = "处理用户-封禁/解封")
//    @PreAuthorize("@ss.hasPermission('biz:user:handleUser')")
    @Parameter(name = "id", description = "用户id", in = ParameterIn.PATH, schema = @Schema(type = "long"))
    public Response<Void> handleUser(@PathVariable("id") Long id) {
        bizUserInfoService.handleUser(id);
        return success();
    }

    @PostMapping("setMange")
    @Operation(summary = "设置管理员")
//    @PreAuthorize("@ss.hasPermission('biz:user:setMange')")
    public Response<Void> setMange(@RequestBody BizUserChatMangeRequest request) {
        chatRoomUserService.setMange(request);
        return success();
    }

    @PutMapping("updateInviteCode")
    @Operation(summary = "修改邀请码")
//    @PreAuthorize("@ss.hasPermission('biz:user:setMange')")
    public Response<Void> updateInviteCode(@RequestBody BizUpdateInviteCodeRequest request) {
        BizUserInfo userInfo = bizUserInfoService.findByUserNo(request.getInviteCode());
        if (userInfo != null && userInfo.getId() != request.getId()) {
            throw new BizException(-1, "邀请码已存在");
        }
        BizUserInfo bizUserInfo = new BizUserInfo();
        bizUserInfo.setId(request.getId());
        bizUserInfo.setUserNo(request.getInviteCode());
        bizUserInfoService.updateById(bizUserInfo);
        return success();
    }

}
