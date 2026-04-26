package com.fw.biz.system.service.impl;

import com.fw.biz.system.dao.SysLogBizMapper;
import com.fw.biz.system.entity.SysLogBiz;
import com.fw.biz.system.service.SysLogBizService;
import com.github.yulichang.base.MPJBaseServiceImpl;
import org.springframework.stereotype.Service;

import java.util.Date;

/**
 * <p>
 * 操作日志记录 服务实现类
 * </p>
 *
 * @author Jiangshijian
 * @since 2024-01-16
 */
@Service
public class SysLogBizServiceImpl extends MPJBaseServiceImpl<SysLogBizMapper, SysLogBiz> implements SysLogBizService {
    @Override
    public void log(Long userId,
                    String useName,
                    String ip,
                    String requestMethod,
                    String msg,
                    Integer status,
                    Date time,
                    String url,
                    String req,
                    String res,
                    long costTime) {
        SysLogBiz logger = new SysLogBiz();
        logger.setOperUserId(userId);
        logger.setOperName(useName);
        logger.setOperIp(ip);
        logger.setErrorMsg(msg);
        logger.setStatus(status);
        logger.setOperTime(time);
        logger.setOperUrl(url);
        logger.setOperParam(req);
        logger.setJsonResult(res);
        logger.setRequestMethod(requestMethod);
        logger.setCostTime(costTime);
        baseMapper.insert(logger);
    }
}
