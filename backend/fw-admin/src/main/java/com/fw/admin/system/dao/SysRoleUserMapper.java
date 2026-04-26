package com.fw.admin.system.dao;

import com.fw.admin.system.entity.SysRoleUser;
import com.fw.framework.mybatis.plus.core.BaseMapperX;

import java.util.List;

/**
 * <p>
 * 角色用户关系 Mapper 接口
 * </p>
 *
 * @author Jiangshijian
 * @since 2024-03-14
 */
public interface SysRoleUserMapper extends BaseMapperX<SysRoleUser> {
    List<String> getRoleCodes(Long userId);
}
