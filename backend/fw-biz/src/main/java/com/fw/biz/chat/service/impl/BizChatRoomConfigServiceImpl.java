package com.fw.biz.chat.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.fw.biz.chat.entity.BizChatRoomConfig;
import com.fw.biz.chat.dao.BizChatRoomConfigMapper;
import com.fw.biz.chat.response.ChatRoomResponse;
import com.fw.biz.chat.service.BizChatRoomConfigService;
import com.github.yulichang.base.MPJBaseServiceImpl;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 聊天室参数设置 服务实现类
 * </p>
 *
 * @author allen
 * @since 2024-08-21
 */
@Service
public class BizChatRoomConfigServiceImpl extends MPJBaseServiceImpl<BizChatRoomConfigMapper, BizChatRoomConfig> implements BizChatRoomConfigService {

    @Override
    public ChatRoomResponse getConfig(Integer type) {
        return baseMapper.getConfig(type);
    }

    @Override
    public BizChatRoomConfig findByType(Integer type) {
        LambdaQueryWrapper<BizChatRoomConfig> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(BizChatRoomConfig::getType, type);
        wrapper.eq(BizChatRoomConfig::getDeleted, 0);
        return baseMapper.selectOne(wrapper);
    }

    @Override
    public List<BizChatRoomConfig> getAll() {
        return baseMapper.selectList(new LambdaQueryWrapper<>());
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void prohibitSpeak(Long groupId, Integer status) {
        BizChatRoomConfig roomConfig = findByType(groupId.intValue());
        if (roomConfig != null) {
            roomConfig.setProhibitSpeak(status != 0);
            baseMapper.updateById(roomConfig);
        }
    }

}
