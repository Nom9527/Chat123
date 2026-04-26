package com.fw.admin.system.request;

import com.fw.framework.common.page.PageCondition;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * @Author jiangshijian
 * @Date 2024/3/14
 */
@EqualsAndHashCode(callSuper = true)
@Data
@Schema(description = "角色列表查询参数")
public class SysRoleQryRequest extends PageCondition {
    @Schema(description = "角色名")
    String name;
}
