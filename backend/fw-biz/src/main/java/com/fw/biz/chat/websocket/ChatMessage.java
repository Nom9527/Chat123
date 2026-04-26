package com.fw.biz.chat.websocket;


import lombok.Data;

@Data
public class ChatMessage<T> {

    /**
     * 值：dispatch、business_data
     */
    private String code = "business_data";

    //msg
    private String msg = "success";

    //心跳包
    private Long serialNumber;

    //时间戳
    private Long timestamp;

    //消息类型 unread_message-未读通知消息
    private String type;

    //数据类型
    private T data;

}
