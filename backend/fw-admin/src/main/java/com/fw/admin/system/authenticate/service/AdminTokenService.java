package com.fw.admin.system.authenticate.service;

import com.fw.admin.system.entity.SysUser;
import com.fw.framework.security.core.reponse.AuthenticateResponse;

public interface AdminTokenService {

    /**
     * 创建token
     *
     * @param userId
     * @author Jiangshijian
     * @date 2023/12/30
     */
    AuthenticateResponse createToken(Long userId);

    /**
     * 创建token
     *
     * @param user
     * @author Jiangshijian
     * @date 2023/12/30
     */
    AuthenticateResponse createToken(SysUser user);

    /**
     * 移除token
     *
     * @param token
     * @author Jiangshijian
     * @date 2023/12/30
     */
    AuthenticateResponse removeToken(String token);

    /**
     * 检查token
     *
     * @param token
     * @author Jiangshijian
     * @date 2023/12/30
     */
    AuthenticateResponse checkToken(String token);

    /**
     * 根据userId删除token
     *
     * @param userId
     * @author Jiangshijian
     * @date 2023/12/30
     */
    AuthenticateResponse removeUserId(Long userId);

    /**
     * 根据userId检查token
     *
     * @param userId
     * @author Jiangshijian
     * @date 2023/12/30
     */
    AuthenticateResponse checkUserId(Long userId);

    /**
     * 根据userId刷新token
     *
     * @param userId
     * @author Jiangshijian
     * @date 2023/12/30
     */
    AuthenticateResponse refreshTokenByUserId(Long userId);

    /**
     * 刷新token
     *
     * @param token
     * @author Jiangshijian
     * @date 2023/12/30
     */
    AuthenticateResponse refreshToken(String token);
}
