package com.fw.biz.system.service.impl;

import cn.hutool.cache.impl.TimedCache;
import cn.hutool.captcha.CaptchaUtil;
import cn.hutool.captcha.LineCaptcha;
import cn.hutool.core.util.RandomUtil;
import cn.hutool.json.JSONObject;
import cn.hutool.json.JSONUtil;
import com.fw.biz.system.config.BizSystemConfig;
import com.fw.biz.system.entity.BizUserInfo;
import com.fw.biz.system.enums.SmsType;
import com.fw.biz.system.request.BizSmsCodeRequest;
import com.fw.biz.system.response.BizSmsCodeResponse;
import com.fw.biz.system.service.BizCommonService;
import com.fw.biz.system.service.BizPhoneBlacklistService;
import com.fw.biz.system.service.BizUserInfoService;
import com.fw.biz.system.utils.SmsUtil;
import com.fw.framework.common.exception.ErrorCode;
import com.fw.framework.common.exception.ExceptionTool;
import com.fw.framework.redis.core.RedisKeys;
import com.fw.framework.redis.core.RedisUtil;
import com.fw.framework.sms.core.ali.AliSmsBody;
import com.fw.framework.sms.core.ali.AliSmsUtil;
import com.fw.framework.sms.core.tencent.TencentSmsBody;
import com.fw.framework.sms.core.tencent.TencentSmsUtil;
import lombok.SneakyThrows;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Service;

import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletResponse;

/**
 * @Author jiangshijian
 * @Date 2024/4/8
 */
@Service
@Slf4j
public class BizCommonServiceImpl implements BizCommonService {
    //5分钟过期
    TimedCache<String, String> captcha = new TimedCache<>(300000);

    @Resource
    BizPhoneBlacklistService bizPhoneBlacklistService;

    @Resource
    @Lazy
    BizUserInfoService bizUserInfoService;

    @Resource
    BizSystemConfig config;

    static String smsInterval = "sms:interval";
    static String smsCode = "sms:code";

    @Value("${spring.profiles.active}")
    private String env;

    @Value("${sms.dxb.username}")
    private String smsDxbUsername;

    @Value("${sms.dxb.password}")
    private String smsDxbPassword;

    @Value("${sms.dxb.httpsUrl}")
    private String smsDxbUrl;

    @Override
    @SneakyThrows
    public void createImageCaptcha(HttpServletResponse response, String uuid) {
        response.setContentType("image/gif");
        response.setHeader("Pragma", "No-cache");
        response.setHeader("Cache-Control", "no-cache");
        response.setDateHeader("Expires", 0);

        //生成验证码
        LineCaptcha lineCaptcha = CaptchaUtil.createLineCaptcha(150, 40, 4, 0);
        lineCaptcha.createCode();
        lineCaptcha.write(response.getOutputStream());
        captcha.put(uuid, lineCaptcha.getCode().toLowerCase());
    }

    @Override
    public boolean checkImageCaptcha(String uuid, String code) {
        code = code.toLowerCase();
        log.info(JSONUtil.toJsonStr(captcha));
        String serverCode = captcha.get(uuid, false);
        ExceptionTool.assertNotNull(serverCode, ErrorCode.LOGIN_ERROR, "验证码已过期");
        ExceptionTool.assertTrue(code.equals(serverCode), ErrorCode.LOGIN_ERROR, "验证码错误");
        captcha.remove(uuid);
        return true;
    }

