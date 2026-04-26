package com.fw.admin.chat.controller;

import com.fw.admin.chat.entity.BizChatRoomKeyword;
import com.fw.admin.chat.service.BizChatRoomKeywordService;
import com.fw.framework.common.page.PageCondition;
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
 * 聊天室关键字 前端控制器
 * </p>
 *
 * @author allen
 * @since 2024-08-22
 */
@Tag(name = "聊天室关键字")
@RestController
@RequestMapping("/chatRoomKeyword")
public class BizChatRoomKeywordController extends AbstractController {


    @Resource
    private BizChatRoomKeywordService bizChatRoomKeywordService;

    @GetMapping("page")
    @Operation(summary = "分页")
//    @PreAuthorize("@ss.hasPermission('biz:chatRoomKeyword:page')")
    public Response<PageInfo<BizChatRoomKeyword>> page(PageCondition request){
        PageInfo<BizChatRoomKeyword> page = bizChatRoomKeywordService.page(request);
        return success(page);
    }

    @PostMapping
    @Operation(summary = "保存")
//    @PreAuthorize("@ss.hasPermission('biz:chatRoomKeyword:save')")
    public Response<Void> save(@RequestBody BizChatRoomKeyword dto){
        BizChatRoomKeyword entity = bizChatRoomKeywordService.getByType(dto.getType());
        if (entity == null){
            bizChatRoomKeywordService.save(dto);
        }else{
            entity.setContent(dto.getContent());
            bizChatRoomKeywordService.updateById(entity);
        }
        return success();
    }

}
