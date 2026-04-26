package com.fw.admin.system.service.impl;

import com.fw.admin.system.dao.SysLogAdminLoginMapper;
import com.fw.admin.system.entity.SysLogAdminLogin;
import com.fw.admin.system.service.SysLogAdminLoginService;
import com.github.yulichang.base.MPJBaseServiceImpl;
import org.springframework.stereotype.Service;

import java.util.Date;

/**
 * <p>
 * 系统访问记录 服务实现类
 * </p>
 *
 * @author Jiangshijian
 * @since 2023-12-28
 */
@Service
public class SysLogAdminLoginServiceImpl extends MPJBaseServiceImpl<SysLogAdminLoginMapper, SysLogAdminLogin> implements SysLogAdminLoginService {
    @Override
    public void log(String userName, String ipaddr, String browser, String os, Integer status, String msg) {
        SysLogAdminLogin logLogin = new SysLogAdminLogin();
        logLogin.setUserName(userName);
        logLogin.setIpaddr(ipaddr);
        logLogin.setBrowser(browser);
        logLogin.setOs(os);
        logLogin.setMsg(msg);
        logLogin.setStatus(status);
        logLogin.setLoginTime(new Date());
        baseMapper.insert(logLogin);
    }
}
