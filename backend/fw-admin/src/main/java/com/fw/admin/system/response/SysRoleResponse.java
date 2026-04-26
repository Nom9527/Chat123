package com.fw.admin.system.response;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.Date;
import java.util.List;

/**
 * @author Jiangshijian
 * @date 2024/3/14
 */
@Data
@Schema(name = "角色查询结果")
public class SysRoleResponse {
    @Schema(description = "id")
    private Long id;

    @Schema(description = "角色名称")
    private String name;

    @Schema(description = "角色编码")
    private String code;

    @Schema(description = "备注")
    private String remark;

    @Schema(description = "创建时间")
    private Date createDate;

    @Schema(description = "菜单ID列表")
    private List<Long> menuIdList;

    @Schema(description = "部门ID列表")
    private List<Long> deptIdList;

}