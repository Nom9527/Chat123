package com.fw.biz.system.controller;

import com.fw.biz.system.request.BizSmsCodeRequest;
import com.fw.biz.system.response.BizSmsCodeResponse;
import com.fw.biz.system.service.BizCommonService;
import com.fw.framework.common.exception.ErrorCode;
import com.fw.framework.common.exception.ExceptionTool;
import com.fw.framework.common.util.ReqUtils;
import com.fw.framework.common.web.AbstractController;
import com.fw.framework.common.web.Response;
import com.fw.framework.oss.core.response.StsTokenResponse;
import com.fw.framework.oss.core.util.OssUtil;
import com.fw.framework.security.core.util.SecurityUtils;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.enums.ParameterIn;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.annotation.security.PermitAll;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * @Author jiangshijian
 * @Date 2024/3/6
 */
@RestController
@RequestMapping("/common")
@Tag(name = "公共接口")
public class BizCommonController extends AbstractController {

    @Resource
    BizCommonService bizCommonService;

//    @GetMapping(value = "captcha/{uuid}", produces = "application/octet-stream")
//    @Operation(summary = "获取图形验证码")
//    @Parameter(in = ParameterIn.PATH, name = "uuid", required = true, schema = @Schema(type = "string"))
//    public void captcha(HttpServletResponse response, @PathVariable("uuid") String uuid) {
//        ExceptionTool.assertNotBlank(uuid, ErrorCode.BUSINESS_ERROR, "uuid不能为空");
//        //生成验证码
//        bizCommonService.createImageCaptcha(response, uuid);
//    }

//    @Operation(summary = "获取sts的Token")
//    @GetMapping("getToken")
//    public Response<StsTokenResponse> getToken() {
//        return success(OssUtil.getOssService().sts(ReqUtils.getAppName(), SecurityUtils.getLoginUserId()));
//    }

    @PermitAll
    @GetMapping("smsCode")
    @Operation(summary = "获取短信验证码")
    public Response<BizSmsCodeResponse> sendSmsCaptcha(BizSmsCodeRequest request) {
        return success(bizCommonService.sendSmsCaptcha(request));
    }
}
