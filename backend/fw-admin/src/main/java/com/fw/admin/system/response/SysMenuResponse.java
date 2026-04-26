package com.fw.admin.system.response;

import com.fw.framework.common.tree.TreeNode;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.util.Date;

/**
 * 菜单查询结果
 *
 * @author Jiangshijian
 * @date 2024/3/14
 */
@EqualsAndHashCode(callSuper = true)
@Schema(name = "菜单查询结果")
@Data
public class SysMenuResponse extends TreeNode<SysMenuResponse> {

    @Schema(description = "id")
    private Long id;

    @Schema(description = "上级ID")
    private Long pid;

    @Schema(description = "菜单名称")
    private String name;

    @Schema(description = "菜单URL")
    private String url;

    @Schema(description = "类型  0：菜单   1：按钮")
    private Integer menuType;

    @Schema(description = "菜单图标")
    private String icon;

    @Schema(description = "授权(多个用逗号分隔，如：sys:user:list,sys:user:save)")
    private String permissions;

    @Schema(description = "排序")
    private Integer sort;

    @Schema(description = "创建时间")
    private Date createDate;

    @Schema(description = "上级菜单名称")
    private String parentName;
}