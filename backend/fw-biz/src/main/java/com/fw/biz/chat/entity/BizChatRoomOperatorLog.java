package com.fw.biz.chat.entity;

import com.baomidou.mybatisplus.annotation.IdType;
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
 * @since 2024-08-21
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
    private Long userId;

    @Schema(description = "用户名")
    private String userName;

    @Schema(description = "昵称")
    private String nickname;

    @Schema(description = "聊天室类型  1英语 2中文 3日语 4葡萄牙语 5法语 6德语 7俄语 8韩语")
    private Integer chatType;

    @Schema(description = "操作类型 1删除聊天 2 禁言 3管理员 4黑名单")
    private Integer type;

    @Schema(description = "操作内容")
    private String operatorContent;

    @Schema(description = "消息id")
    private Long titleId;

    @Schema(description = "内容")
    private String content;

    @Schema(description = "内容类型 1文字 2图片  3语音 4视频")
    private Integer contentType;

    @Schema(description = "操作人id")
    private Long operatorId;

    @Schema(description = "操作人姓名")
    private String operatorName;

    @Schema(description = "创建时间")
    private Long createTime;
}
