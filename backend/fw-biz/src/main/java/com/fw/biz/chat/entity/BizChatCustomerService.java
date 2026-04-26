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
 * 聊天，客服
 * </p>
 *
 * @author allen
 * @since 2024-09-19
 */
@Getter
@Setter
@TableName("biz_chat_customer_service")
@Schema(name = "BizChatCustomerService", description = "聊天，客服")
public class BizChatCustomerService implements Serializable {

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

    @Schema(description = "最后发送的消息类型,消息类型，1文字 2图片 3语音 4系统消息 5红包消息;99:自定义表情")
    @TableField("last_message_type")
    private Integer lastMessageType;

    @Schema(description = "最后发送的消息类型")
    @TableField("last_content")
    private String lastContent;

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

    @Schema(description = "最后消息发送时间")
    @TableField("last_msg_time")
    private Long lastMsgTime;

    @Schema(description = "图片消息时候图片的宽度")
    @TableField("width")
    private Integer width;

    @Schema(description = "图片消息时图片的高度")
    @TableField("high")
    private Integer high;

    @Schema(description = "创建时间")
    @TableField("create_time")
    private Date createTime;

    @Schema(description = "是否禁言-false未禁言 true禁言")
    @TableField("no_speaking")
    private Boolean noSpeaking;

    @Schema(description = "是否删除-false未删除 true已删除")
    @TableField("is_delete")
    private Boolean isDelete;

    @Schema(description = "客服昵称")
    @TableField(exist = false)
    private String csNickname;

    @Schema(description = "客服头像")
    @TableField(exist = false)
    private String csPhoto;

    @Schema(description = "用户昵称")
    @TableField(exist = false)
    private String userNickname;

    @Schema(description = "用户头像")
    @TableField(exist = false)
    private String userPhoto;

    @Schema(description = "未读数量")
    @TableField(exist = false)
    private Integer unreadNum;
}
