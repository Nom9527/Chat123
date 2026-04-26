package com.fw.biz.system.config;

import cn.hutool.core.map.MapUtil;
import com.fw.framework.common.enums.AppType;
import com.fw.framework.common.exception.ErrorCode;
import com.fw.framework.common.exception.ExceptionTool;
import com.fw.framework.common.util.CollectionUtils;
import com.fw.framework.common.util.ReqUtils;

import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * 三方appId的配置，默认为所有appId不相同
 *
 * @Author jiangshijian
 * @Date 2024/3/5
 */

public class AppIdConfigUtil {
    //key为appId
    private static Map<String, AppIdConfig.AppConfig> appIdConfigs = new ConcurrentHashMap<>();
    private static Map<String, Map<AppType, AppIdConfig.AppConfig>> appNameConfigs = new ConcurrentHashMap<>();

    public static void setConfigs(List<AppIdConfig.AppConfig> configs) {
        if (CollectionUtils.isNotEmpty(configs)) {
            AppIdConfigUtil.appIdConfigs = configs.stream().collect(Collectors.toMap(AppIdConfig.AppConfig::getAppId, Function.identity()));
            AppIdConfigUtil.appNameConfigs = configs.stream()
                    .collect(Collectors.groupingBy(
                            AppIdConfig.AppConfig::getAppName,
                            Collectors.toMap(appConfig -> {
                                        AppType appType = AppType.getByValue(appConfig.getAppType());
                                        ExceptionTool.assertNotNull(appType, ErrorCode.BUSINESS_ERROR, "不支持的appType:" + appConfig.getAppType());
                                        return appType;
                                    },
                                    appConfig -> appConfig)
                    ));
        }
    }

    /**
     * 根据appName获取配置-配置了多个appName时使用
     *
     * @param appName
     * @author Jiangshijian
     * @date 2024/3/7
     */
    public static AppIdConfig.AppConfig getByAppName(String appName) {
        AppType appType = ReqUtils.getAppType();
        Map<AppType, AppIdConfig.AppConfig> appNameConfig = appNameConfigs.get(appName);
        ExceptionTool.assertNotNull(appNameConfig, ErrorCode.BUSINESS_ERROR, "appName:" + appName + ",未配置appId");
        AppIdConfig.AppConfig config = appNameConfig.get(appType);
        ExceptionTool.assertNotNull(config, ErrorCode.BUSINESS_ERROR, "appName:" + appName + ",未配置appId");
        return config;
    }

    /**
     * 根据appType获取配置，单个appName时可以使用这种方式
     *
     * @param
     * @author Jiangshijian
     * @date 2024/3/7
     */
    public static AppIdConfig.AppConfig getByAppType() {
        AppType appType = ReqUtils.getAppType();
        Map<AppType, AppIdConfig.AppConfig> appNameConfig = appNameConfigs.values().stream().findFirst().orElse(null);
        ExceptionTool.assertNotNull(appNameConfig, ErrorCode.BUSINESS_ERROR, "未配置appId");
        AppIdConfig.AppConfig config = appNameConfig.get(appType);
        ExceptionTool.assertNotNull(config, ErrorCode.BUSINESS_ERROR, "未配置appId");
        return config;
    }

    /**
     * 根据appId获取配置
     *
     * @param appId
     * @author Jiangshijian
     * @date 2024/3/7
     */
    public static AppIdConfig.AppConfig get(String appId) {
        AppIdConfig.AppConfig config = appIdConfigs.get(appId);
        ExceptionTool.assertNotNull(config, ErrorCode.BUSINESS_ERROR, "[" + appId + "]未配置！");
        return config;
    }

    /**
     * 获取第一个配置
     *
     * @author Jiangshijian
     * @date 2024/3/7
     */
    public static AppIdConfig.AppConfig get() {
        ExceptionTool.assertTrue(MapUtil.isNotEmpty(appIdConfigs), ErrorCode.BUSINESS_ERROR, "未配置appId！");
        return appIdConfigs.values().stream().findFirst().orElse(null);
    }

    public static String getSecret(String appId) {
        AppIdConfig.AppConfig config = appIdConfigs.get(appId);
        ExceptionTool.assertNotNull(config, ErrorCode.BUSINESS_ERROR, "[" + appId + "]未配置！");
        return config.getSecret();
    }

    public static String getSecret() {
        ExceptionTool.assertTrue(MapUtil.isNotEmpty(appIdConfigs), ErrorCode.BUSINESS_ERROR, "未配置appId！");
        return Objects.requireNonNull(appIdConfigs.values().stream().findFirst().orElse(null)).getSecret();
    }
}
