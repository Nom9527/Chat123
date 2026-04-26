package com.fw.admin.chat.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.fw.admin.chat.entity.BizChatRoomLog;
import com.fw.admin.chat.entity.BizChatRoomQuickReply;
import com.fw.admin.chat.dao.BizChatRoomQuickReplyMapper;
import com.fw.admin.chat.request.BizChatRoomQuickReplyQryRequest;
import com.fw.admin.chat.service.BizChatRoomQuickReplyService;
import com.fw.framework.mybatis.plus.page.PageInfo;
import com.fw.framework.mybatis.plus.page.PageUtil;
import com.github.pagehelper.page.PageMethod;
import com.github.yulichang.base.MPJBaseServiceImpl;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Arrays;
import java.util.List;

/**
 * <p>
 * 快捷短语 服务实现类
 * </p>
 *
 * @author allen
 * @since 2024-08-22
 */
@Service
public class BizChatRoomQuickReplyServiceImpl extends MPJBaseServiceImpl<BizChatRoomQuickReplyMapper, BizChatRoomQuickReply> implements BizChatRoomQuickReplyService {

    @Override
    public PageInfo<BizChatRoomQuickReply> page(BizChatRoomQuickReplyQryRequest request) {
        QueryWrapper<BizChatRoomQuickReply> wrapper = new QueryWrapper<>();
        wrapper.like(request.getType() != null, "type", request.getType());
        wrapper.orderByDesc("create_time");
        PageMethod.startPage(request.getPageNum(), request.getPageSize(), PageUtil.buildSort(request, "id desc"));
        List<BizChatRoomQuickReply> list = baseMapper.selectList(wrapper);
        return new PageInfo<>(list);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void deleteInfo(Long[] ids) {
        baseMapper.deleteBatchIds(Arrays.asList(ids));
    }

}
