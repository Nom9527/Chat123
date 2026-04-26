package com.fw.biz.system.response;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Data;

import java.io.Serializable;

/**
 * @Author jiang
 * @Date 2023/4/11
 */
@Data
@Schema(description = "业务登录结果")
@Builder
public class LoginResponse implements Serializable {
    @Schema(description = "token")
    String token;
    @Schema(description = "用户id")
    long userId;
    @Schema(description = "用户名")
    String userName;
    @Schema(description = "过期时间,时间戳ms")
    long expireTime;
}
