package com.fw.biz.chat.service.impl;

import com.alibaba.fastjson2.JSON;
import com.alibaba.fastjson2.JSONObject;
import com.fw.biz.chat.service.MQService;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;

@Slf4j
@Service
public class MQServiceImpl implements MQService {

    private static final String MESSAGE_KEY = "message:queue";

    @Resource
    private StringRedisTemplate stringRedisTemplate;

    @Override
    public void produceAdminPush(Integer type) {
        JSONObject jsonObject = new JSONObject();
        jsonObject.put("type", type);
        stringRedisTemplate.convertAndSend("adminPush", JSON.toJSONString(jsonObject));
        log.info("消息发送完成...");
    }

    @Override
    public void produceChatGroupMsg(String content) {
        stringRedisTemplate.convertAndSend("chatGroup", content);
        log.info("聊天室消息发送完成...");
    }

    @Override
    public void produceChatUserMsg(String content) {
        stringRedisTemplate.convertAndSend("userChat", content);
        log.info("单聊消息发送完成...");
    }

    @Override
    public void produceChatGroupDeleteMsg(String content) {
        stringRedisTemplate.convertAndSend("chatGroupDelete", content);
        log.info("删除聊天室...");
    }

}