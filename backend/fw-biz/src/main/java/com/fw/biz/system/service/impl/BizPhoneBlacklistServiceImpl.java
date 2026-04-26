package com.fw.biz.system.service.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.PhoneUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.fw.biz.system.dao.BizPhoneBlacklistMapper;
import com.fw.biz.system.entity.BizPhoneBlacklist;
import com.fw.biz.system.service.BizPhoneBlacklistService;
import com.fw.framework.common.enums.Status;
import com.github.yulichang.base.MPJBaseServiceImpl;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.regex.Pattern;

/**
 * <p>
 * 电话号码黑名单 服务实现类
 * </p>
 *
 * @author Jiangshijian
 * @since 2024-04-08
 */
@Service
public class BizPhoneBlacklistServiceImpl extends MPJBaseServiceImpl<BizPhoneBlacklistMapper, BizPhoneBlacklist> implements BizPhoneBlacklistService {

    @Override
    public boolean check(String phone) {
        if (!PhoneUtil.isMobile(phone)) {
            //检查是否为中国大陆手机号
            return false;
        }
        if (baseMapper.exists(new LambdaQueryWrapper<BizPhoneBlacklist>().eq(BizPhoneBlacklist::getType, 1).eq(BizPhoneBlacklist::getPhone, phone).eq(BizPhoneBlacklist::getStatus, 1))) {
            return false;
        }
//        List<BizPhoneBlacklist> regexList = this.get(2);
//        if (CollUtil.isNotEmpty(regexList)) {
//            for (BizPhoneBlacklist blacklist : regexList) {
//                if (StringUtils.isNotBlank(blacklist.getPhone())) {
//                    if (Pattern.compile(blacklist.getPhone()).matcher(phone).matches()) {
//                        return false;
//                    }
//                }
//            }
//        }
        return true;
    }

    public List<BizPhoneBlacklist> get(int type) {
        return baseMapper.selectList(BizPhoneBlacklist::getType, type, BizPhoneBlacklist::getStatus, Status.normal);
    }
}
