package com.fw.admin.system.api;

import com.fw.admin.api.service.AdminLogApiService;
import com.fw.admin.system.service.SysLogAdminLoginService;
import com.fw.admin.system.service.SysLogAdminService;
import org.springframework.stereotype.Service;

import jakarta.annotation.Resource;
import java.util.Date;

/**
 * @Author jiangshijian
 * @Date 2023/12/30
 */
@Service
public class AdminLogApiServiceImpl implements AdminLogApiService {
    @Resource
    SysLogAdminService sysLogAdminService;

    @Resource
    SysLogAdminLoginService sysLogAdminLoginService;

    @Override
    public void adminApi(Long userId, String useName, String ip, String requestMethod, String msg, Integer status, Date time, String url, String req, String res, long costTime) {
        sysLogAdminService.log(userId, null, ip, requestMethod, msg, status, time, url, req, res, costTime);
    }

    @Override
    public void adminLogin(String userName, String ip, String browser, String os, Integer status, String msg) {
        sysLogAdminLoginService.log(userName, ip, browser, os, status, msg);
    }
}
