package com.fw.admin.user.request;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;


/**
 * @author allen
 **/
@Data
@Schema(name = "群聊消息返回信息")
public class GroupMessageRequest {

    @Schema(description = "群ID")
    private Long groupId;

    @Schema(description = "类型 1英语 2中文 3日语 4葡萄牙语 5法语 6德语 7俄语 8韩语")
    private Integer groupType;

    @Schema(description = "消息ID")
    private Long msgId;

    @Schema(description = "消息发送人ID")
    private Long fromUserId;

    @Schema(description = "消息发送人昵称")
    private String fromUserNickName;

    @Schema(description = "消息发送人头像")
    private String fromUserPhoto;

    @Schema(description = "消息内容")
    private String content;

    @Schema(description = "最新一条消息发送时间，单位毫秒")
    private Long sendTime;

    @Schema(description = "成员角色，1：管理员；2：普通成员;99：系统机器人")
    private Integer role;

    @Schema(description = "消息类型，1文字 2图片 3语音 4系统消息;99:自定义表情")
    private Integer messageType;

    @Schema(description = "图片消息时候图片的宽度")
    private Integer width;

    @Schema(description = "图片消息时图片的高度")
    private Integer high;

    @Schema(description = "引用相关信息")
    private GroupQuoteRequest quote;

}
