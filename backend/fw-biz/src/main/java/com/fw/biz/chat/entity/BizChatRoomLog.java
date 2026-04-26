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
 * 聊天记录
 * </p>
 *
 * @author allen
 * @since 2024-08-21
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
    private Long fromUserId;

    @Schema(description = "发送人用户名")
    private String fromUserName;

    @Schema(description = "发送人昵称")
    private String fromNickname;

    @Schema(description = "头衔")
    private String fromGroup;

    @Schema(description = "内容")
    private String content;

    @Schema(description = "内容类型 1文字 2图片 3语音 4系统消息")
    private Integer contentType;

    @Schema(description = "回复内容id")
    private Long recoverId;

    @Schema(description = "回复内容")
    private String recoverContent;

    @Schema(description = "回复类容类型  1文字 2图片 3语音")
    private Integer recoverContentType;

    @Schema(description = "聊天室类型  1英语 2中文 3日语 4葡萄牙语 5法语 6德语 7俄语 8韩语")
    private Integer type;

    @Schema(description = "删除标识  0未删除  1删除")
    private Integer deleted;

    @Schema(description = "创建时间")
    private Long createTime;

    @Schema(description = "群id")
    private Long groupId;

    @Schema(description = "图片消息时候图片的宽度")
    private Integer width;

    @Schema(description = "图片消息时图片的高度")
    private Integer high;

    @Schema(description = "发送人头像")
    private String fromUserPhoto;

    @Schema(description = "系统消息类型 0-非系统消息 1-提现 2-充值 3-红包消息")
    private Integer sysInfoType;
}
