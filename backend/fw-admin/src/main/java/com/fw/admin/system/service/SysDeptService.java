package com.fw.admin.system.service;

import com.fw.admin.system.entity.SysDept;
import com.fw.admin.system.request.SysDeptRequest;
import com.fw.admin.system.response.SysDeptResponse;
import com.github.yulichang.base.MPJBaseService;

import java.util.List;
import java.util.Map;

/**
 * <p>
 * 部门管理 服务类
 * </p>
 *
 * @author Jiangshijian
 * @since 2024-03-14
 */
public interface SysDeptService extends MPJBaseService<SysDept> {

    /**
     * 查询部门列表
     *
     * @param params
     * @author Jiangshijian
     * @date 2024/3/14
     */
    List<SysDeptResponse> all();

    /**
     * 查询部门详情
     *
     * @param id
     * @author Jiangshijian
     * @date 2024/3/14
     */
    SysDeptResponse get(Long id);

    /**
     * 添加部门
     *
     * @param dto
     * @author Jiangshijian
     * @date 2024/3/14
     */
    void save(SysDeptRequest dto);

    /**
     * 更新部门
     *
     * @param dto
     * @author Jiangshijian
     * @date 2024/3/14
     */
    void update(SysDeptRequest dto);

    /**
     * 删除部门
     *
     * @param id
     * @author Jiangshijian
     * @date 2024/3/14
     */
    void delete(Long id);

    /**
     * 根据部门ID，获取本部门及子部门ID列表
     *
     * @param id
     * @author Jiangshijian
     * @date 2024/3/14
     */
    List<Long> getSubDeptIdList(Long id);

    /**
     * 根据用户，获取非超级管理员本部门及子部门ID列表
     *
     * @param userId
     * @return null:超级管理员 ,!=null:非超级管理员
     * @author Jiangshijian
     * @date 2024/3/14
     */
    List<Long> getSubDeptIdListByUserId(Long userId);
}
