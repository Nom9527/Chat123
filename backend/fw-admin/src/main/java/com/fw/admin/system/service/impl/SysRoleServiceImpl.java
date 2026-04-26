package com.fw.admin.system.service.impl;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.fw.admin.system.dao.SysRoleMapper;
import com.fw.admin.system.entity.SysRole;
import com.fw.admin.system.entity.SysRoleUser;
import com.fw.admin.system.request.SysRoleQryRequest;
import com.fw.admin.system.request.SysRoleRequest;
import com.fw.admin.system.response.SysRoleResponse;
import com.fw.admin.system.service.*;
import com.fw.framework.common.util.BeanUtil;
import com.fw.framework.mybatis.plus.page.PageInfo;
import com.fw.framework.mybatis.plus.page.PageUtil;
import com.fw.framework.security.core.util.SecurityUtils;
import com.github.pagehelper.page.PageMethod;
import com.github.yulichang.base.MPJBaseServiceImpl;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import jakarta.annotation.Resource;
import java.util.List;

/**
 * <p>
 * 角色管理 服务实现类
 * </p>
 *
 * @author Jiangshijian
 * @since 2024-03-14
 */
@Service
public class SysRoleServiceImpl extends MPJBaseServiceImpl<SysRoleMapper, SysRole> implements SysRoleService {
    @Resource
    SysRoleMenuService sysRoleMenuService;

    @Resource
    SysRoleDataScopeService sysRoleDataScopeService;

    @Resource
    SysRoleUserService sysRoleUserService;

    @Resource
    SysDeptService sysDeptService;

    @Override
    public PageInfo<SysRoleResponse> page(SysRoleQryRequest request) {
        PageMethod.startPage(request.getPageNum(), request.getPageSize(), PageUtil.buildSort(request, "id desc"));
        LambdaQueryWrapper<SysRole> wrapper = new LambdaQueryWrapper<>();
        wrapper.like(StringUtils.isNotBlank(request.getName()), SysRole::getName, request.getName());

        List<Long> subIds = sysDeptService.getSubDeptIdListByUserId(SecurityUtils.getLoginUserId());
        wrapper.in(CollUtil.isNotEmpty(subIds), SysRole::getDeptId, subIds);

        return new PageInfo<>(baseMapper.selectList(wrapper), item -> BeanUtil.copyProperties(item, SysRoleResponse.class));
    }

    @Override
    public List<SysRoleResponse> all() {
        List<Long> subIds = sysDeptService.getSubDeptIdListByUserId(SecurityUtils.getLoginUserId());
        List<SysRole> entityList = baseMapper.selectList(new LambdaQueryWrapper<SysRole>().in(CollUtil.isNotEmpty(subIds), SysRole::getDeptId, subIds));
        return BeanUtil.copyToList(entityList, SysRoleResponse.class);
    }


    @Override
    public SysRoleResponse get(Long id) {
        SysRole entity = baseMapper.selectById(id);
        return this.build(entity);
    }

    /**
     * @param entity
     * @author Jiangshijian
     * @date 2024/3/15
     */
    private SysRoleResponse build(SysRole entity) {
        SysRoleResponse response = BeanUtil.copyProperties(entity, SysRoleResponse.class);

        //查询角色对应的菜单
        response.setMenuIdList(sysRoleMenuService.getMenuIdList(entity.getId()));

        //查询角色对应的数据权限
        response.setDeptIdList(sysRoleDataScopeService.getDeptIdList(entity.getId()));
        return response;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void save(SysRoleRequest dto) {
        SysRole entity = BeanUtil.copyProperties(dto, SysRole.class);

        //保存角色
        baseMapper.insert(entity);

        //保存角色菜单关系
        sysRoleMenuService.saveOrUpdate(entity.getId(), dto.getMenuIdList());

        //保存角色数据权限关系
        sysRoleDataScopeService.saveOrUpdate(entity.getId(), dto.getDeptIdList());
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void update(SysRoleRequest dto) {
        SysRole entity = BeanUtil.copyProperties(dto, SysRole.class);

        //更新角色
        updateById(entity);

        //更新角色菜单关系
        sysRoleMenuService.saveOrUpdate(entity.getId(), dto.getMenuIdList());

        //更新角色数据权限关系
        sysRoleDataScopeService.saveOrUpdate(entity.getId(), dto.getDeptIdList());
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void delete(List<Long> ids) {
        //删除角色
        baseMapper.deleteBatchIds(ids);

        //删除角色用户关系
        sysRoleUserService.remove(new LambdaUpdateWrapper<SysRoleUser>().in(SysRoleUser::getRoleId, ids));

        //删除角色菜单关系
        sysRoleMenuService.deleteByRoleIds(ids);

        //删除角色数据权限关系
        sysRoleDataScopeService.deleteByRoleIds(ids);
    }
}
