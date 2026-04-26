package com.fw.biz.system.request;

import com.fw.biz.system.enums.SmsType;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * @Author jiangshijian
 * @Date 2024/4/8
 */
@Schema(description = "短信验证码请求参数")
@Data
public class BizSmsCodeRequest {
    @Schema(description = "图形验证码uuid，传了值才会校验图形验证码")
    String uuid;

    @Schema(description = "图形验证码")
    String code;

    @Schema(description = "国内手机号码，仅支持国内的,注销时此参数无效")
    String phone;

    @Schema(description = "短信类型：注册:register,重置密码:reset_password,注销账号:destroy,登录:login")
    SmsType smsType;
}
