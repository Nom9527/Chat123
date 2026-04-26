package com.fw.admin.chat.entity;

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
 * 聊天，客服聊天记录
 * </p>
 *
 * @author allen
 * @since 2024-09-19
 */
@Getter
@Setter
@TableName("biz_chat_customer_service_log")
@Schema(name = "BizChatCustomerServiceLog", description = "聊天，客服聊天记录")
public class BizChatCustomerServiceLog implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "id")
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    @Schema(description = "客服id")
    @TableField("cs_id")
    private Long csId;

    @Schema(description = "用户id")
    @TableField("user_id")
    private Long userId;

    @Schema(description = "消息类型，1文字 2图片 3语音 4系统消息 5红包消息;99:自定义表情")
    @TableField("message_type")
    private Integer messageType;

    @Schema(description = "消息内容")
    @TableField("content")
    private String content;

    @Schema(description = "发送人")
    @TableField("from_user_id")
    private Long fromUserId;

    @Schema(description = "发送人用户名")
    @TableField("from_user_name")
    private String fromUserName;

    @Schema(description = "发送人昵称")
    @TableField("from_nickname")
    private String fromNickname;

    @Schema(description = "发送人头像")
    @TableField("from_user_photo")
    private String fromUserPhoto;

    @Schema(description = "创建时间")
    @TableField("create_time")
    private Date createTime;

    @Schema(description = "接收人id")
    @TableField("to_user_id")
    private Long toUserId;

    @Schema(description = "接收人用户名")
    @TableField("to_user_name")
    private String toUserName;

    @Schema(description = "接收人昵称")
    @TableField("to_nickname")
    private String toNickname;

    @Schema(description = "图片消息时候图片的宽度")
    @TableField("width")
    private Integer width;

    @Schema(description = "图片消息时图片的高度")
    @TableField("high")
    private Integer high;

    @Schema(description = "回复内容id")
    @TableField("recover_id")
    private Long recoverId;

    @Schema(description = "回复内容")
    @TableField("recover_content")
    private String recoverContent;

    @Schema(description = "回复类容类型  1文字 2图片 3语音")
    @TableField("recover_content_type")
    private Integer recoverContentType;

    @Schema(description = "接收人头像")
    @TableField("to_user_photo")
    private String toUserPhoto;

    @Schema(description = "是否已读")
    @TableField("is_read")
    private Boolean isRead;

}
