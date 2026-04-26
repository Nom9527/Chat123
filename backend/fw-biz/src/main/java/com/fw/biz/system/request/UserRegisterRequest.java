package com.fw.biz.system.request;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * @Author jiangshijian
 * @Date 2024/3/1
 */
@Data
@Schema(description = "用户注册请求参数")
public class UserRegisterRequest {

    @Schema(description = "用户名")
    String username;

    @Schema(description = "手机号码")
    String phone;
    @Schema(description = "短信验证码")
    String code;
    @Schema(description = "新密码")
    String password;

    @Schema(description = "类型 1:账密注册 2:验证码注册")
    Integer type;

    @Schema(description = "昵称")
    String nickname;

    @Schema(description = "邀请码")
    String inviteCode;

}
