package com.fw.biz.system.response;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * @Author jiangshijian
 * @Date 2024/4/8
 */
@Schema(description = "短信验证码")
@Data
public class BizSmsCodeResponse {
    @Schema(description = "验证码，非生产环境会返回数据")
    String code;
}
