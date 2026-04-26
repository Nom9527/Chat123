package com.fw.admin.chat.controller;

import com.fw.admin.chat.entity.BizChatRoomConfig;
import com.fw.admin.chat.entity.BizChatRoomLanguage;
import com.fw.admin.chat.enums.LanguageEnum;
import com.fw.admin.chat.service.BizChatRoomConfigService;
import com.fw.admin.chat.service.BizChatRoomLanguageService;
import com.fw.framework.common.web.Response;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.util.CollectionUtils;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.fw.framework.common.web.AbstractController;

import java.util.List;

/**
 * <p>
 * 聊天室参数设置 前端控制器
 * </p>
 *
 * @author allen
 * @since 2024-08-22
 */
@Tag(name = "聊天室参数设置")
@RestController
@RequestMapping("/chatRoomConfig")
public class BizChatRoomConfigController extends AbstractController {

    @Resource
    private BizChatRoomConfigService bizChatRoomConfigService;

    @Resource
    private BizChatRoomLanguageService bizChatRoomLanguageService;

    @PostMapping
    @Operation(summary = "保存")
//    @PreAuthorize("@ss.hasPermission('biz:chatRoomConfig:save')")
    public Response<Void> save(@RequestBody BizChatRoomConfig dto) {
        BizChatRoomConfig configDTO = bizChatRoomConfigService.selectByLanguage(dto.getType());
        //设置语言
        dto.setLanguage(LanguageEnum.getLabelByValue(dto.getType()));
        if (configDTO != null) {
            dto.setId(configDTO.getId());
            bizChatRoomConfigService.updateById(dto);
        } else {
            dto.setDeleted(0);
            dto.setCreateTime(System.currentTimeMillis());
            dto.setUpdateTime(System.currentTimeMillis());
            bizChatRoomConfigService.save(dto);
        }
        //保存开通语系
        BizChatRoomLanguage language = bizChatRoomLanguageService.findByType(dto.getType());
        if (language == null) {
            BizChatRoomLanguage chatRoomLanguageDTO = new BizChatRoomLanguage();
            chatRoomLanguageDTO.setLanguage(dto.getLanguage());
            chatRoomLanguageDTO.setType(dto.getType());
            bizChatRoomLanguageService.save(chatRoomLanguageDTO);
        }
        return success();
    }
}
