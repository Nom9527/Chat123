package com.fw.biz.chat.listener;

import com.alibaba.fastjson2.JSON;
import com.alibaba.fastjson2.JSONObject;
import com.fw.biz.chat.websocket.ChatMessage;
import com.fw.biz.chat.websocket.WebSocketServer;
import jakarta.annotation.Resource;
import lombok.SneakyThrows;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.redis.connection.Message;
import org.springframework.data.redis.connection.MessageListener;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Component;

import java.util.Map;

/**
 * @Author: jhd
 * @CreateTime: 2023-08-11
 * @Version: 1.0
 */
@Slf4j
@Component
public class ReceiveListener implements MessageListener {

    @Resource
    private StringRedisTemplate stringRedisTemplate;

    @SneakyThrows
    @Override
    public void onMessage(Message message, byte[] pattern) {
        log.info("接收的消息:{}", message.toString());
        JSONObject parseObject = JSONObject.parseObject(message.toString());
        String topic = stringRedisTemplate.getStringSerializer().deserialize(message.getChannel());
        log.info("channel:{}", topic);
        if (topic.equals("chatGroup")) {
            ChatMessage<Map> msg = new ChatMessage<>();
            msg.setCode("business_data");
            msg.setType("chat_group_message");
            msg.setData(parseObject);
            msg.setSerialNumber(System.currentTimeMillis());
            msg.setTimestamp(System.currentTimeMillis());
            WebSocketServer.broadcast(JSON.toJSONString(msg));
        } else if (topic.equals("chatGroupDelete")) {
            ChatMessage<Map> msg = new ChatMessage<>();
            msg.setCode("business_data");
            msg.setType("chat_group_message_delete");
            msg.setData(parseObject);
            msg.setSerialNumber(System.currentTimeMillis());
            msg.setTimestamp(System.currentTimeMillis());
            WebSocketServer.broadcast(JSON.toJSONString(msg));
        } else if (topic.equals("userChat")) {
            ChatMessage<Map> msg = new ChatMessage<>();
            msg.setCode("business_data");
            msg.setType("user_chat_message");
            msg.setData(parseObject);
            msg.setSerialNumber(System.currentTimeMillis());
            msg.setTimestamp(System.currentTimeMillis());
            WebSocketServer.broadcast(JSON.toJSONString(msg));
        } else {
            log.info("错误 topic:{}", topic);
        }
    }
}
