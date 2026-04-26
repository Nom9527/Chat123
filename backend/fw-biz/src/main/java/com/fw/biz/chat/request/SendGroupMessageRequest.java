package com.fw.biz.chat.request;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
@Schema(name = "发送群聊消息请求参数")
public class SendGroupMessageRequest {

    @Schema(description = "群Id，必传")
    private Long groupId;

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

    @Schema(description = "类型 1英语 2中文 3日语 4葡萄牙语 5法语 6德语 7俄语 8韩语")
    private Integer groupType;

}
