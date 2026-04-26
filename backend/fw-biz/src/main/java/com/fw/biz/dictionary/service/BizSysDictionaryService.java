package com.fw.biz.dictionary.service;

import com.fw.biz.dictionary.entity.BizSysDictionary;
import com.fw.biz.dictionary.response.BizSysDictionaryResponse;
import com.github.yulichang.base.MPJBaseService;

import java.util.List;

/**
 * <p>
 * 字典表 服务类
 * </p>
 *
 * @author Jiangshijian
 * @since 2024-04-11
 */
public interface BizSysDictionaryService extends MPJBaseService<BizSysDictionary> {

    /**
     * 获取字典配置
     *
     * @param code
     * @author Jiangshijian
     * @date 2024/4/11
     */
    List<BizSysDictionaryResponse> getDicByCode(String code);

    /**
     * 获取字典配置
     *
     * @param parentCode
     * @author Jiangshijian
     * @date 2024/4/11
     */
    List<BizSysDictionaryResponse> getDicByParentCode(String parentCode);

    /**
     * 根据参数查询字典的值
     *
     * @param code
     * @param dicKey
     * @author Jiangshijian
     * @date 2024/4/11
     */
    BizSysDictionaryResponse getValue(String code, String dicKey);
}
