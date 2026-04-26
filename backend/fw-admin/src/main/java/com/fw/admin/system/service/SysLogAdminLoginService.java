package com.fw.admin.system.service;

import com.fw.admin.system.entity.SysLogAdminLogin;
import com.github.yulichang.base.MPJBaseService;

/**
 * <p>
 * 系统访问记录 服务类
 * </p>
 *
 * @author Jiangshijian
 * @since 2023-12-28
 */
public interface SysLogAdminLoginService extends MPJBaseService<SysLogAdminLogin> {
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
