package com.fw.admin.system.service;

import com.fw.admin.system.entity.SysRoleDataScope;
import com.github.yulichang.base.MPJBaseService;

import java.util.List;

/**
 * <p>
 * 角色数据权限 服务类
 * </p>
 *
 * @author Jiangshijian
 * @since 2024-03-14
 */
public interface SysRoleDataScopeService extends MPJBaseService<SysRoleDataScope> {

    /**
     * 根据角色ID，获取部门ID列表
     *
     * @param roleId 角色ID
     * @author Jiangshijian
     * @date 2024/3/14
     */
    List<Long> getDeptIdList(Long roleId);

    /**
     * 保存或修改
     *
     * @param roleId     角色ID
     * @param deptIdList 部门ID列表
     * @author Jiangshijian
     * @date 2024/3/14
     */
    void saveOrUpdate(Long roleId, List<Long> deptIdList);

    /**
     * 根据角色id，删除角色数据权限关系
     *
     * @param roleId 角色ids
     * @author Jiangshijian
     * @date 2024/3/14
     */
    void deleteByRoleIds(List<Long> roleId);
}
