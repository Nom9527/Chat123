package com.fw.biz.system.service;

import com.fw.biz.system.entity.BizPhoneBlacklist;
import com.github.yulichang.base.MPJBaseService;

/**
 * <p>
 * 电话号码黑名单 服务类
 * </p>
 *
 * @author Jiangshijian
 * @since 2024-04-08
 */
public interface BizPhoneBlacklistService extends MPJBaseService<BizPhoneBlacklist> {
    /**
     * 检查手机号码是否在黑名单
     *
     * @param phone 手机号码，仅支持国内11位手机号
     * @return true校验通过 false校验未通过
     * @author Jiangshijian
     * @date 2024/4/8
     */
    boolean check(String phone);
}
