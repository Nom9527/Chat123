package com.fw.admin.dictionary.service;

import com.fw.admin.dictionary.entity.SysDictionary;
import com.fw.admin.dictionary.request.SysDictionaryPageRequest;
import com.fw.admin.dictionary.request.SysDictionaryRequest;
import com.fw.admin.dictionary.response.SysDictionaryResponse;
import com.fw.framework.mybatis.plus.page.PageInfo;
import com.github.yulichang.base.MPJBaseService;

/**
 * <p>
 * 字典表 服务类
 * </p>
 *
 * @author Jiangshijian
 * @since 2024-04-11
 */
public interface SysDictionaryService extends MPJBaseService<SysDictionary> {
    /**
     * 添加/修改
     *
     * @param request
     * @author Jiangshijian
     * @date 2024/4/9
     */
    void save(SysDictionaryRequest request);

    /**
     * 启用/停用
     *
     * @param id
     * @author Jiangshijian
     * @date 2024/4/9
     */
    void enable(long id);

    /**
     * 删除
     *
     * @param id
     * @author Jiangshijian
     * @date 2024/4/9
     */
    void del(long id);

    /**
     * 分页查询
     *
     * @param request
     * @author Jiangshijian
     * @date 2024/4/9
     */
    PageInfo<SysDictionaryResponse> page(SysDictionaryPageRequest request);
}
