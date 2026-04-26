package com.fw.admin.system.service.impl;

import com.fw.admin.system.dao.SysLogAdminMapper;
import com.fw.admin.system.entity.SysLogAdmin;
import com.fw.admin.system.service.SysLogAdminService;
import com.github.yulichang.base.MPJBaseServiceImpl;
import org.springframework.stereotype.Service;

import java.util.Date;

/**
 * <p>
 * 操作日志记录 服务实现类
 * </p>
 *
 * @author Jiangshijian
 * @since 2023-12-28
 */
@Service
public class SysLogAdminServiceImpl extends MPJBaseServiceImpl<SysLogAdminMapper, SysLogAdmin> implements SysLogAdminService {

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
        SysLogAdmin logger = new SysLogAdmin();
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
