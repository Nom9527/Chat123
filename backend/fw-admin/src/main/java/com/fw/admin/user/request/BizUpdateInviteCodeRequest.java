package com.fw.admin.user.request;

import com.fw.framework.common.page.PageCondition;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * biz用户 修改邀请码
 *
 * @author allen
 *
 * @date 2024/3/14
 */
@EqualsAndHashCode(callSuper = true)
@Data
@Schema(name = "修改邀请码")
public class BizUpdateInviteCodeRequest extends PageCondition {


    @Schema(description = "id")
    private Long id;

    /**
     * 头衔
     */
    @Schema(description = "邀请码")
    private String inviteCode;


}