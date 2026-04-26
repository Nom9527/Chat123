package com.fw.biz.system.service;

import com.fw.biz.system.entity.BizAreaInfo;
import com.fw.biz.system.response.BizAreaInfoResponse;
import com.fw.biz.system.response.BizAreaInfoTreeResponse;
import com.github.yulichang.base.MPJBaseService;

import java.util.List;

/**
 * <p>
 * 地域信息 服务类
 * </p>
 *
 * @author Jiangshijian
 * @since 2024-03-06
 */
public interface BizAreaInfoService extends MPJBaseService<BizAreaInfo> {

    /**
     * 分级查询
     *
     * @param parentId
     * @author Jiangshijian
     * @date 2024/2/2
     */
    List<BizAreaInfoResponse> list(Long parentId);

    /**
     * 查询树形结构
     *
     * @param parentId
     * @param lastType
     * @author Jiangshijian
     * @date 2024/2/2
     */
    List<BizAreaInfoTreeResponse> tree(Long parentId, Integer lastType);
}
