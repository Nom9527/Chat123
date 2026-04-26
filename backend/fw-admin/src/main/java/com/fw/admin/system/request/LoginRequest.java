package com.fw.admin.system.request;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * @Author jiang
 * @Date 2023/4/11
 */
@Data
@Schema(description = "后台登录参数")
public class LoginRequest {
    @Schema(description = "验证码")
    String code;
    @Schema(description = "密码")
    String password;
    @Schema(description = "用户名")
    String userName;
    @Schema(description = "验证码uuid")
    String uuid;
}
