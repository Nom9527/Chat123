package com.fw.admin.chat.service;


public interface MQService {
  
  void produceAdminPush(Integer type);

  void produceChatGroupMsg(String content);

  void produceChatGroupDeleteMsg(String content);

}