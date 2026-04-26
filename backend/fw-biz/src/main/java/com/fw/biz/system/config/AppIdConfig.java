package com.fw.biz.system.config;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * @Author jiangshijian
 * @Date 2024/3/6
 */
@ConfigurationProperties(prefix = "third")
@Component
@Slf4j
public class AppIdConfig {

    List<AppConfig> apps;

    @Data
    @AllArgsConstructor
    @NoArgsConstructor
    public static class AppConfig {
        private String appId;

        private String secret;

        /**
         * 应用标识，用于openUser中区分是哪个应用的授权用户
         */
        private String appName;
        /**
         * 客户端类型枚举
         */
        private String appType;
    }

    public void setApps(List<AppConfig> apps) {
        AppIdConfigUtil.setConfigs(apps);
        this.apps = apps;
    }
}
