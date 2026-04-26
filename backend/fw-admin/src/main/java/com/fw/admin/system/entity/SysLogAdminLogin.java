package com.fw.admin.system.entity;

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
 * 系统访问记录
 * </p>
 *
 * @author Jiangshijian
 * @since 2023-12-28
 */
@Getter
@Setter
@TableName("sys_log_admin_login")
@Schema(name = "SysLogAdminLogin对象", description = "系统访问记录")
public class SysLogAdminLogin implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "访问ID")
    @TableId(value = "info_id", type = IdType.AUTO)
    private Long infoId;

    @Schema(description = "用户账号")
    @TableField("user_name")
    private String userName;

    @Schema(description = "登录IP地址")
    @TableField("ipaddr")
    private String ipaddr;

    @Schema(description = "登录地点")
    @TableField("login_location")
    private String loginLocation;

    @Schema(description = "浏览器类型")
    @TableField("browser")
    private String browser;

    @Schema(description = "操作系统")
    @TableField("os")
    private String os;

    @Schema(description = "登录状态（1成功 0失败）")
    @TableField("status")
    private Integer status;

    @Schema(description = "提示消息")
    @TableField("msg")
    private String msg;

    @Schema(description = "访问时间")
    @TableField("login_time")
    private Date loginTime;
}
