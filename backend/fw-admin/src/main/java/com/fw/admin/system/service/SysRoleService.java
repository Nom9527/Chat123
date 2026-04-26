package com.fw.admin.system.service;

import com.fw.admin.system.entity.SysRole;
import com.fw.admin.system.request.SysRoleQryRequest;
import com.fw.admin.system.request.SysRoleRequest;
import com.fw.admin.system.response.SysRoleResponse;
import com.fw.framework.mybatis.plus.page.PageInfo;
import com.github.yulichang.base.MPJBaseService;

import java.util.List;

/**
 * <p>
 * 角色管理 服务类
 * </p>
 *
 * @author Jiangshijian
 * @since 2024-03-14
 */
public interface SysRoleService extends MPJBaseService<SysRole> {

    /**
     * 分页查询角色
     *
     * @param request
     * @author Jiangshijian
     * @date 2024/3/14
     */
    PageInfo<SysRoleResponse> page(SysRoleQryRequest request);

    /**
     * 查询全部角色
     *
     * @author Jiangshijian
     * @date 2024/3/14
     */
    List<SysRoleResponse> all();

    /**
     * 查询角色
     *
     * @param id
     * @author Jiangshijian
     * @date 2024/3/14
     */
    SysRoleResponse get(Long id);

    /**
     * 新增角色
     *
     * @param dto
     * @author Jiangshijian
     * @date 2024/3/14
     */
    void save(SysRoleRequest dto);

    /**
     * 更新角色
     *
     * @param dto
     * @author Jiangshijian
     * @date 2024/3/14
     */
    void update(SysRoleRequest dto);

    /**
     * 删除角色
     *
     * @param ids
     * @author Jiangshijian
     * @date 2024/3/14
     */
    void delete(List<Long> ids);
}
