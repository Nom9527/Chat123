package com.fw.biz.chat.entity;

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
 * @since 2024-08-21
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
    private String language;

    @Schema(description = "图片 true开启 false 关闭")
    private Boolean picture;

    @Schema(description = "单包最小人数")
    private Integer minNumber;

    @Schema(description = "单包最大人数")
    private Integer maxNumber;

    @Schema(description = "开奖时间(秒)")
    private Long drawingTime;

    @Schema(description = "规则内容")
    private String ruleContent;

    @Schema(description = "创建时间")
    private Long createTime;

    @Schema(description = "修改时间")
    private Long updateTime;

    @Schema(description = "是否删除 0否  1 删除")
    private Integer deleted;

    @Schema(description = "类型  1英语 2中文 3日语 4葡萄牙语 5法语 6德语 7俄语 8韩语")
    private Integer type;

    @Schema(description = "红包祝语")
    private String greetings;

    @Schema(description = "是否禁止发言 1-禁止")
    private Boolean prohibitSpeak;

    @Schema(description = "直播地址")
    private String liveAddress;

}
