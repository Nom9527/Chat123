package com.fw.biz.system.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

/**
 * @Author jiangshijian
 * @Date 2024/3/7
 */
@Data
@Schema(description = "小程序授权登录参数")
public class BizAppletLoginRequest {
    /**
     * 登陆授权code
     */
    @NotBlank(message = "授权码不能为空")
    @Schema(description = "登陆授权code")
    private String code;

    /**
     * 敏感数据完整用户信息的加密数据
     */
    @NotBlank(message = "加密数据不能为空")
    @Schema(description = "敏感数据完整用户信息的加密数据")
    private String encryptedData;

    /**
     * 加密初始向量
     */
    @NotBlank(message = "加密算法的初始向量不能为空")
    @Schema(description = "加密初始向量")
    private String iv;
}
