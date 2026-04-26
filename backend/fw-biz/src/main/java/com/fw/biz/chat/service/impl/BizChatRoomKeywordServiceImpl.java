package com.fw.biz.chat.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.fw.biz.chat.entity.BizChatRoomKeyword;
import com.fw.biz.chat.dao.BizChatRoomKeywordMapper;
import com.fw.biz.chat.service.BizChatRoomKeywordService;
import com.github.yulichang.base.MPJBaseServiceImpl;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * <p>
 * 聊天室关键字 服务实现类
 * </p>
 *
 * @author allen
 * @since 2024-08-21
 */
@Service
public class BizChatRoomKeywordServiceImpl extends MPJBaseServiceImpl<BizChatRoomKeywordMapper, BizChatRoomKeyword> implements BizChatRoomKeywordService {

    @Override
    public List<BizChatRoomKeyword> getAll(Integer type) {
        LambdaQueryWrapper<BizChatRoomKeyword> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(BizChatRoomKeyword::getType, type);
        return baseMapper.selectList(wrapper);
    }
}
