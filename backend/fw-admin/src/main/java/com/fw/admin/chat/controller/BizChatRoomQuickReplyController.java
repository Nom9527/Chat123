package com.fw.admin.chat.controller;

import com.fw.admin.chat.entity.BizChatRoomQuickReply;
import com.fw.admin.chat.request.BizChatRoomQuickReplyQryRequest;
import com.fw.admin.chat.service.BizChatRoomQuickReplyService;
import com.fw.framework.common.web.Response;
import com.fw.framework.mybatis.plus.page.PageInfo;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import com.fw.framework.common.web.AbstractController;

import java.util.Map;

/**
 * <p>
 * 快捷短语 前端控制器
 * </p>
 *
 * @author allen
 * @since 2024-08-22
 */
@Tag(name = "快捷短语")
@RestController
@RequestMapping("/chatRoomQuickReply")
public class BizChatRoomQuickReplyController extends AbstractController {

    @Resource
    private BizChatRoomQuickReplyService bizChatRoomQuickReplyService;

    @GetMapping("page")
    @Operation(summary = "分页")
//    @PreAuthorize("@ss.hasPermission('biz:chatRoomQuickReply:page')")
    public Response<PageInfo<BizChatRoomQuickReply>> page(BizChatRoomQuickReplyQryRequest request){
        PageInfo<BizChatRoomQuickReply> page = bizChatRoomQuickReplyService.page(request);
        return success(page);
    }

    @PostMapping
    @Operation(summary = "保存")
//    @PreAuthorize("@ss.hasPermission('biz:chatRoomQuickReply:save')")
    public Response<Void> save(@RequestBody BizChatRoomQuickReply dto){
        dto.setCreateTime(System.currentTimeMillis());
        bizChatRoomQuickReplyService.save(dto);
        return success();
    }

    @PutMapping
    @Operation(summary = "修改")
//    @PreAuthorize("@ss.hasPermission('biz:chatRoomQuickReply:update')")
    public Response<Void> update(@RequestBody BizChatRoomQuickReply dto){
        bizChatRoomQuickReplyService.updateById(dto);
        return success();
    }

    @DeleteMapping
    @Operation(summary = "删除")
//    @PreAuthorize("@ss.hasPermission('biz:chatRoomQuickReply:delete')")
    public Response<Void> delete(@RequestBody Long[] ids){
        bizChatRoomQuickReplyService.deleteInfo(ids);
        return success();
    }

}
