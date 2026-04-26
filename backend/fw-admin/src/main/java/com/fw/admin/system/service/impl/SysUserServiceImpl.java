package com.fw.admin.system.service.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.crypto.digest.BCrypt;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.fw.admin.system.dao.SysUserMapper;
import com.fw.admin.system.entity.SysDept;
import com.fw.admin.system.entity.SysUser;
import com.fw.admin.system.request.SysUserQryRequest;
import com.fw.admin.system.request.SysUserRequest;
import com.fw.admin.system.request.SysUserUpdatePasswordRequest;
import com.fw.admin.system.response.SysUserResponse;
import com.fw.admin.system.service.SysDeptService;
import com.fw.admin.system.service.SysMenuService;
import com.fw.admin.system.service.SysRoleUserService;
import com.fw.admin.system.service.SysUserService;
import com.fw.framework.common.enums.Status;
import com.fw.framework.common.exception.ErrorCode;
import com.fw.framework.common.exception.ExceptionTool;
import com.fw.framework.common.util.BeanUtil;
import com.fw.framework.mybatis.plus.page.PageInfo;
import com.fw.framework.mybatis.plus.page.PageUtil;
import com.fw.framework.security.core.util.SecurityUtils;
import com.github.pagehelper.page.PageMethod;
import com.github.yulichang.base.MPJBaseServiceImpl;
import com.google.common.collect.Lists;
import jakarta.annotation.Resource;
import org.apache.commons.lang3.StringUtils;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Collection;
import java.util.List;
import java.util.Objects;

/**
 * <p>
 * 系统用户 服务实现类
 * </p>
 *
 * @author Jiangshijian
 * @since 2024-03-14
 */
@Service
public class SysUserServiceImpl extends MPJBaseServiceImpl<SysUserMapper, SysUser> implements SysUserService {

    @Resource
    SysRoleUserService sysRoleUserService;

    @Resource
    @Lazy
    SysDeptService sysDeptService;

    @Resource
    @Lazy
    SysMenuService sysMenuService;

    @Override
    public PageInfo<SysUserResponse> page(SysUserQryRequest request) {
        LambdaQueryWrapper<SysUser> wrapper = this.buildWrapper(request);
        PageMethod.startPage(request.getPageNum(), request.getPageSize(), PageUtil.buildSort(request, "id desc"));
        List<SysUser> list = baseMapper.selectList(wrapper);
        return new PageInfo<>(list, this::build);
    }

    @Override
    public List<SysUserResponse> list(SysUserQryRequest request) {
        LambdaQueryWrapper<SysUser> wrapper = this.buildWrapper(request);
        wrapper.orderByDesc(SysUser::getId);
        List<SysUser> list = baseMapper.selectList(wrapper);
        return list.stream().map(this::build).toList();
    }

    private LambdaQueryWrapper<SysUser> buildWrapper(SysUserQryRequest request) {
        //普通管理员，只能查询所属部门及子部门的数据
        List<Long> subIds = sysDeptService.getSubDeptIdListByUserId(SecurityUtils.getLoginUserId());
        return new LambdaQueryWrapper<SysUser>()
                .like(StringUtils.isNotBlank(request.getUsername()), SysUser::getUsername, request.getUsername())
                .eq(null != request.getGender(), SysUser::getGender, request.getGender())
                .eq(null != request.getDeptId(), SysUser::getDeptId, request.getDeptId())
                .in(CollUtil.isNotEmpty(subIds), SysUser::getDeptId, subIds);
    }

    private SysUserResponse build(SysUser user) {
        SysUserResponse response = BeanUtil.copyProperties(user, SysUserResponse.class);
        response.setRoleIdList(sysRoleUserService.getRoleIdList(user.getId()));
        if (null != user.getDeptId()) {
            SysDept dept = sysDeptService.getById(user.getDeptId());
            if (null != dept) {
                response.setDeptName(dept.getName());
            }
        }
        return response;
    }

