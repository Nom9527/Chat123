package com.fw.admin.system.service.impl;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.fw.admin.system.dao.SysDeptMapper;
import com.fw.admin.system.entity.SysDept;
import com.fw.admin.system.entity.SysUser;
import com.fw.admin.system.request.SysDeptRequest;
import com.fw.admin.system.response.SysDeptResponse;
import com.fw.admin.system.service.SysDeptService;
import com.fw.admin.system.service.SysUserService;
import com.fw.framework.common.enums.Status;
import com.fw.framework.common.exception.ErrorCode;
import com.fw.framework.common.exception.ExceptionTool;
import com.fw.framework.common.tree.TreeUtils;
import com.fw.framework.common.util.BeanUtil;
import com.fw.framework.security.core.util.SecurityUtils;
import com.github.yulichang.base.MPJBaseServiceImpl;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import jakarta.annotation.Resource;
import java.util.*;
import java.util.stream.Collectors;

/**
 * <p>
 * 部门管理 服务实现类
 * </p>
 *
 * @author Jiangshijian
 * @since 2024-03-14
 */
@Service
public class SysDeptServiceImpl extends MPJBaseServiceImpl<SysDeptMapper, SysDept> implements SysDeptService {
    // 部门根节点标识
    Long DEPT_ROOT = 0L;

    @Resource
    SysUserService sysUserService;

    @Override
    public List<SysDeptResponse> all() {
        // 普通管理员，只能查询所属部门及子部门的数据
        List<Long> subIds = this.getSubDeptIdListByUserId(SecurityUtils.getLoginUserId());
        // 查询部门列表
        List<SysDept> entityList = baseMapper.selectList(new LambdaQueryWrapper<SysDept>().in(CollUtil.isNotEmpty(subIds), SysDept::getId, subIds));

        // 转换实体列表为 DTO 列表并构建树形结构
        List<SysDeptResponse> dtoList = BeanUtil.copyToList(entityList, SysDeptResponse.class);
        return TreeUtils.build(dtoList);
    }

    @Override
    public SysDeptResponse get(Long id) {
        // 超级管理员，部门ID为 null
        if (id == null) {
            return null;
        }
        SysDept entity = baseMapper.selectById(id);
        return BeanUtil.copyProperties(entity, SysDeptResponse.class);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void save(SysDeptRequest dto) {
        dto.setPid(dto.getPid() == null ? 0L : dto.getPid());
        SysDept entity = BeanUtil.copyProperties(dto, SysDept.class);
        entity.setPids(getPidList(entity.getPid()));
        baseMapper.insert(entity);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void update(SysDeptRequest dto) {
        dto.setPid(dto.getPid() == null ? 0L : dto.getPid());
        SysDept entity = BeanUtil.copyProperties(dto, SysDept.class);

        // 上级部门不能为自身
        ExceptionTool.assertTrue(!entity.getId().equals(entity.getPid()), ErrorCode.UNSUPPORTED_OPERATION, "上级部门不能为自身");

        // 上级部门不能为下级部门
        List<Long> subDeptList = getSubDeptIdList(entity.getId());
        ExceptionTool.assertTrue(!subDeptList.contains(entity.getPid()), ErrorCode.UNSUPPORTED_OPERATION, "上级部门不能为下级部门");

        entity.setPids(getPidList(entity.getPid()));
        updateById(entity);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void delete(Long id) {
        // 判断是否有子部门
        List<Long> subList = baseMapper.selectList(new LambdaQueryWrapper<SysDept>().like(SysDept::getPids, id))
                .stream()
                .map(SysDept::getId)
                .collect(Collectors.toList());

        ExceptionTool.assertTrue(CollUtil.isEmpty(subList), ErrorCode.UNSUPPORTED_OPERATION, "子部门不为空");

        // 判断部门下面是否有用户
        long count = sysUserService.count(new LambdaQueryWrapper<SysUser>().eq(SysUser::getStatus,  Status.normal).eq(SysUser::getDeptId, id));
        ExceptionTool.assertTrue(count == 0, ErrorCode.BUSINESS_ERROR, "部门下面是存在有效用户");

        // 删除
        baseMapper.deleteById(id);
    }

    @Override
    public List<Long> getSubDeptIdList(Long id) {
        List<Long> deptIdList = baseMapper.selectList(new LambdaQueryWrapper<SysDept>().like(SysDept::getPids, id))
                .stream()
                .map(SysDept::getId)
                .collect(Collectors.toList());
        deptIdList.add(id);
        return deptIdList;
    }

    @Override
    public List<Long> getSubDeptIdListByUserId(Long userId) {
        // 普通管理员，只能查询所属部门及子部门的数据
        SysUser user = sysUserService.getById(userId);
        if (null != user && !Objects.equals(user.getSuperAdmin(), 1)) {
            return getSubDeptIdList(user.getDeptId());
        }
        return null;
    }

    /**
     * 获取所有上级部门ID
     *
     * @param pid 上级ID
     */
    private String getPidList(Long pid) {
        // 顶级部门，无上级部门
        if (DEPT_ROOT.equals(pid)) {
            return DEPT_ROOT + "";
        }

        // 所有部门的 id、pid 列表
        List<SysDept> deptList = baseMapper.selectList();

        // list 转 map
        Map<Long, SysDept> map = new HashMap<>(deptList.size());
        for (SysDept entity : deptList) {
            map.put(entity.getId(), entity);
        }

        // 递归查询所有上级部门ID列表
        List<Long> pidList = new ArrayList<>();
        getPidTree(pid, map, pidList);

        return StringUtils.join(pidList, ",");
    }

    private void getPidTree(Long pid, Map<Long, SysDept> map, List<Long> pidList) {
        // 顶级部门，无上级部门
        if (DEPT_ROOT.equals(pid)) {
            return;
        }

        // 上级部门存在
        SysDept parent = map.get(pid);
        if (parent != null) {
            getPidTree(parent.getPid(), map, pidList);
        }

        pidList.add(pid);
    }
}
