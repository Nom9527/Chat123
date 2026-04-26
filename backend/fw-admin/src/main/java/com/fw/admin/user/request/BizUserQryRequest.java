package com.fw.admin.user.request;

import com.fw.framework.common.page.PageCondition;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * biz用户
 *
 * @author allen
 *
 * @date 2024/3/14
 */
@EqualsAndHashCode(callSuper = true)
@Data
@Schema(name = "biz用户分页查询参数")
public class BizUserQryRequest extends PageCondition {

    @Schema(description = "手机号")
    private String phone;

    @Schema(description = "用户编号-邀请码")
    private String userNo;

    @Schema(description = "id")
    private String id;

    @Schema(description = "昵称")
    private String nickName;

}