    @Override
    public SysUserResponse get(Long id) {
        SysUser sysUser = baseMapper.selectById(id);
        return ObjectUtil.defaultIfNull(sysUser, this::build, null);
    }

    @Override
    public SysUserResponse getByUsername(String username) {
        SysUser sysUser = baseMapper.selectOne(SysUser::getStatus, Status.normal, SysUser::getUsername, username);
        return ObjectUtil.defaultIfNull(sysUser, this::build, null);
    }

    @Override
    public void save(SysUserRequest request) {
        SysUser entity = BeanUtil.copyProperties(request, SysUser.class);

        //密码加密
        entity.setPassword(BCrypt.hashpw(request.getPassword()));

        //保存用户
        baseMapper.insert(entity);

        //保存角色用户关系
        sysRoleUserService.saveOrUpdate(entity.getId(), request.getRoleIdList());
    }

    @Override
    public void update(SysUserRequest request) {
        SysUser entity = BeanUtil.copyProperties(request, SysUser.class);

        //密码加密
        if (StrUtil.isBlank(request.getPassword())) {
            entity.setPassword(null);
        } else {
            entity.setPassword(BCrypt.hashpw(request.getPassword()));
        }

        //更新用户
        updateById(entity);

        //更新角色用户关系
        sysRoleUserService.saveOrUpdate(entity.getId(), request.getRoleIdList());
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void delete(List<Long> ids) {
        //删除用户
        baseMapper.deleteBatchIds(ids);

        //删除角色用户关系
        sysRoleUserService.deleteByUserIds(ids);
    }

    @Override
    public void updatePassword(SysUserUpdatePasswordRequest request) {
        SysUser old = baseMapper.selectById(SecurityUtils.getLoginUserId());
        ExceptionTool.assertNotNull(old, ErrorCode.BUSINESS_ERROR, "获取用户信息出错");
        ExceptionTool.assertTrue(BCrypt.checkpw(request.getPassword(), old.getPassword()), ErrorCode.BUSINESS_ERROR, "原密码错误");
        SysUser user = new SysUser();
        user.setId(old.getId());
        user.setPassword(BCrypt.hashpw(request.getNewPassword()));
        baseMapper.updateById(user);
    }

    @Override
    public long getCountByDeptId(Long deptId) {
        return baseMapper.selectCount(new LambdaQueryWrapper<SysUser>().eq(SysUser::getStatus, Status.normal).eq(SysUser::getDeptId, deptId));
    }

    @Override
    public List<Long> getUserIdListByDeptId(List<Long> deptIdList) {
        return baseMapper.selectList(new LambdaQueryWrapper<SysUser>().eq(SysUser::getStatus, Status.normal).in(SysUser::getDeptId, deptIdList))
                .stream()
                .map(SysUser::getId)
                .toList();
    }

    @Override
    public List<String> getPermissions(SysUser sysUser) {
        if (null == sysUser) {
            return Lists.newArrayList();
        }
        if (Objects.equals(sysUser.getSuperAdmin(), 1)) {
            //超级管理员拥有全部权限
            return sysMenuService.list()
                    .stream()
                    .filter(item -> StringUtils.isNotBlank(item.getPermissions()))
                    .map(item -> Lists.newArrayList(item.getPermissions().split(",")))
                    .flatMap(Collection::stream)
                    .filter(StrUtil::isNotBlank)
                    .distinct()
                    .toList();
        } else {
            return baseMapper.getUserPermissions(sysUser.getId())
                    .stream()
                    .filter(StrUtil::isNotBlank)
                    .map(item -> Lists.newArrayList(item.split(",")))
                    .flatMap(Collection::stream)
                    .filter(StrUtil::isNotBlank)
                    .distinct()
                    .toList();
        }
    }

    @Override
    public List<String> getPermissions(Long userId) {
        if (null == userId) {
            return Lists.newArrayList();
        }
        return this.getPermissions(baseMapper.selectById(userId));
    }
}
