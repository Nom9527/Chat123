package com.fw.admin.system.response;

import com.fw.framework.common.tree.TreeNode;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serializable;
import java.util.Date;

@EqualsAndHashCode(callSuper = true)
@Schema(name = "部门查询结果")
@Data
public class SysDeptResponse extends TreeNode implements Serializable {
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