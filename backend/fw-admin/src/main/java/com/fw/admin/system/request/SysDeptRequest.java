package com.fw.admin.system.request;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.io.Serializable;
import java.util.Date;

/**
 * 部门管理
 *
 * @author Jiangshijian
 * @date 2024/3/14
 */
@Schema(name = "部门保存参数")
@Data
public class SysDeptRequest implements Serializable {
    private static final long serialVersionUID = 1L;

    @Schema(description = "id")
    private Long id;

    @Schema(description = "上级ID")
    private Long pid;

    @Schema(description = "部门名称")
    private String name;

    @Schema(description = "排序")
    private Integer sort;

    @Schema(description = "创建时间")
    private Date createDate;

    @Schema(description = "上级部门名称")
    private String parentName;

}