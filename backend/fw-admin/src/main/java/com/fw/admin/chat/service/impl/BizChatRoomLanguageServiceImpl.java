package com.fw.admin.chat.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.fw.admin.chat.entity.BizChatRoomLanguage;
import com.fw.admin.chat.dao.BizChatRoomLanguageMapper;
import com.fw.admin.chat.service.BizChatRoomLanguageService;
import com.github.yulichang.base.MPJBaseServiceImpl;
import org.springframework.stereotype.Service;

/**
 * <p>
 * 开通语系 服务实现类
 * </p>
 *
 * @author allen
 * @since 2024-08-22
 */
@Service
public class BizChatRoomLanguageServiceImpl extends MPJBaseServiceImpl<BizChatRoomLanguageMapper, BizChatRoomLanguage> implements BizChatRoomLanguageService {

    @Override
    public BizChatRoomLanguage findByType(Integer type) {
        LambdaQueryWrapper<BizChatRoomLanguage> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(BizChatRoomLanguage::getType, type);
        return baseMapper.selectOne(wrapper);
    }

}
