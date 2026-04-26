package com.fw.admin.user.response;

import com.baomidou.mybatisplus.annotation.TableField;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.Date;


/**
 * biz用户查询结果
 *
 * @author allen
 * @date 2024/3/14
 */
@Data
@Schema(name = "biz用户查询结果", description = "biz用户查询结果")
public class BizUserResponse {

    @Schema(description = "id")
    private Long id;

    @Schema(description = "用户名", requiredMode = Schema.RequiredMode.REQUIRED)
    private String userName;

    @Schema(description = "昵称")
    private String nickName;

    @Schema(description = "用户编号-邀请码", requiredMode = Schema.RequiredMode.REQUIRED)
    private Long userNo;

    @Schema(description = "头像")
    private String photo;

    @Schema(description = "手机号")
    private String phone;

    @Schema(description = "启用状态,1:启用，2:限时封禁，3:永久封禁")
    private Byte enabled;

    @Schema(description = "创建时间")
    private Date createTime;

    @Schema(description = "true-聊天室管理员")
    private Boolean isCrAdmin;

    @Schema(description = "邀请人id")
    private Long fid;

    @Schema(description = "是否删除聊天记录 false否 true是")
    private Boolean deleteChatRecord;

    @Schema(description = "是否禁言 false否 true是")
    private Boolean forbiddenSpeech;

    @Schema(description = "是否封禁 false否 true是")
    private Boolean close;

    @Schema(description = "邀请人-邀请码")
    @JsonProperty("fUserNo")
    private String fUserNo;

    @Schema(description = "邀请人-用户名")
    @JsonProperty("fUserName")
    private String fUserName;

    @Schema(description = "邀请人-昵称")
    @JsonProperty("fNickName")
    private String fNickName;
}