    @Override
    public BizSmsCodeResponse sendSmsCaptcha(BizSmsCodeRequest request) {
        // 校验图形验证码
//        if (StringUtils.isNotBlank(request.getUuid())) {
//            checkImageCaptcha(request.getUuid(), request.getCode());
//        }

        // 检查手机号是否在黑名单中
        ExceptionTool.assertTrue(bizPhoneBlacklistService.check(request.getPhone()),
                ErrorCode.BUSINESS_ERROR,
                "获取验证码失败");

        // 根据不同的短信类型进行处理
        switch (request.getSmsType()) {
            case register -> {
                // 注册类型，校验手机号是否为空，并且账号不存在
                ExceptionTool.assertNotBlank(request.getPhone(),
                        ErrorCode.BUSINESS_ERROR,
                        "请输入手机号码");
                ExceptionTool.assertNull(bizUserInfoService.getByPhone(request.getPhone()),
                        ErrorCode.BUSINESS_ERROR,
                        "账号已存在");
            }
            case reset_password -> {
                // 重置密码类型，校验手机号是否为空，并且账号存在
                ExceptionTool.assertNotBlank(request.getPhone(),
                        ErrorCode.BUSINESS_ERROR,
                        "请输入手机号码");
                ExceptionTool.assertNotNull(bizUserInfoService.getByPhone(request.getPhone()),
                        ErrorCode.BUSINESS_ERROR,
                        "账号不存在");
            }
            case destroy -> {
                // 销毁类型，校验账号是否存在，并将请求的手机号设置为账号的手机号
                BizUserInfo userInfo = bizUserInfoService.getByPhone(request.getPhone());
                ExceptionTool.assertNotNull(userInfo,
                        ErrorCode.BUSINESS_ERROR,
                        "账号不存在");
                request.setPhone(userInfo.getPhone());
            }
            case login -> {
                // 登录，校验账号是否存在，并将请求的手机号设置为账号的手机号
                BizUserInfo userInfo = bizUserInfoService.getByPhone(request.getPhone());
                ExceptionTool.assertNotNull(userInfo,
                        ErrorCode.BUSINESS_ERROR,
                        "账号不存在");
                request.setPhone(userInfo.getPhone());
            }
        }

        // 创建响应对象
        BizSmsCodeResponse response = new BizSmsCodeResponse();

        // 如果手机号不为空，发送短信验证码
        if (StringUtils.isNotBlank(request.getPhone())) {
            // 检查发送频率，并发送短信验证码
            String smsIntervalKey = RedisKeys.joinWithColon(smsInterval, request.getPhone());
            ExceptionTool.assertTrue(RedisUtil.setnx(smsIntervalKey, request.getPhone(), request.getSmsType().getInterval()),
                    ErrorCode.BUSINESS_ERROR,
                    "发送太频繁，请稍候再试");
            String code = "0000";
            if (env.equals("prod") || env.equals("test")) {
                code = RandomUtil.randomNumbers(4);
            }
            String content = "【chat】您的验证码是" + code + ",５分钟内有效。若非本人操作请忽略此消息。";
            SmsUtil.sendSms(smsDxbUsername, smsDxbPassword, request.getPhone(), content, smsDxbUrl);
//            JSONObject params = new JSONObject();
//            params.set("code", code);
//            AliSmsUtil.send(AliSmsBody.builder()
//                    .templateName(request.getSmsType().getCode())
//                    .phoneNumber(request.getPhone())
//                    .params(params)
//                    .build());

//            TencentSmsUtil.send(TencentSmsBody.builder()
//                    .templateName(request.getSmsType().getCode())
//                    .phoneNumber(request.getPhone())
//                    .param(code)
//                    .build());
            String smsCodeKey = RedisKeys.joinWithColon(smsCode, request.getSmsType().getCode(), request.getPhone());
            RedisUtil.set(smsCodeKey, code, request.getSmsType().getExpire());

            // 如果不是生产环境，将验证码添加到响应对象中
            if (!config.isProd()) {
                response.setCode(code);
            }
        }

        return response;
    }

    @Override
    public boolean checkSmsCaptcha(SmsType smsType, String phone, String code) {
        ExceptionTool.assertNotBlank(code, ErrorCode.BUSINESS_ERROR, "验证码不能为空");
        String smsCodeKey = RedisKeys.joinWithColon(smsCode, smsType.getCode(), phone);
        String codeServer = RedisUtil.get(smsCodeKey);
        ExceptionTool.assertNotBlank(codeServer, ErrorCode.BUSINESS_ERROR, "验证码已过期");
        ExceptionTool.assertTrue(StringUtils.equals(code, codeServer), ErrorCode.BUSINESS_ERROR, "验证码错误");
        RedisUtil.del(smsCodeKey);
        return true;
    }
}
