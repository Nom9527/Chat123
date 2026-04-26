package com.fw.biz.system.service;

import com.fw.biz.system.entity.SysLogBiz;
import com.github.yulichang.base.MPJBaseService;

import java.util.Date;

/**
 * <p>
 * 操作日志记录 服务类
 * </p>
 *
 * @author Jiangshijian
 * @since 2024-01-16
 */
public interface SysLogBizService extends MPJBaseService<SysLogBiz> {
    /**
     * api日志
     *
     * @param userId
     * @param useName
     * @param ip
     * @param requestMethod
     * @param msg
     * @param status
     * @param time
     * @param url
     * @param req
     * @param res
     * @author Jiangshijian
     * @date 2023-12-28
     */
    void log(Long userId,
             String useName,
             String ip,
             String requestMethod,
             String msg,
             Integer status,
             Date time,
             String url,
             String req,
             String res,
             long costTime);
}
