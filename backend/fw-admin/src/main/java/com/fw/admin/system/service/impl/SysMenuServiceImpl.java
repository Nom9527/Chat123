package com.fw.admin.system.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.fw.admin.system.dao.SysMenuMapper;
import com.fw.admin.system.entity.SysMenu;
import com.fw.admin.system.entity.SysRoleMenu;
import com.fw.admin.system.entity.SysUser;
import com.fw.admin.system.request.SysMenuRequest;
import com.fw.admin.system.response.SysMenuResponse;
import com.fw.admin.system.service.SysMenuService;
import com.fw.admin.system.service.SysRoleMenuService;
import com.fw.admin.system.service.SysUserService;
import com.fw.framework.common.exception.ErrorCode;
import com.fw.framework.common.exception.ExceptionTool;
import com.fw.framework.common.tree.TreeUtils;
import com.fw.framework.common.util.BeanUtil;
import com.github.yulichang.base.MPJBaseServiceImpl;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;


import java.util.Comparator;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

/**
 * <p>
 * 菜单管理 服务实现类
 * </p>
 *
 * @author Jiangshijian
 * @since 2024-03-14
 */
@Service
public class SysMenuServiceImpl extends MPJBaseServiceImpl<SysMenuMapper, SysMenu> implements SysMenuService {

    /**
     * 菜单根节点标识
     */
    Long MENU_ROOT = 0L;

    @Resource
    SysRoleMenuService sysRoleMenuService;

    @Resource
    SysUserService sysUserService;

    @Override
    public SysMenuResponse get(Long id) {
        SysMenu entity = baseMapper.selectById(id);
        return BeanUtil.copyProperties(entity, SysMenuResponse.class);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void save(SysMenuRequest dto) {
        //保存菜单
        baseMapper.insert(BeanUtil.copyProperties(dto, SysMenu.class));
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void update(SysMenuRequest dto) {
        SysMenu entity = BeanUtil.copyProperties(dto, SysMenu.class);

        //上级菜单不能为自身
        ExceptionTool.assertTrue(!entity.getId().equals(entity.getPid()), ErrorCode.UNSUPPORTED_OPERATION, "上级菜单不能为自身");

        //更新菜单
        updateById(entity);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void delete(Long id) {
        ExceptionTool.assertTrue(this.getListPid(id).isEmpty(), ErrorCode.BUSINESS_ERROR, "存在子菜单");
        //删除菜单
        baseMapper.deleteById(id);

        //删除角色菜单关系
        sysRoleMenuService.remove(new LambdaUpdateWrapper<SysRoleMenu>().eq(SysRoleMenu::getMenuId, id));
    }

    @Override
    public List<SysMenuResponse> getAllMenuList(Integer menuType) {
        List<SysMenu> menuList = baseMapper.selectList(new LambdaQueryWrapper<SysMenu>().eq(null != menuType, SysMenu::getMenuType, menuType));

        List<SysMenuResponse> dtoList = BeanUtil.copyToList(menuList, SysMenuResponse.class);

        return TreeUtils.build(dtoList.stream().sorted(Comparator.comparingInt(SysMenuResponse::getSort).thenComparing(Comparator.comparingLong(SysMenuResponse::getId).reversed())).collect(Collectors.toList()), MENU_ROOT);
    }

    @Override
    public List<SysMenuResponse> getUserMenuList(Long userId, Integer menuType) {
        List<SysMenu> menuList;
        SysUser user = sysUserService.getById(userId);
        ExceptionTool.assertNotNull(user, ErrorCode.BUSINESS_ERROR, "获取用户信息出错");
        //系统管理员，拥有最高权限
        if (Objects.equals(user.getSuperAdmin(), 1)) {
            menuList = baseMapper.selectList(new LambdaQueryWrapper<SysMenu>()
                    .eq(null != menuType, SysMenu::getMenuType, menuType));
        } else {
            menuList = baseMapper.getUserMenuList(user.getId(), menuType);
        }

        List<SysMenuResponse> dtoList = BeanUtil.copyToList(menuList, SysMenuResponse.class);
        return TreeUtils.build(dtoList.stream().sorted(Comparator.comparingInt(SysMenuResponse::getSort).thenComparing(Comparator.comparingLong(SysMenuResponse::getId).reversed())).collect(Collectors.toList()));
    }

    @Override
    public List<SysMenuResponse> getListPid(Long pid) {
        List<SysMenu> menuList = baseMapper.selectList(SysMenu::getPid, pid);
        return BeanUtil.copyToList(menuList.stream().sorted(Comparator.comparingInt(SysMenu::getSort).thenComparing(Comparator.comparingLong(SysMenu::getId).reversed())).collect(Collectors.toList()), SysMenuResponse.class);
    }
}
