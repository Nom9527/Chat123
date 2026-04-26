package com.fw.biz.dictionary.response;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * <p>
 * 字典表
 * </p>
 *
 * @author Jiangshijian
 * @since 2024-04-11
 */
@Data
 @Schema(name =  "字典查询结果")
public class BizSysDictionaryResponse {
    @Schema(description = "id")
    private Long id;

    @Schema(description = "编码")
    private String dicCode;

    @Schema(description = "值")
    private String dicKey;

    @Schema(description = "名称")
    private String dicValue;

    @Schema(description = "字典描述")
    private String description;

    @Schema(description = "排序")
    private Integer sort;
}
