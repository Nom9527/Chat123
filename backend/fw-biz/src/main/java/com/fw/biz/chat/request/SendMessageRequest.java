package com.fw.biz.chat.request;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
@Schema(name = "发送单聊消息请求参数")
public class SendMessageRequest {

    @Schema(description = "客服Id，必传")
    private Long csId;

    @Schema(description = "接收人用户id,必传")
    private Long toUserId;

    @Schema(description = "消息内容")
    private String content;

    @Schema(description = "消息类型，1文字 2图片 3语音 4系统消息 99:自定义表情")
    private Integer messageType;

    @Schema(description = "图片消息时候图片的宽度")
    private Integer width;

    @Schema(description = "图片消息时图片的高度")
    private Integer high;

    @Schema(description = "图片或语音消息 url")
    private String url;

    @Schema(description = "表情ID")
    private Long memeId;

    @Schema(description = "回复的内容id")
    private Long recoverId;

}
