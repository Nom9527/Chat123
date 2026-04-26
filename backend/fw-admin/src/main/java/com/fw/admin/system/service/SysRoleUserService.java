package com.fw.admin.system.service;

import com.fw.admin.system.entity.SysRoleUser;
import com.github.yulichang.base.MPJBaseService;

import java.util.List;

/**
 * <p>
 * 角色用户关系 服务类
 * </p>
 *
 * @author Jiangshijian
 * @since 2024-03-14
 */
public interface SysRoleUserService extends MPJBaseService<SysRoleUser> {

    /**
     * 保存或修改
     *
     * @param userId     用户ID
     * @param roleIdList 角色ID列表
     * @author Jiangshijian
     * @date 2024/3/14
     */
    void saveOrUpdate(Long userId, List<Long> roleIdList);

    /**
     * 根据角色ids，删除角色用户关系
     *
     * @param roleIds 角色ids
     * @author Jiangshijian
     * @date 2024/3/14
     */
    void deleteByRoleIds(List<Long> roleIds);

    /**
     * 根据用户id，删除角色用户关系
     *
     * @param userIds 用户ids
     * @author Jiangshijian
     * @date 2024/3/14
     */
    void deleteByUserIds(List<Long> userIds);

    /**
     * 角色ID列表
     *
     * @param userId 用户ID
     * @author Jiangshijian
     * @date 2024/3/14
     */
    List<Long> getRoleIdList(Long userId);

    /**
     * 角色code
     *
     * @param userId 用户ID
     * @author Jiangshijian
     * @date 2024/3/14
     */
    List<String> getRoleCodes(Long userId);
}
