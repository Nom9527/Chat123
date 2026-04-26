package com.fw.biz.system.response;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;

/**
 * <p>
 * 地域信息
 * </p>
 *
 * @author Jiangshijian
 * @since 2024-02-02
 */
@Getter
@Setter
@Schema(name = "地域信息查询结果")
public class BizAreaInfoResponse implements Serializable {

    @Schema(description = "id")
    private Long id;

    @Schema(description = "名称")
    private String name;

    @Schema(description = "类型 1国家，2省，3市，4区")
    private Integer type;

    @Schema(description = "上级id")
    private Long parentId;

}
