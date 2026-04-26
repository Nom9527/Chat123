package com.fw.admin.system.service;

import com.fw.admin.system.entity.SysUser;
import com.fw.admin.system.request.SysUserQryRequest;
import com.fw.admin.system.request.SysUserRequest;
import com.fw.admin.system.request.SysUserUpdatePasswordRequest;
import com.fw.admin.system.response.SysUserResponse;
import com.fw.framework.mybatis.plus.page.PageInfo;
import com.github.yulichang.base.MPJBaseService;

import java.util.List;

/**
 * <p>
 * 系统用户 服务类
 * </p>
 *
 * @author Jiangshijian
 * @since 2024-03-14
 */
public interface SysUserService extends MPJBaseService<SysUser> {
    /**
     * 分页查询
     *
     * @param request
     * @author Jiangshijian
     * @date 2024/3/14
     */
    PageInfo<SysUserResponse> page(SysUserQryRequest request);

    /**
     * 不分页查询
     *
     * @param request
     * @author Jiangshijian
     * @date 2024/3/14
     */
    List<SysUserResponse> list(SysUserQryRequest request);

    /***
     * 查询详情
     * @param id
     * @author Jiangshijian
     * @date 2024/3/14
     */
    SysUserResponse get(Long id);

    /**
     * 根据用户名查询
     *
     * @param username
     * @author Jiangshijian
     * @date 2024/3/14
     */
    SysUserResponse getByUsername(String username);

    /**
     * 新增
     *
     * @param dto
     * @author Jiangshijian
     * @date 2024/3/14
     */
    void save(SysUserRequest dto);

    /**
     * 修改
     *
     * @param dto
     * @author Jiangshijian
     * @date 2024/3/14
     */
    void update(SysUserRequest dto);

    /**
     * 删除用户
     *
     * @param ids
     * @author Jiangshijian
     * @date 2024/3/14
     */
    void delete(List<Long> ids);

    /**
     * 修改密码
     *
     * @param id          用户ID
     * @param newPassword 新密码
     * @author Jiangshijian
     * @date 2024/3/14
     */
    void updatePassword(SysUserUpdatePasswordRequest request);

    /**
     * 根据部门ID，查询用户数
     *
     * @param deptId 部门ID
     * @author Jiangshijian
     * @date 2024/3/14
     */
    long getCountByDeptId(Long deptId);

    /**
     * 根据部门ID,查询用户Id列表
     *
     * @param deptIdList 部门ID
     * @author Jiangshijian
     * @date 2024/3/14
     */
    List<Long> getUserIdListByDeptId(List<Long> deptIdList);

    /**
     * 获取用户权限
     *
     * @param sysUser
     * @author Jiangshijian
     * @date 2024/3/14
     */
    List<String> getPermissions(Long userId);

    /**
     * 获取用户权限
     *
     * @param sysUser
     * @author Jiangshijian
     * @date 2024/3/14
     */
    List<String> getPermissions(SysUser sysUser);
}
