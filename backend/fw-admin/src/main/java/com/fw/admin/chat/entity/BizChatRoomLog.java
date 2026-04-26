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
 * 聊天记录
 * </p>
 *
 * @author allen
 * @since 2024-08-22
 */
@Getter
@Setter
@TableName("biz_chat_room_log")
@Schema(name = "BizChatRoomLog", description = "聊天记录")
public class BizChatRoomLog implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    @Schema(description = "发送人")
    @TableField("from_user_id")
    private Long fromUserId;

    @Schema(description = "发送人用户名")
    @TableField("from_user_name")
    private String fromUserName;

    @Schema(description = "发送人昵称")
    @TableField("from_nickname")
    private String fromNickname;

    @Schema(description = "头衔")
    @TableField("from_group")
    private String fromGroup;

    @Schema(description = "内容")
    @TableField("content")
    private String content;

    @Schema(description = "内容类型 1文字 2图片 3语音 4系统消息")
    @TableField("content_type")
    private Integer contentType;

    @Schema(description = "回复内容id")
    @TableField("recover_id")
    private Long recoverId;

    @Schema(description = "回复内容")
    @TableField("recover_content")
    private String recoverContent;

    @Schema(description = "回复类容类型  1文字 2图片 3语音")
    @TableField("recover_content_type")
    private Integer recoverContentType;

    @Schema(description = "聊天室类型  1英语 2中文 3日语 4葡萄牙语 5法语 6德语 7俄语 8韩语")
    @TableField("type")
    private Integer type;

    @Schema(description = "删除标识  0未删除  1删除")
    @TableField("deleted")
    private Integer deleted;

    @Schema(description = "创建时间")
    @TableField("create_time")
    private Long createTime;

    @Schema(description = "群id")
    @TableField("group_id")
    private Long groupId;

    @Schema(description = "图片消息时候图片的宽度")
    @TableField("width")
    private Integer width;

    @Schema(description = "图片消息时图片的高度")
    @TableField("high")
    private Integer high;

    @Schema(description = "发送人头像")
    @TableField("from_user_photo")
    private String fromUserPhoto;

    @Schema(description = "系统消息类型 0-非系统消息 1-提现 2-充值 3-红包消息")
    @TableField("sys_info_type")
    private Integer sysInfoType;

    @Schema(description = "消息类型，1文字 2图片 3语音 4系统消息 99:自定义表情")
    @TableField(exist = false)
    private Integer messageType;

    @Schema(description = "是否禁言")
    @TableField(exist = false)
    private Boolean blackList;
}
