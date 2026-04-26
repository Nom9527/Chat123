package com.fw.admin.user.request;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
@Schema(name = "群聊消息引用消息体")
public class GroupQuoteRequest {

    @Data
    public static class TextMsgBody{
        @Schema(description = "消息内容")
        private String content;
    }

    @Data
    public static class ImageMsgBody{
        @Schema(description = "图片消息时候图片的宽度")
        private Integer width;

        @Schema(description = "图片消息时图片的高度")
        private Integer high;

        @Schema(description = "图片或语音消息 url")
        private String url;

        @Schema(description = "消息内容")
        private String content;
    }


    @Data
    public static class EmotionMsgBody extends ImageMsgBody{
        @Schema(description = "表情ID")
        private Long memeId;
    }

    @Schema(description = "引用的消息id")
    private Long msgId;

    @Schema(description = "引用的消息状态 1 正常 2 撤回")
    private Integer status;

    @Schema(description = "消息发送人id")
    private Long fromUserId;

    @Schema(description = "消息发送人昵称")
    private String fromName;

    @Schema(description = "消息类型， 1文字 2图片 3语音 4系统消息")
    private Integer type;

    @Schema(description = "消息体")
    private Object body;
}
