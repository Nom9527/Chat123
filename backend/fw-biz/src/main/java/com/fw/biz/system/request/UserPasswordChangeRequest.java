package com.fw.biz.system.request;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * @Author jiangshijian
 * @Date 2024/3/1
 */
@Data
@Schema(description = "密码修改请求参数")
public class UserPasswordChangeRequest {
    @Schema(description = "当前密码")
    String currentPassword;
    @Schema(description = "新密码")
    String newPassword;
}
