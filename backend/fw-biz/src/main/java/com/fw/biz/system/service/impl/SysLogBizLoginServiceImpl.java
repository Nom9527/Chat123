package com.fw.biz.system.service.impl;

import com.fw.biz.system.entity.SysLogBizLogin;
import com.fw.biz.system.dao.SysLogBizLoginMapper;
import com.fw.biz.system.service.SysLogBizLoginService;
import com.github.yulichang.base.MPJBaseServiceImpl;
import org.springframework.stereotype.Service;

import java.util.Date;

/**
 * <p>
 * 系统访问记录 服务实现类
 * </p>
 *
 * @author Jiangshijian
 * @since 2024-01-16
 */
@Service
public class SysLogBizLoginServiceImpl extends MPJBaseServiceImpl<SysLogBizLoginMapper, SysLogBizLogin> implements SysLogBizLoginService {
    @Override
    public void log(String userName, String ipaddr, String browser, String os, Integer status, String msg) {
        SysLogBizLogin logLogin = new SysLogBizLogin();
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
