package com.fw.biz.system.api;

import com.fw.biz.api.service.BizLogApiService;
import com.fw.biz.system.service.SysLogBizLoginService;
import com.fw.biz.system.service.SysLogBizService;
import org.springframework.stereotype.Service;

import jakarta.annotation.Resource;
import java.util.Date;

/**
 * @Author jiangshijian
 * @Date 2023/12/30
 */
@Service
public class BizLogApiServiceImpl implements BizLogApiService {
    @Resource
    SysLogBizService sysLogBizService;

    @Resource
    SysLogBizLoginService sysLogBizLoginService;

    @Override
    public void bizApi(Long userId, String useName, String ip, String requestMethod, String msg, Integer status, Date time, String url, String req, String res, long costTime) {
        sysLogBizService.log(userId, null, ip, requestMethod, msg, status, time, url, req, res, costTime);
    }

    @Override
    public void bizLogin(String userName, String ip, String browser, String os, Integer status, String msg) {
        sysLogBizLoginService.log(userName, ip, browser, os, status, msg);
    }
}
