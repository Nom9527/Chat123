package com.fw.biz.system.entity;

import com.baomidou.mybatisplus.annotation.IdType;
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
@Schema(name = "BizUserInfo对象", description = "用户基本信息")
public class BizUserInfo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "用户id")
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    @Schema(description = "归属app")
    private String appName;

    @Schema(description = "用户编号，外显，邀请码")
    private String userNo;

    @Schema(description = "用户名")
    private String userName;

    @Schema(description = "盐")
    private String salt;

    @Schema(description = "手机号码")
    private String phone;

    @Schema(description = "邮箱")
    private String email;

    @Schema(description = "登陆密码")
    private String password;

    @Schema(description = "昵称")
    private String nickName;

    @Schema(description = "头像")
    private String photo;

    @Schema(description = "用户来源 1:微信；2:qq；3:新浪微博；0:系统注册")
    private Integer source;

    @Schema(description = "生日")
    private Date birth;

    @Schema(description = "性别 2女 1男 ")
    private Integer gender;

    @Schema(description = "所在省份")
    private Long province;

    @Schema(description = "所在城市")
    private Long city;

    @Schema(description = "签名")
    private String signature;

    @Schema(description = "启用状态,1:启用，2:限时封禁，3:永久封禁")
    private Integer enabled;

    @Schema(description = "用户状态,0:无效；1:有效")
    private Integer status;

    @Schema(description = "创建时间")
    private Date createTime;

    @Schema(description = "最后修改时间")
    private Date updateTime;

    @Schema(description = "上级id")
    private Long pid;
}
