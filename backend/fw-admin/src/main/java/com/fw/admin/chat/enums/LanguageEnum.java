package com.fw.admin.chat.enums;

/**
 * @Author: jhd
 * @CreateTime: 2023-12-25
 * @Version: 1.0
 */
public enum LanguageEnum {
    ENGLISH(1, "英文"),
    CHINESE(2, "中文"),
    JAPANESE(3, "日语"),
    PORTUGUESE(4, "葡萄牙语"),
    FRENCH(5, "法语"),
    GERMAN(6, "德语"),
    RUSSIAN(7, "俄语"),
    KOREAN(8, "韩语");

    private final int value;
    private final String label;

    LanguageEnum(int value, String label) {
        this.value = value;
        this.label = label;
    }

    public int getValue() {
        return value;
    }

    public String getLabel() {
        return label;
    }
    // 静态方法，通过值获取对应的语言标签
    public static String getLabelByValue(int value) {
        for (LanguageEnum language : values()) {
            if (language.getValue() == value) {
                return language.getLabel();
            }
        }
        return null; // 或者抛出异常，表示未找到匹配的语言
    }

    public static int getValueByName(String name){
        for (LanguageEnum language : values()) {
            if (name.equals(language.getLabel())) {
                return language.getValue();
            }
        }
        return 0; // 或者抛出异常，表示未找到匹配的语言
    }

    // You can also override toString() if you want a custom string representation.
    @Override
    public String toString() {
        return label;
    }
}
