package com.fw.biz.system.api;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.fw.biz.api.enums.BizAttrOriginalType;
import com.fw.biz.api.request.BizAttrRequest;
import com.fw.biz.api.response.BizAttrResponse;
import com.fw.biz.api.service.BizAttrApiService;
import com.fw.biz.attr.dao.BizAttrMapper;
import com.fw.biz.attr.entity.BizAttr;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import jakarta.annotation.Resource;
import java.util.List;

/**
 * @Author jiangshijian
 * @Date 2024/4/16
 */
@Service
public class BizAttrApiServiceImpl implements BizAttrApiService {
    @Resource
    BizAttrMapper bizAttrMapper;

    @Override
    public List<BizAttrResponse> get(Long originalId, BizAttrOriginalType originalType) {
        var list = bizAttrMapper.selectList(new LambdaQueryWrapper<BizAttr>()
                .eq(BizAttr::getOriginalType, originalType.getOriginalType())
                .eq(BizAttr::getOriginalId, originalId)
                .eq(BizAttr::getStatus, 1)
                .orderByAsc(BizAttr::getId)
        );
        if (CollUtil.isNotEmpty(list)) {
            return list.stream().map(item -> BeanUtil.copyProperties(item, BizAttrResponse.class)).toList();
        }
        return null;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public List<BizAttrResponse> upsert(Long originalId, BizAttrOriginalType originalType, List<BizAttrRequest> request) {
        this.del(originalId, originalType.getOriginalType());
        var list = request.stream().map(item -> {
            BizAttr attr = BeanUtil.copyProperties(item, BizAttr.class);
            attr.setOriginalId(originalId);
            attr.setOriginalType(originalType.getOriginalType());
            return attr;
        }).toList();
        bizAttrMapper.insertBatch(list);
        return list.stream().map(item -> BeanUtil.copyProperties(item, BizAttrResponse.class)).toList();
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public BizAttrResponse upsert(Long originalId, BizAttrOriginalType originalType, BizAttrRequest request) {
        this.del(originalId, originalType.getOriginalType());
        var attr = BeanUtil.copyProperties(request, BizAttr.class);
        attr.setOriginalId(originalId);
        attr.setOriginalType(originalType.getOriginalType());
        bizAttrMapper.insert(attr);
        return BeanUtil.copyProperties(attr, BizAttrResponse.class);
    }

    public void del(Long originalId, Integer originalType) {
        bizAttrMapper.update(new LambdaUpdateWrapper<BizAttr>()
                .set(BizAttr::getStatus, 0)
                .eq(BizAttr::getOriginalType, originalType)
                .eq(BizAttr::getOriginalId, originalId)
                .eq(BizAttr::getStatus, 1));
    }
}
