package com.fw.biz.system.request;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import org.springframework.web.multipart.MultipartFile;

/**
 * @Author jiangshijian
 * @Date 2024/2/2
 */
@Data
@Schema(description = "用户信息修改请求参数")
public class UserInfoRequest {
    @Schema(description = "手机号码")
    private String phone;

    @Schema(description = "邮箱")
    private String email;

    @Schema(description = "昵称")
    private String nickName;

    @Schema(description = "头像")
    private String avatar;

    @Schema(description = "生日,时间戳")
    private Long birth;

    @Schema(description = "性别 2女 1男 ")
    private Integer gender;

    @Schema(description = "所在省份")
    private Long province;

    @Schema(description = "所在城市")
    private Long city;

    @Schema(description = "签名")
    private String signature;
}
