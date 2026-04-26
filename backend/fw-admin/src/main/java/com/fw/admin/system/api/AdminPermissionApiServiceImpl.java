package com.fw.admin.system.api;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.ArrayUtil;
import com.fw.admin.api.response.DepartmentPermissionResponse;
import com.fw.admin.api.service.AdminPermissionApiService;
import com.fw.framework.security.core.LoginUser;
import com.fw.framework.security.core.util.SecurityUtils;
import com.google.common.collect.Lists;
import org.springframework.stereotype.Service;

/**
 * @Author jiangshijian
 * @Date 2023/12/30
 */
@Service
public class AdminPermissionApiServiceImpl implements AdminPermissionApiService {

    @Override
    public boolean hasAnyPermissions(Long userId, String... permissions) {
        if (ArrayUtil.isEmpty(permissions)) {
            return true;
        }
        LoginUser user = SecurityUtils.getLoginUser();
        if (null != user && CollUtil.isNotEmpty(user.getPermissions())) {
            return CollUtil.containsAny(user.getPermissions(), Lists.newArrayList(permissions));
        }
        return false;
    }

    @Override
    public boolean hasAnyRoles(Long userId, String... roles) {
        // 如果为空，说明已经有权限
        if (ArrayUtil.isEmpty(roles)) {
            return true;
        }

        LoginUser user = SecurityUtils.getLoginUser();
        if (null != user && CollUtil.isNotEmpty(user.getRoles())) {
            return CollUtil.containsAny(user.getRoles(), Lists.newArrayList(roles));
        }

        return false;
    }

    @Override
    public DepartmentPermissionResponse getDeptDataPermission(Long userId) {
        //todo 需要用的时候再实现
        return null;
    }
}
