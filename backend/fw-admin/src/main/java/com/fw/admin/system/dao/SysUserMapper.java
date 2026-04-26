package com.fw.admin.system.dao;

import com.fw.admin.system.entity.SysUser;
import com.fw.framework.mybatis.plus.core.BaseMapperX;

import java.util.List;

/**
 * <p>
 * 系统用户 Mapper 接口
 * </p>
 *
 * @author Jiangshijian
 * @since 2024-03-14
 */
public interface SysUserMapper extends BaseMapperX<SysUser> {
    /**
     * 查询用户权限列表
     * @param userId  用户ID
     */
    List<String> getUserPermissions(Long userId);
}
