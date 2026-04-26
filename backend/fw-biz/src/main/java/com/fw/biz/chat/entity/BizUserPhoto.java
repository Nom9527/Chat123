package com.fw.biz.chat.entity;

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
 * 通用头像
 * </p>
 *
 * @author allen
 * @since 2024-09-19
 */
@Getter
@Setter
@TableName("biz_user_photo")
@Schema(name = "BizUserPhoto", description = "通用头像")
public class BizUserPhoto implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "id")
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    @Schema(description = "地址")
    @TableField("url")
    private String url;

    @Schema(description = "创建时间")
    @TableField("create_time")
    private Date createTime;
}
