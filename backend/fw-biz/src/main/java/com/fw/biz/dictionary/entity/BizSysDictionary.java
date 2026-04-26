package com.fw.biz.dictionary.entity;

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
 * 字典表
 * </p>
 *
 * @author Jiangshijian
 * @since 2024-04-11
 */
@Getter
@Setter
@TableName("sys_dictionary")
 @Schema(name =  "SysDictionary对象", description = "字典表")
public class BizSysDictionary implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    @Schema(description = "上级编码")
    private String parentCode;

    @Schema(description = "编码")
    private String dicCode;

    @Schema(description = "值")
    private String dicKey;

    @Schema(description = "名称")
    private String dicValue;

    @Schema(description = "字典描述")
    private String description;

    @Schema(description = "排序")
    private Integer sort;

    @Schema(description = "启用状态,0:无效；1:有效")
    private Integer enabled;

    @Schema(description = "状态,0:无效；1:有效")
    private Integer status;

    @Schema(description = "创建时间")
    private Date createTime;

    @Schema(description = "更新时间")
    private Date updateTime;
}
