package com.fw.biz.dictionary.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.fw.biz.dictionary.dao.BizSysDictionaryMapper;
import com.fw.biz.dictionary.entity.BizSysDictionary;
import com.fw.biz.dictionary.response.BizSysDictionaryResponse;
import com.fw.biz.dictionary.service.BizSysDictionaryService;
import com.fw.framework.common.enums.Status;
import com.fw.framework.common.util.BeanUtil;
import com.github.yulichang.base.MPJBaseServiceImpl;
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
public class BizSysDictionaryServiceImpl extends MPJBaseServiceImpl<BizSysDictionaryMapper, BizSysDictionary> implements BizSysDictionaryService {

    @Override
    public List<BizSysDictionaryResponse> getDicByCode(String code) {
        return baseMapper.selectList(new LambdaQueryWrapper<BizSysDictionary>()
                        .eq(BizSysDictionary::getDicCode, code)
                        .eq(BizSysDictionary::getEnabled, 1)
                        .eq(BizSysDictionary::getStatus, Status.normal)
                ).stream()
                .map(this::build)
                .toList();
    }

    @Override
    public List<BizSysDictionaryResponse> getDicByParentCode(String parentCode) {
        return baseMapper.selectList(new LambdaQueryWrapper<BizSysDictionary>()
                        .eq(BizSysDictionary::getParentCode, parentCode)
                        .eq(BizSysDictionary::getEnabled, 1)
                        .eq(BizSysDictionary::getStatus, Status.normal)
                ).stream()
                .map(this::build)
                .toList();
    }

    @Override
    public BizSysDictionaryResponse getValue(String code, String dicKey) {
        return this.build(baseMapper.selectOne(new LambdaQueryWrapper<BizSysDictionary>()
                .eq(BizSysDictionary::getDicCode, code)
                .eq(BizSysDictionary::getDicKey, dicKey)
                .eq(BizSysDictionary::getEnabled, 1)
                .eq(BizSysDictionary::getStatus, Status.normal)));
    }

    private BizSysDictionaryResponse build(BizSysDictionary dictionary) {
        if (null == dictionary) {
            return null;
        }
        return BeanUtil.copyProperties(dictionary, BizSysDictionaryResponse.class);
    }
}
