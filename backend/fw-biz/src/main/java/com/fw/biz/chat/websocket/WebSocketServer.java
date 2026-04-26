package com.fw.biz.chat.websocket;

import com.alibaba.fastjson2.JSON;
import com.alibaba.fastjson2.JSONObject;
import com.fw.biz.system.service.BizUserInfoService;
import jakarta.annotation.security.PermitAll;
import jakarta.websocket.*;
import jakarta.websocket.server.PathParam;
import jakarta.websocket.server.ServerEndpoint;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

@PermitAll
@Slf4j
@ServerEndpoint("/api/websocket/{userId}")
@Component
public class WebSocketServer {

    private static BizUserInfoService bizUserInfoService;

    @Autowired
    public void settUserService(BizUserInfoService bizUserInfoService) {
        WebSocketServer.bizUserInfoService = bizUserInfoService;
    }

    //静态变量，用来记录当前在线连接数。应该把它设计成线程安全的。
    private static AtomicInteger onlineNum = new AtomicInteger();

    //concurrent包的线程安全Set，用来存放每个客户端对应的WebSocketServer对象。
    private static ConcurrentHashMap<String, Session> sessionPools = new ConcurrentHashMap<>();

    //发送消息
    public static void sendMessage(Session session, String message) throws IOException {
        if (session != null && session.isOpen()) {
            synchronized (session) {
                log.info("发送数据：" + message);
                session.getBasicRemote().sendText(message);
            }
        }
    }

    // 群发消息
    public static void broadcast(String message) throws IOException {
        for (Session session : sessionPools.values()) {
            sendMessage(session, message);
        }
    }

    //建立连接成功调用
    @OnOpen
    public void onOpen(Session session, @PathParam(value = "userId") String userId) throws IOException {
        sessionPools.put(userId, session);
        addOnlineCount();
        log.info(userId + "加入webSocket！当前人数为" + onlineNum);


        ChatMessage<Integer> chatMessage = new ChatMessage<>();
        chatMessage.setCode("dispatch");
        chatMessage.setTimestamp(System.currentTimeMillis());
        chatMessage.setSerialNumber(session.getMaxIdleTimeout());
        session.getBasicRemote().sendText(JSON.toJSONString(chatMessage));

//        Message<Map> msg = new Message<>();
//        msg.setCode("business_data");
//        msg.setType("unread_message");
//        BizUserInfo user = bizUserInfoService.getByUserId(Long.parseLong(userId));
//        Long number = tSendMsgService.unreadNum(user);
//        Long number1 = chatTitleService.getAwaitJoin(Long.parseLong(userId));
//        Integer num = number == null ? 0 : number.intValue();
//        Integer num1 = number1 == null ? 0 : number1.intValue();
//        Map<String, Object> map = new HashMap<>();
//        map.put("siNum", num + num1);
//        msg.setData(map);
//        msg.setSerialNumber(session.getMaxIdleTimeout() + 1);
//        msg.setTimestamp(System.currentTimeMillis());
//        session.getBasicRemote().sendText(JSON.toJSONString(msg));
    }

    //关闭连接时调用
    @OnClose
    public void onClose(@PathParam(value = "userId") String userId) {
        sessionPools.remove(userId);
        subOnlineCount();
        log.info(userId + "断开webSocket连接！当前人数为" + onlineNum);
    }

    @OnMessage
    public void onMessage(String message, @PathParam(value = "userId") String userId) throws IOException {
        log.info("【WebSocket消息】收到客户端发来的消息:{}", message);
        JSONObject parseObject = JSONObject.parseObject(message);
        String code = parseObject.getString("code");
        Session session = sessionPools.get(userId);
        if (StringUtils.isNotBlank(code) && session != null && session.isOpen()) {
            if (code.equals("heartbeat")) {
                Long serialNumber = parseObject.getJSONObject("data").getLong("serialNumber");
                ChatMessage<Integer> msg = new ChatMessage<>();
                msg.setCode("heartbeat_ack");
                msg.setSerialNumber(serialNumber + 1);
                msg.setTimestamp(System.currentTimeMillis());
                session.getBasicRemote().sendText(JSON.toJSONString(msg));
            }
        }
    }

    //错误时调用
    @OnError
    public void onError(Session session, Throwable throwable) {
        log.error("发生错误");
        throwable.printStackTrace();
    }

    public static void addOnlineCount() {
        onlineNum.incrementAndGet();
    }

    public static void subOnlineCount() {
        onlineNum.decrementAndGet();
    }

    public static AtomicInteger getOnlineNumber() {
        return onlineNum;
    }

    public static ConcurrentHashMap<String, Session> getSessionPools() {
        return sessionPools;
    }
}
