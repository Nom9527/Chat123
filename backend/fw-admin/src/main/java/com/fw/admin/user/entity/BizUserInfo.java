package com.fw.admin.user.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.io.Serializable;
import java.util.Date;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;

/**
 * <p>
 * 用户基本信息
 * </p>
 *
 * @author allen
 * @since 2024-08-22
 */
@Getter
@Setter
@TableName("biz_user_info")
@Schema(name = "BizUserInfo", description = "用户基本信息")
public class BizUserInfo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "用户id")
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    @Schema(description = "归属app")
    @TableField("app_name")
    private String appName;

    @Schema(description = "用户编号，外显")
    @TableField("user_no")
    private String userNo;

    @Schema(description = "用户名")
    @TableField("user_name")
    private String userName;

    @Schema(description = "盐")
    @TableField("salt")
    private String salt;

    @Schema(description = "手机号码")
    @TableField("phone")
    private String phone;

    @Schema(description = "邮箱")
    @TableField("email")
    private String email;

    @Schema(description = "登陆密码")
    @TableField("password")
    private String password;

    @Schema(description = "昵称")
    @TableField("nick_name")
    private String nickName;

    @Schema(description = "头像")
    @TableField("photo")
    private String photo;

    @Schema(description = "用户来源 1:微信；2:qq；3:新浪微博；0:系统注册 ;4:手机号注册")
    @TableField("source")
    private Byte source;

    @Schema(description = "生日")
    @TableField("birth")
    private Date birth;

    @Schema(description = "性别 2女 1男 ")
    @TableField("gender")
    private Byte gender;

    @Schema(description = "所在省份")
    @TableField("province")
    private Long province;

    @Schema(description = "所在城市")
    @TableField("city")
    private Long city;

    @Schema(description = "签名")
    @TableField("signature")
    private String signature;

    @Schema(description = "启用状态,1:启用，2:限时封禁，3:永久封禁")
    @TableField("enabled")
    private Byte enabled;

    @Schema(description = "用户状态,0:无效；1:有效")
    @TableField("status")
    private Byte status;

    @Schema(description = "创建时间")
    @TableField("create_time")
    private Date createTime;

    @Schema(description = "最后修改时间")
    @TableField("update_time")
    private Date updateTime;

    @Schema(description = "上级id")
    @TableField("pid")
    private Long pid;
}
