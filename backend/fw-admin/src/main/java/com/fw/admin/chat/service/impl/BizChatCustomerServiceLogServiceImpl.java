package com.fw.admin.chat.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.fw.admin.chat.dao.BizChatCustomerServiceLogMapper;
import com.fw.admin.chat.entity.BizChatCustomerServiceLog;
import com.fw.admin.chat.entity.BizChatRoomLog;
import com.fw.admin.chat.service.BizChatCustomerServiceLogService;
import com.fw.admin.user.request.BizChatCustomerLogQryRequest;
import com.fw.framework.mybatis.plus.page.PageInfo;
import com.fw.framework.mybatis.plus.page.PageUtil;
import com.github.pagehelper.page.PageMethod;
import com.github.yulichang.base.MPJBaseServiceImpl;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;


/**
 * <p>
 * 聊天，客服聊天记录 服务实现类
 * </p>
 *
 * @author allen
 * @since 2024-09-19
 */
@Service
public class BizChatCustomerServiceLogServiceImpl extends MPJBaseServiceImpl<BizChatCustomerServiceLogMapper, BizChatCustomerServiceLog> implements BizChatCustomerServiceLogService {


    @Override
    public PageInfo<BizChatCustomerServiceLog> page(BizChatCustomerLogQryRequest request) {
        QueryWrapper<BizChatCustomerServiceLog> wrapper = new QueryWrapper<>();
        wrapper.like(StringUtils.isNotBlank(request.getFromNickname()), "from_nickname", request.getFromNickname());
        wrapper.orderByDesc("create_time");
        PageMethod.startPage(request.getPageNum(), request.getPageSize(), PageUtil.buildSort(request, "id desc"));
        List<BizChatCustomerServiceLog> list = baseMapper.selectList(wrapper);
        return new PageInfo<>(list);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void deleteAll() {
        baseMapper.delete(new QueryWrapper<>());
    }

}
