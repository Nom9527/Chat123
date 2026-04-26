package com.fw.admin.system.request;

import com.fw.framework.common.page.PageCondition;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 用户保存参数
 *
 * @author Jiangshijian
 * @date 2024/3/14
 */
@EqualsAndHashCode(callSuper = true)
@Data
@Schema(name = "用户分页查询参数")
public class SysUserQryRequest extends PageCondition {
    @Schema(description = "用户名")
    private String username;

    @Schema(description = "性别   1男   2女    0保密")
    private Integer gender;

    @Schema(description = "部门ID")
    private Long deptId;
}