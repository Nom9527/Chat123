package com.fw.admin.system.dao;

import com.fw.admin.system.entity.SysMenu;
import com.fw.framework.mybatis.plus.core.BaseMapperX;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * <p>
 * 菜单管理 Mapper 接口
 * </p>
 *
 * @author Jiangshijian
 * @since 2024-03-14
 */
public interface SysMenuMapper extends BaseMapperX<SysMenu> {
    /**
     * 查询用户菜单列表
     *
     * @param userId 用户ＩＤ
     * @param menuType 菜单类型
     */
    List<SysMenu> getUserMenuList(@Param("userId") Long userId, @Param("menuType") Integer menuType);
}
