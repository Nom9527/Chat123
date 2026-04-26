package com.fw.admin.system.service;

import com.fw.admin.system.entity.SysRoleMenu;
import com.github.yulichang.base.MPJBaseService;

import java.util.List;

/**
 * <p>
 * 角色菜单关系 服务类
 * </p>
 *
 * @author Jiangshijian
 * @since 2024-03-14
 */
public interface SysRoleMenuService extends MPJBaseService<SysRoleMenu> {
    /**
     * 根据角色ID，获取菜单ID列表
     *
     * @param roleId
     * @author Jiangshijian
     * @date 2024/3/14
     */
    List<Long> getMenuIdList(Long roleId);

    /**
     * 保存或修改
     *
     * @param roleId     角色ID
     * @param menuIdList 菜单ID列表
     * @author Jiangshijian
     * @date 2024/3/14
     */
    void saveOrUpdate(Long roleId, List<Long> menuIdList);

    /**
     * 根据角色id，删除角色菜单关系
     *
     * @param roleIds 角色ids
     * @author Jiangshijian
     * @date 2024/3/14
     */
    void deleteByRoleIds(List<Long> roleIds);

    /**
     * 根据菜单id，删除角色菜单关系
     *
     * @param menuId 菜单id
     * @author Jiangshijian
     * @date 2024/3/14
     */
    void deleteByMenuId(Long menuId);
}
