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
 * 聊天室操作日志
 * </p>
 *
 * @author allen
 * @since 2024-08-22
 */
@Getter
@Setter
@TableName("biz_chat_room_operator_log")
@Schema(name = "BizChatRoomOperatorLog", description = "聊天室操作日志")
public class BizChatRoomOperatorLog implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    @Schema(description = "用户id")
    @TableField("user_id")
    private Long userId;

    @Schema(description = "用户名")
    @TableField("user_name")
    private String userName;

    @Schema(description = "昵称")
    @TableField("nickname")
    private String nickname;

    @Schema(description = "聊天室类型  1英语 2中文 3日语 4葡萄牙语 5法语 6德语 7俄语 8韩语")
    @TableField("chat_type")
    private Integer chatType;

    @Schema(description = "操作类型 1删除聊天 2 禁言 3管理员 4黑名单")
    @TableField("type")
    private Integer type;

    @Schema(description = "操作内容")
    @TableField("operator_content")
    private String operatorContent;

    @Schema(description = "消息id")
    @TableField("title_id")
    private Long titleId;

    @Schema(description = "内容")
    @TableField("content")
    private String content;

    @Schema(description = "内容类型 1文字 2图片  3语音 4视频")
    @TableField("content_type")
    private Integer contentType;

    @Schema(description = "操作人id")
    @TableField("operator_id")
    private Long operatorId;

    @Schema(description = "操作人姓名")
    @TableField("operator_name")
    private String operatorName;

    @Schema(description = "创建时间")
    @TableField("create_time")
    private Long createTime;
}
