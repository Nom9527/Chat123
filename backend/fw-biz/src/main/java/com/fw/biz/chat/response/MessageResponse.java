package com.fw.biz.chat.response;

import com.baomidou.mybatisplus.annotation.TableField;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;


/**
 * @author allen
 **/
@Data
@Schema(name = "群聊消息返回信息")
public class MessageResponse {

    @Schema(description = "消息ID")
    private Long msgId;

    @Schema(description = "消息发送人ID")
    private Long fromUserId;

    @Schema(description = "消息发送人-账户")
    private String fromUserName;

    @Schema(description = "消息发送人昵称")
    private String fromUserNickName;

    @Schema(description = "消息发送人头像")
    private String fromUserPhoto;

    @Schema(description = "接收人id")
    private Long toUserId;

    @Schema(description = "接收人用户名")
    private String toUserName;

    @Schema(description = "接收人昵称")
    private String toNickname;

    @Schema(description = "接收人头像")
    private String toUserPhoto;

    @Schema(description = "消息内容")
    private String content;

    @Schema(description = "发送时间，单位毫秒")
    private Long sendTime;

    @Schema(description = "成员角色，1：管理员；2：普通成员;3:客服 99：系统机器人")
    private Integer role;

    @Schema(description = "系统消息类型 0-非系统消息 1-提现 2-充值 3-红包消息")
    private Integer sysInfoType;

    @Schema(description = "消息类型，1文字 2图片 3语音 4系统消息 5红包消息 6-客服消息;99:自定义表情")
    private Integer messageType;

    @Schema(description = "图片消息时候图片的宽度")
    private Integer width;

    @Schema(description = "图片消息时图片的高度")
    private Integer high;

    @Schema(description = "引用相关信息")
    private GroupQuoteResponse quote;

}
