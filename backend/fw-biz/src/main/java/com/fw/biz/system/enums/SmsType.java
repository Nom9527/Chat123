package com.fw.biz.system.enums;

public enum SmsType {
    register("register", 60, 300),//注册
    reset_password("reset_password", 60, 300),//重置密码
    destroy("destroy", 60, 300),//注销账号
    login("login", 60, 300)//登录
    ;
    //如果配置了短信模板，则需要和短信模板的templateName一致
    final String code;
    final int interval;
    final int expire;

    public String getCode() {
        return code;
    }

    public int getInterval() {
        return interval;
    }

    public int getExpire() {
        return expire;
    }

    SmsType(String code, int interval, int expire) {
        this.code = code;
        this.interval = interval;
        this.expire = expire;
    }
}
