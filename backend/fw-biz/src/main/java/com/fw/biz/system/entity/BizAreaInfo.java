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
 * 地域信息
 * </p>
 *
 * @author Jiangshijian
 * @since 2024-03-06
 */
@Getter
@Setter
@TableName("biz_area_info")
@Schema(name = "BizAreaInfo对象", description = "地域信息")
public class BizAreaInfo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "id")
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    @Schema(description = "名称")
    private String name;

    @Schema(description = "类型")
    private Integer type;

    @Schema(description = "上级id")
    private Long parentId;

    @Schema(description = "启用状态,1:启用，2:限时封禁，3:永久封禁")
    private Integer enabled;

    @Schema(description = "用户状态,0:无效；1:有效")
    private Integer status;

    @Schema(description = "创建时间")
    private Date createTime;

    @Schema(description = "最后修改时间")
    private Date updateTime;
}
