package com.fw.biz.system.service;

import com.fw.biz.system.enums.SmsType;
import com.fw.biz.system.request.BizSmsCodeRequest;
import com.fw.biz.system.response.BizSmsCodeResponse;

import jakarta.servlet.http.HttpServletResponse;

public interface BizCommonService {
    /**
     * 生成图形验证码
     *
     * @param response HTTP响应对象
     * @param uuid     图形验证码的唯一标识符
     * @author Jiangshijian
     * @date 2024/3/15
     */
    void createImageCaptcha(HttpServletResponse response, String uuid);

    /**
     * 校验图形验证码
     *
     * @param uuid 图形验证码的唯一标识符
     * @param code 用户输入的验证码
     * @return 校验结果，true表示验证通过，false表示验证失败
     * @date 2024/3/15
     */
    boolean checkImageCaptcha(String uuid, String code);

    /**
     * 发送短信验证码
     *
     * @param request 短信验证码请求对象
     * @return 发送结果，包含响应信息的短信验证码响应对象
     * @date 2024/4/8
     */
    BizSmsCodeResponse sendSmsCaptcha(BizSmsCodeRequest request);

    /**
     * 校验短信验证码
     *
     * @param smsType 短信类型，例如注册、重置密码等
     * @param phone   手机号码
     * @param code    用户输入的短信验证码
     * @return 校验结果，true表示验证通过，false表示验证失败
     * @date 2024/4/8
     */
    boolean checkSmsCaptcha(SmsType smsType, String phone, String code);
}
