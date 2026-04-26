package com.fw.admin.system.service;

import com.fw.admin.system.entity.SysMenu;
import com.fw.admin.system.request.SysMenuRequest;
import com.fw.admin.system.response.SysMenuResponse;
import com.github.yulichang.base.MPJBaseService;

import java.util.List;

/**
 * <p>
 * 菜单管理 服务类
 * </p>
 *
 * @author Jiangshijian
 * @since 2024-03-14
 */
public interface SysMenuService extends MPJBaseService<SysMenu> {

    /**
     * 查询详情
     *
     * @param id
     * @author Jiangshijian
     * @date 2024/3/14
     */
    SysMenuResponse get(Long id);

    /**
     * 添加菜单
     *
     * @param dto
     * @author Jiangshijian
     * @date 2024/3/14
     */
    void save(SysMenuRequest dto);

    /**
     * 更新菜单
     *
     * @param dto
     * @author Jiangshijian
     * @date 2024/3/14
     */
    void update(SysMenuRequest dto);

    /**
     * 删除菜单
     *
     * @param id
     * @author Jiangshijian
     * @date 2024/3/14
     */
    void delete(Long id);

    /**
     * 菜单列表
     *
     * @param menuType 菜单类型
     * @author Jiangshijian
     * @date 2024/3/14
     */
    List<SysMenuResponse> getAllMenuList(Integer menuType);

    /**
     * 用户菜单列表
     *
     * @param userId   用户
     * @param menuType 菜单类型
     * @author Jiangshijian
     * @date 2024/3/14
     */
    List<SysMenuResponse> getUserMenuList(Long userId, Integer menuType);

    /**
     * 根据父菜单，查询子菜单
     *
     * @param pid 父菜单ID
     * @author Jiangshijian
     * @date 2024/3/14
     */
    List<SysMenuResponse> getListPid(Long pid);
}
