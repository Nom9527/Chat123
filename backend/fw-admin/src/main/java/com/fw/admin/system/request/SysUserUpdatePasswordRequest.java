package com.fw.admin.system.request;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
@Schema(name = "修改密码请求参数")
public class SysUserUpdatePasswordRequest {

    @Schema(description = "原密码")
    private String password;

    @Schema(description = "新密码")
    private String newPassword;
}