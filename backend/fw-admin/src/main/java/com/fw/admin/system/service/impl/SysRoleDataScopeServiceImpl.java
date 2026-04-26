package com.fw.admin.system.service.impl;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.fw.admin.system.dao.SysRoleDataScopeMapper;
import com.fw.admin.system.entity.SysRoleDataScope;
import com.fw.admin.system.service.SysRoleDataScopeService;
import com.github.yulichang.base.MPJBaseServiceImpl;
import com.google.common.collect.Lists;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 角色数据权限 服务实现类
 * </p>
 *
 * @author Jiangshijian
 * @since 2024-03-14
 */
@Service
public class SysRoleDataScopeServiceImpl extends MPJBaseServiceImpl<SysRoleDataScopeMapper, SysRoleDataScope> implements SysRoleDataScopeService {

    @Override
    public List<Long> getDeptIdList(Long roleId) {
        return baseMapper.selectList(new LambdaQueryWrapper<SysRoleDataScope>().eq(SysRoleDataScope::getRoleId, roleId)).stream().map(SysRoleDataScope::getDeptId).toList();
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void saveOrUpdate(Long roleId, List<Long> deptIdList) {
        //先删除角色数据权限关系
        deleteByRoleIds(Lists.newArrayList(roleId));

        //角色没有一个数据权限的情况
        if (CollUtil.isEmpty(deptIdList)) {
            return;
        }

        //保存角色数据权限关系
        for (Long deptId : deptIdList) {
            SysRoleDataScope sysRoleDataScopeEntity = new SysRoleDataScope();
            sysRoleDataScopeEntity.setDeptId(deptId);
            sysRoleDataScopeEntity.setRoleId(roleId);

            //保存
            baseMapper.insert(sysRoleDataScopeEntity);
        }
    }

    @Override
    public void deleteByRoleIds(List<Long> roleIds) {
        baseMapper.delete(new LambdaUpdateWrapper<SysRoleDataScope>().in(SysRoleDataScope::getRoleId, roleIds));
    }
}
