package com.fw.biz.chat.service;


public interface MQService {
  
  void produceAdminPush(Integer type);

  void produceChatGroupMsg(String content);

  void produceChatUserMsg(String content);

  void produceChatGroupDeleteMsg(String content);

}