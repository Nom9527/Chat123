package com.fw.biz.system.request;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * @Author jiang
 * @Date 2023/4/11
 */
@Data
@Schema(description = "业务登录参数")
public class LoginRequest {
    @Schema(description = "密码")
    String password;
    @Schema(description = "用户名")
    String userName;

    @Schema(description = "登录类型 1-账密 2-验证码登录")
    private Integer type;

    @Schema(description = "验证码")
    private String code;

}
