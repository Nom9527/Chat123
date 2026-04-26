package com.fw.admin.system.service.impl;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.fw.admin.system.dao.SysRoleUserMapper;
import com.fw.admin.system.entity.SysRoleUser;
import com.fw.admin.system.service.SysRoleUserService;
import com.github.yulichang.base.MPJBaseServiceImpl;
import com.google.common.collect.Lists;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * <p>
 * 角色用户关系 服务实现类
 * </p>
 *
 * @author Jiangshijian
 * @since 2024-03-14
 */
@Service
public class SysRoleUserServiceImpl extends MPJBaseServiceImpl<SysRoleUserMapper, SysRoleUser> implements SysRoleUserService {

    @Override
    public void saveOrUpdate(Long userId, List<Long> roleIdList) {
        //先删除角色用户关系
        deleteByUserIds(Lists.newArrayList(userId));

        //用户没有一个角色权限的情况
        if (CollUtil.isEmpty(roleIdList)) {
            return;
        }

        //保存角色用户关系
        for (Long roleId : roleIdList) {
            SysRoleUser sysRoleUserEntity = new SysRoleUser();
            sysRoleUserEntity.setUserId(userId);
            sysRoleUserEntity.setRoleId(roleId);

            //保存
            baseMapper.insert(sysRoleUserEntity);
        }
    }

    @Override
    public void deleteByRoleIds(List<Long> roleIds) {
        baseMapper.delete(new LambdaQueryWrapper<SysRoleUser>().in(SysRoleUser::getRoleId, roleIds));
    }

    @Override
    public void deleteByUserIds(List<Long> userIds) {
        baseMapper.delete(new LambdaQueryWrapper<SysRoleUser>().in(SysRoleUser::getUserId, userIds));
    }

    @Override
    public List<Long> getRoleIdList(Long userId) {
        return baseMapper.selectList(new LambdaQueryWrapper<SysRoleUser>().eq(SysRoleUser::getUserId, userId)).stream().map(SysRoleUser::getRoleId).toList();
    }

    @Override
    public List<String> getRoleCodes(Long userId) {
        return baseMapper.getRoleCodes(userId);
    }
}
