package com.fw.admin.system.config;

import lombok.Data;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

/**
 * @Author jiangshijian
 * @Date 2024/1/1
 */
@Data
@Component
public class AdminSystemConfig {

    @Value("${spring.profiles.active:test}")
    String env;

    /**
     * token过期时间，单位分
     */
    public int token_expires = 720;

    public boolean isProd() {
        return StringUtils.equals(env, "prod");
    }
}
