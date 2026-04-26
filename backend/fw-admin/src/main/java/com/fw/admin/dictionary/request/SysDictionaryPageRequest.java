package com.fw.admin.dictionary.request;

import com.fw.framework.common.page.PageCondition;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * <p>
 * 字典表
 * </p>
 *
 * @author Jiangshijian
 * @since 2024-04-11
 */
@EqualsAndHashCode(callSuper = true)
@Data
 @Schema(name =  "添加/修改字典表")
public class SysDictionaryPageRequest extends PageCondition {
    @Schema(description = "上级编码")
    private String parentCode;

    @Schema(description = "编码")
    private String dicCode;

    @Schema(description = "值")
    private String dicKey;

    @Schema(description = "启用状态,0:无效；1:有效")
    private Integer enabled;
}
