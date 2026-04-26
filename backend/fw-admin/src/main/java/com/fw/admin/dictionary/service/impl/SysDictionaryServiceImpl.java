package com.fw.admin.dictionary.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.fw.admin.dictionary.dao.SysDictionaryMapper;
import com.fw.admin.dictionary.entity.SysDictionary;
import com.fw.admin.dictionary.request.SysDictionaryPageRequest;
import com.fw.admin.dictionary.request.SysDictionaryRequest;
import com.fw.admin.dictionary.response.SysDictionaryResponse;
import com.fw.admin.dictionary.service.SysDictionaryService;
import com.fw.framework.common.enums.Status;
import com.fw.framework.common.util.BeanUtil;
import com.fw.framework.mybatis.plus.page.PageInfo;
import com.fw.framework.mybatis.plus.page.PageUtil;
import com.github.pagehelper.PageHelper;
import com.github.yulichang.base.MPJBaseServiceImpl;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * <p>
 * 字典表 服务实现类
 * </p>
 *
 * @author Jiangshijian
 * @since 2024-04-11
 */
@Service
public class SysDictionaryServiceImpl extends MPJBaseServiceImpl<SysDictionaryMapper, SysDictionary> implements SysDictionaryService {
    @Override
    public void save(SysDictionaryRequest request) {
        SysDictionary questionInfo = BeanUtil.copyProperties(request, SysDictionary.class);
        baseMapper.insertOrUpdate(questionInfo);
    }

    @Override
    public void enable(long id) {
        SysDictionary info = baseMapper.selectById(id);
        if (null != info) {
            SysDictionary update = new SysDictionary();
            update.setId(id);
            update.setEnabled(Math.abs(info.getEnabled() - 1));
            baseMapper.updateById(update);
        }
    }

    @Override
    public void del(long id) {
        SysDictionary info = baseMapper.selectById(id);
        if (null != info) {
            SysDictionary update = new SysDictionary();
            update.setId(id);
            update.setStatus(Status.deleted);
            baseMapper.updateById(update);
        }
    }

    @Override
    public PageInfo<SysDictionaryResponse> page(SysDictionaryPageRequest request) {
        PageHelper.startPage(request.getPageNum(), request.getPageSize());
        LambdaQueryWrapper<SysDictionary> wrapper = new LambdaQueryWrapper<SysDictionary>()
                .eq(null != request.getEnabled(), SysDictionary::getEnabled, request.getEnabled())
                .eq(SysDictionary::getStatus, Status.normal)
                .eq(StringUtils.isNotBlank(request.getParentCode()), SysDictionary::getParentCode, request.getParentCode())
                .eq(StringUtils.isNotBlank(request.getDicCode()), SysDictionary::getDicCode, request.getDicCode())
                .eq(StringUtils.isNotBlank(request.getDicKey()), SysDictionary::getDicKey, request.getDicKey())
                ;
        PageUtil.buildSort(wrapper, request, " sort asc,id desc");
        List<SysDictionary> list = baseMapper.selectList(wrapper);
        return new PageInfo<>(list, item -> BeanUtil.copyProperties(item, SysDictionaryResponse.class));
    }
}
