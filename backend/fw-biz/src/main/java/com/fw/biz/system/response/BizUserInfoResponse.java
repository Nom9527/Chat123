package com.fw.biz.system.response;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;
import java.util.Date;

/**
 * <p>
 * 用户基本信息
 * </p>
 *
 * @author Jiangshijian
 * @since 2024-03-06
 */
@Getter
@Setter
@TableName("biz_user_info")
@Schema(name = "BizUserInfo对象", description = "用户基本信息response")
public class BizUserInfoResponse implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "用户id")
    private Long id;

    @Schema(description = "用户编号，外显，邀请码")
    private Long userNo;

    @Schema(description = "用户名")
    private String userName;

    @Schema(description = "手机号码")
    private String phone;

    @Schema(description = "昵称")
    private String nickName;

    @Schema(description = "头像")
    private String photo;

    @Schema(description = "创建时间")
    private Date createTime;

    @Schema(description = "是否禁言 false否 true是")
    private Boolean noSpeaking;

    @Schema(description = "是否客服 false否 true是")
    private Boolean isCs;

    @Schema(description = "角色 1-管理员")
    private Integer role;

    @Schema(description = "是否拥有删除聊天记录权限 false否 true是")
    private Boolean deleteChatRecord;

    @Schema(description = "是否拥有禁言权限 false否 true是")
    private Boolean forbiddenSpeech;

    @Schema(description = "是否拥有封禁权限 false否 true是")
    private Boolean close;

}
