package com.fw.admin.chat.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.fw.admin.chat.entity.BizChatRoomKeyword;
import com.fw.admin.chat.dao.BizChatRoomKeywordMapper;
import com.fw.admin.chat.entity.BizChatRoomLog;
import com.fw.admin.chat.service.BizChatRoomKeywordService;
import com.fw.framework.common.page.PageCondition;
import com.fw.framework.mybatis.plus.page.PageInfo;
import com.fw.framework.mybatis.plus.page.PageUtil;
import com.github.pagehelper.page.PageMethod;
import com.github.yulichang.base.MPJBaseServiceImpl;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * <p>
 * 聊天室关键字 服务实现类
 * </p>
 *
 * @author allen
 * @since 2024-08-22
 */
@Service
public class BizChatRoomKeywordServiceImpl extends MPJBaseServiceImpl<BizChatRoomKeywordMapper, BizChatRoomKeyword> implements BizChatRoomKeywordService {

    @Override
    public PageInfo<BizChatRoomKeyword> page(PageCondition request) {
        QueryWrapper<BizChatRoomKeyword> wrapper = new QueryWrapper<>();
        PageMethod.startPage(request.getPageNum(), request.getPageSize(), PageUtil.buildSort(request, "id desc"));
        List<BizChatRoomKeyword> list = baseMapper.selectList(wrapper);
        return new PageInfo<>(list);
    }

    @Override
    public BizChatRoomKeyword getByType(Integer type) {
        QueryWrapper<BizChatRoomKeyword> wrapper = new QueryWrapper<>();
        wrapper.eq("type",type);
        return baseMapper.selectOne(wrapper);
    }

}
