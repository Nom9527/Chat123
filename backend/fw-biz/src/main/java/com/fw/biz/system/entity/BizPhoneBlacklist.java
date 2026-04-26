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
 * 电话号码黑名单
 * </p>
 *
 * @author Jiangshijian
 * @since 2024-04-08
 */
@Getter
@Setter
@TableName("biz_phone_blacklist")
@Schema(name = "BizPhoneBlacklist对象", description = "电话号码黑名单")
public class BizPhoneBlacklist implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "ID")
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    @Schema(description = "类型 1精确匹配 2正则匹配")
    private Integer type;

    @Schema(description = "电话号码或正则表达式")
    private String phone;

    @Schema(description = "状态,0:无效；1:有效")
    private Integer status;

    @Schema(description = "创建时间")
    private Date createTime;

    @Schema(description = "最后修改时间")
    private Date updateTime;
}
