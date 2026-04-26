package com.fw.admin.system.response;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Data;

/**
 * @Author jiang
 * @Date 2023/4/11
 */
@Data
@Schema(description = "登录结果")
@Builder
public class LoginResponse {
    @Schema(description = "token")
    String token;
    @Schema(description = "用户id")
    long userId;
    @Schema(description = "用户名")
    String userName;
    @Schema(description = "过期时间,时间戳ms")
    long expire;
}
