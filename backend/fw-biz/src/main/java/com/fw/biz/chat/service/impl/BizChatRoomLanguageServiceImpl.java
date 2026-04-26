package com.fw.biz.chat.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.fw.biz.chat.entity.BizChatRoomConfig;
import com.fw.biz.chat.entity.BizChatRoomLanguage;
import com.fw.biz.chat.dao.BizChatRoomLanguageMapper;
import com.fw.biz.chat.response.ChatRoomResponse;
import com.fw.biz.chat.service.BizChatRoomConfigService;
import com.fw.biz.chat.service.BizChatRoomLanguageService;
import com.github.yulichang.base.MPJBaseServiceImpl;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import java.util.ArrayList;
import java.util.List;

/**
 * <p>
 * 开通语系 服务实现类
 * </p>
 *
 * @author allen
 * @since 2024-08-21
 */
@Service
public class BizChatRoomLanguageServiceImpl extends MPJBaseServiceImpl<BizChatRoomLanguageMapper, BizChatRoomLanguage> implements BizChatRoomLanguageService {

    @Resource
    private BizChatRoomConfigService bizChatRoomConfigService;

    @Override
    public List<ChatRoomResponse> listConfig() {
        List<BizChatRoomLanguage> roomLanguageEntities = getAll();
        if (CollectionUtils.isEmpty(roomLanguageEntities)) {
            return new ArrayList<>();
        }
        List<ChatRoomResponse> roomVos = new ArrayList<>();
        for (BizChatRoomLanguage languageEntity : roomLanguageEntities) {
            ChatRoomResponse config = bizChatRoomConfigService.getConfig(languageEntity.getType());
            if (config != null){
                roomVos.add(config);
            }
        }
        return roomVos;
    }

    @Override
    public List<BizChatRoomLanguage> getAll() {
        return baseMapper.selectList(new QueryWrapper<>());
    }
}
