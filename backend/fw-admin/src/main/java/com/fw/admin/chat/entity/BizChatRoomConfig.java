package com.fw.admin.chat.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.io.Serializable;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;

/**
 * <p>
 * 聊天室参数设置
 * </p>
 *
 * @author allen
 * @since 2024-08-22
 */
@Getter
@Setter
@TableName("biz_chat_room_config")
@Schema(name = "BizChatRoomConfig", description = "聊天室参数设置")
public class BizChatRoomConfig implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    @Schema(description = "语言")
    @TableField("language")
    private String language;

    @Schema(description = "图片 true开启 false 关闭")
    @TableField("picture")
    private Boolean picture;

    @Schema(description = "单包最小人数")
    @TableField("min_number")
    private Integer minNumber;

    @Schema(description = "单包最大人数")
    @TableField("max_number")
    private Integer maxNumber;

    @Schema(description = "开奖时间(秒)")
    @TableField("drawing_time")
    private Long drawingTime;

    @Schema(description = "规则内容")
    @TableField("rule_content")
    private String ruleContent;

    @Schema(description = "创建时间")
    @TableField("create_time")
    private Long createTime;

    @Schema(description = "修改时间")
    @TableField("update_time")
    private Long updateTime;

    @Schema(description = "是否删除 0否  1 删除")
    @TableField("deleted")
    private Integer deleted;

    @Schema(description = "类型  1英语 2中文 3日语 4葡萄牙语 5法语 6德语 7俄语 8韩语")
    @TableField("type")
    private Integer type;

    @Schema(description = "红包祝语")
    @TableField("greetings")
    private String greetings;

    @Schema(description = "直播地址")
    @TableField("live_address")
    private String liveAddress;
}
