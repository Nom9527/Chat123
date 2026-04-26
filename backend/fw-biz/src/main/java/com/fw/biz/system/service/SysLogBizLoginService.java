package com.fw.biz.system.service;

import com.fw.biz.system.entity.SysLogBizLogin;
import com.github.yulichang.base.MPJBaseService;

/**
 * <p>
 * 系统访问记录 服务类
 * </p>
 *
 * @author Jiangshijian
 * @since 2024-01-16
 */
public interface SysLogBizLoginService extends MPJBaseService<SysLogBizLogin> {

    /**
     * 登录日志
     *
     * @param userName
     * @param ip
     * @param browser
     * @param os
     * @param status
     * @param msg
     * @author Jiangshijian
     * @date 2023/10/15
     */
    void log(String userName, String ip, String browser, String os, Integer status, String msg);
}
