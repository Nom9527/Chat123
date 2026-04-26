package com.fw.biz.system.enums;

import java.util.Objects;

public enum AppName {
    framework("framework", 1),
    ;

    String key;
    Integer value;

    AppName(String key, Integer value) {
        this.key = key;
        this.value = value;
    }

    public String getKey() {
        return key;
    }

    public void setKey(String key) {
        this.key = key;
    }

    public Integer getValue() {
        return value;
    }

    public void setValue(Integer value) {
        this.value = value;
    }

    public static AppName getByKey(String key) {
        for (AppName e : values()) {
            if (Objects.equals(e.getKey(), key)) {
                return e;
            }
        }
        return null;
    }

    public static AppName getByValue(Integer value) {
        for (AppName e : values()) {
            if (Objects.equals(e.getValue(), value)) {
                return e;
            }
        }
        return null;
    }
}
