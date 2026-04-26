package com.fw.biz.attr.entity;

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
 * 附件表
 * </p>
 *
 * @author Jiangshijian
 * @since 2024-04-16
 */
@Getter
@Setter
@TableName("biz_attr")
@Schema(name = "BizAttr对象", description = "附件表")
public class BizAttr implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "ID")
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    @Schema(description = "原始的对象id")
    private Long originalId;

    @Schema(description = "原始对象类型")
    private Integer originalType;

    @Schema(description = "文件类型 1图片 2视频 3音频")
    private Integer type;

    @Schema(description = "图片或者视频存储在oss上的对象id")
    private String objectId;

    @Schema(description = "视频的截图存储id")
    private String thumbnail;

    @Schema(description = "宽度")
    private Integer width;

    @Schema(description = "高度")
    private Integer high;

    @Schema(description = "md5值")
    private String imgMd5;

    @Schema(description = "状态,0:无效；1:有效")
    private Integer status;

    @Schema(description = "创建时间")
    private Date createTime;

    @Schema(description = "最后修改时间")
    private Date updateTime;
}
