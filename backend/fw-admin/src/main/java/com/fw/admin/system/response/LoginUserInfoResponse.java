package com.fw.admin.system.response;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * @Author jiang
 * @Date 2023/4/10
 */
@Data
@Schema(description = "用户登录信息")
public class LoginUserInfoResponse {
    @Schema(description = "用户id")
    Long userId;

    @Schema(description = "用户名")
    String userName;

    @Schema(description = "用户昵称")
    String nickName;

    @Schema(description = "邮箱")
    String email;

    @Schema(description = "手机号")
    String phone;
}
