package com.fw.admin.chat.controller;

import com.alibaba.fastjson2.JSON;
import com.fw.admin.chat.entity.BizChatCustomerServiceLog;
import com.fw.admin.chat.entity.BizChatRoomConfig;
import com.fw.admin.chat.entity.BizChatRoomLog;
import com.fw.admin.chat.entity.BizChatRoomUser;
import com.fw.admin.chat.service.*;
import com.fw.admin.user.request.BizChatCustomerLogQryRequest;
import com.fw.admin.user.request.BizChatRoomLogQryRequest;
import com.fw.admin.user.request.GroupMessageRequest;
import com.fw.admin.user.request.GroupQuoteRequest;
import com.fw.framework.common.web.AbstractController;
import com.fw.framework.common.web.Response;
import com.fw.framework.mybatis.plus.page.PageInfo;
import com.fw.framework.security.core.LoginUser;
import com.fw.framework.security.core.util.SecurityUtils;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.util.CollectionUtils;
import org.springframework.web.bind.annotation.*;

import java.util.Arrays;
import java.util.List;

/**
 * <p>
 * 聊天记录 前端控制器
 * </p>
 *
 * @author allen
 * @since 2024-08-22
 */
@Tag(name = "私聊-聊天记录")
@RestController
@RequestMapping("/customerLog")
public class BizChatCustomerLogController extends AbstractController {

    @Resource
    private BizChatCustomerServiceLogService bizChatCustomerServiceLogService;


    @GetMapping("page")
    @Operation(summary = "分页")
//    @PreAuthorize("@ss.hasPermission('biz:chatRoomLog:page')")
    public Response<PageInfo<BizChatCustomerServiceLog>> page(BizChatCustomerLogQryRequest request) {
        PageInfo<BizChatCustomerServiceLog> page = bizChatCustomerServiceLogService.page(request);
        return success(page);
    }

    @DeleteMapping("deleteAll")
    @Operation(summary = "删除所有")
//    @PreAuthorize("@ss.hasPermission('biz:chatRoomLog:delete')")
    public Response<Void> deleteAll() {
        bizChatCustomerServiceLogService.deleteAll();
        return success();
    }


}
