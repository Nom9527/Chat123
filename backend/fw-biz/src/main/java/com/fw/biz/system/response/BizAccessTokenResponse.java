package com.fw.biz.system.response;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Data;

import java.io.Serializable;

/**
 * 获取access_token返回信息
 *
 * @author Jiangshijian
 * @date 2024/3/7
 */
@Data
@Schema(description = "查询accessToken返回信息")
@Builder
public class BizAccessTokenResponse implements Serializable {
    @Schema(description = "access_token")
    private String accessToken;
    @Schema(description = "小程序应用ID")
    private String appId;
}
