package com.fw.admin.chat.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.fw.admin.chat.entity.BizChatRoomConfig;
import com.fw.admin.chat.dao.BizChatRoomConfigMapper;
import com.fw.admin.chat.service.BizChatRoomConfigService;
import com.github.yulichang.base.MPJBaseServiceImpl;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * <p>
 * 聊天室参数设置 服务实现类
 * </p>
 *
 * @author allen
 * @since 2024-08-22
 */
@Service
public class BizChatRoomConfigServiceImpl extends MPJBaseServiceImpl<BizChatRoomConfigMapper, BizChatRoomConfig> implements BizChatRoomConfigService {

    @Override
    public List<BizChatRoomConfig> getAll() {
        return baseMapper.selectList();
    }

    @Override
    public BizChatRoomConfig selectByLanguage(Integer type) {
        QueryWrapper<BizChatRoomConfig> wrapper = new QueryWrapper<>();
        wrapper.eq("type", type);
        return baseMapper.selectOne(wrapper);
    }

}
