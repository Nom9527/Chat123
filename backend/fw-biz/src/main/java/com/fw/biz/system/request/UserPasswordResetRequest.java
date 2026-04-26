package com.fw.biz.system.request;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * @Author jiangshijian
 * @Date 2024/3/1
 */
@Data
@Schema(description = "密码重置请求参数")
public class UserPasswordResetRequest {
    @Schema(description = "手机号码")
    String phone;
    @Schema(description = "短信验证码")
    String code;
    @Schema(description = "新密码")
    String newPassword;
}
