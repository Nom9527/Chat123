package com.fw.biz.system.service.impl;

import cn.hutool.core.bean.BeanUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.fw.biz.system.dao.BizAreaInfoMapper;
import com.fw.biz.system.entity.BizAreaInfo;
import com.fw.biz.system.response.BizAreaInfoResponse;
import com.fw.biz.system.response.BizAreaInfoTreeResponse;
import com.fw.biz.system.service.BizAreaInfoService;
import com.fw.framework.common.enums.Status;
import com.fw.framework.common.util.CollectionUtils;
import com.github.yulichang.base.MPJBaseServiceImpl;
import org.springframework.stereotype.Service;

import jakarta.annotation.Resource;
import java.util.List;

/**
 * <p>
 * 地域信息 服务实现类
 * </p>
 *
 * @author Jiangshijian
 * @since 2024-03-06
 */
@Service
public class BizAreaInfoServiceImpl extends MPJBaseServiceImpl<BizAreaInfoMapper, BizAreaInfo> implements BizAreaInfoService {

    @Override
    public List<BizAreaInfoResponse> list(Long parentId) {
        if (null == parentId) {
            //默认查询中国
            parentId = 1L;
        }
        List<BizAreaInfo> list = baseMapper.selectList(new LambdaQueryWrapper<BizAreaInfo>()
                .eq(BizAreaInfo::getEnabled,  Status.normal)
                .eq(BizAreaInfo::getStatus,  Status.normal)
                .eq(BizAreaInfo::getParentId, parentId)
        );
        return CollectionUtils.convertList(list, item -> BeanUtil.copyProperties(item, BizAreaInfoResponse.class));
    }

    @Override
    public List<BizAreaInfoTreeResponse> tree(Long parentId, Integer lastType) {
        if (null == parentId) {
            //默认查询中国
            parentId = 1L;
        }
        List<BizAreaInfo> list = baseMapper.selectList(new LambdaQueryWrapper<BizAreaInfo>()
                .eq(BizAreaInfo::getEnabled, 1)
                .eq(BizAreaInfo::getStatus, 1)
                .le(BizAreaInfo::getType, lastType)
        );
        return BizAreaInfoTreeResponse.convertToTree(list, parentId);
    }
}
