package com.fw.biz.system.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.lang.Validator;
import cn.hutool.core.util.PhoneUtil;
import cn.hutool.core.util.RandomUtil;
import cn.hutool.crypto.digest.BCrypt;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.fw.biz.chat.entity.BizChatRoomUser;
import com.fw.biz.chat.service.BizChatRoomUserService;
import com.fw.biz.dictionary.response.BizSysDictionaryResponse;
import com.fw.biz.dictionary.service.BizSysDictionaryService;
import com.fw.biz.system.dao.BizUserInfoMapper;
import com.fw.biz.system.entity.BizUserInfo;
import com.fw.biz.system.enums.SmsType;
import com.fw.biz.system.request.UserInfoRequest;
import com.fw.biz.system.request.UserPasswordChangeRequest;
import com.fw.biz.system.request.UserPasswordResetRequest;
import com.fw.biz.system.request.UserRegisterRequest;
import com.fw.biz.system.response.BizUserInfoResponse;
import com.fw.biz.system.service.BizCommonService;
import com.fw.biz.system.service.BizUserInfoService;
import com.fw.framework.common.enums.Status;
import com.fw.framework.common.exception.ErrorCode;
import com.fw.framework.common.exception.ExceptionTool;
import com.fw.framework.common.util.ReqUtils;
import com.fw.framework.oss.core.util.OssDirDef;
import com.fw.framework.oss.core.util.OssUtil;
import com.fw.framework.security.core.util.SecurityUtils;
import com.github.yulichang.base.MPJBaseServiceImpl;
import jakarta.annotation.Resource;
import org.apache.commons.lang3.StringUtils;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Arrays;
import java.util.Date;
import java.util.List;

/**
 * <p>
 * 用户基本信息 服务实现类
 * </p>
 *
 * @author Jiangshijian
 * @since 2024-03-06
 */
@Service
public class BizUserInfoServiceImpl extends MPJBaseServiceImpl<BizUserInfoMapper, BizUserInfo> implements BizUserInfoService {

    @Resource
    @Lazy
    BizCommonService bizCommonService;

    @Resource
    BizChatRoomUserService bizChatRoomUserService;

    @Resource
    private BizSysDictionaryService bizSysDictionaryService;

    @Override
    public BizUserInfo findByUserNo(String userNo) {
        LambdaQueryWrapper<BizUserInfo> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(BizUserInfo::getUserNo, userNo);
        return baseMapper.selectOne(queryWrapper);
    }

    @Override
    public void update(UserInfoRequest request) {
        Long userId = SecurityUtils.getLoginUserId();
        ExceptionTool.assertNotNull(userId, ErrorCode.BUSINESS_ERROR, "用户id不能为空");
        //检查手机号是否已存在
        if (StringUtils.isNotBlank(request.getPhone())) {
            ExceptionTool.assertTrue(PhoneUtil.isMobile(request.getPhone()), ErrorCode.PARAM_ERROR, "手机号格式错误");
            BizUserInfo old = baseMapper.selectOne(BizUserInfo::getPhone, request.getPhone());
            ExceptionTool.assertTrue(null == old || StringUtils.equals(old.getPhone(), request.getPhone()), ErrorCode.DATA_EXISTS, "手机号已存在");
        }

        //检查邮箱是否已存在
        if (StringUtils.isNotBlank(request.getEmail())) {
            ExceptionTool.assertTrue(Validator.isEmail(request.getEmail()), ErrorCode.PARAM_ERROR, "邮箱格式错误");
            BizUserInfo old = baseMapper.selectOne(BizUserInfo::getEmail, request.getEmail());
            ExceptionTool.assertTrue(null == old || StringUtils.equals(old.getEmail(), request.getEmail()), ErrorCode.DATA_EXISTS, "邮箱已存在");
        }
        BizUserInfo userInfo = BeanUtil.copyProperties(request, BizUserInfo.class, "birth");
        if (null != request.getAvatar()) {
//            String avatar = OssUtil.upload(request.getAvatar(), OssDirDef.avatar.getDir());
            userInfo.setPhoto(request.getAvatar());
        }
        if (null != request.getBirth()) {
            userInfo.setBirth(new Date(request.getBirth()));
        }
        userInfo.setId(userId);
        //更新用户信息主表
        userInfo.setUpdateTime(new Date());
        this.updateById(userInfo);
    }

    @Override
    public void changePassWord(UserPasswordChangeRequest request) {
        Long userId = SecurityUtils.getLoginUserId();
        ExceptionTool.assertNotNull(userId, ErrorCode.BUSINESS_ERROR, "用户id不能为空");
        BizUserInfo userInfo = baseMapper.selectById(userId);
        if (null != userInfo) {
            ExceptionTool.assertTrue(BCrypt.checkpw(request.getCurrentPassword(), userInfo.getPassword()), ErrorCode.LOGIN_PASSWORD_ERROR);
            BizUserInfo update = new BizUserInfo();
            update.setId(userId);
            update.setPassword(BCrypt.hashpw(request.getNewPassword(), userInfo.getSalt()));
            baseMapper.updateById(update);
        }
    }

    @Override
    public BizUserInfo getByUserId(long userId) {
        return baseMapper.selectOne(BizUserInfo::getId, userId, BizUserInfo::getStatus, Status.normal);
    }

    @Override
    public BizUserInfo getByPhone(String phone) {
        return baseMapper.selectOne(BizUserInfo::getPhone, phone, BizUserInfo::getStatus, Status.normal);
    }

    @Override
    public BizUserInfo getByUsername(String username) {
        return baseMapper.selectOne(BizUserInfo::getUserName, username, BizUserInfo::getStatus, Status.normal);
    }

    @Override
    public BizUserInfoResponse getCurrentUserInfo() {
        Long loginUserId = SecurityUtils.getLoginUserId();
        BizUserInfo bizUserInfo = baseMapper.selectById(loginUserId);
        BizUserInfoResponse bizUserInfoResponse = new BizUserInfoResponse();
        BeanUtil.copyProperties(bizUserInfo, bizUserInfoResponse);
        BizChatRoomUser roomUser = bizChatRoomUserService.findByUserId(loginUserId);
        bizUserInfoResponse.setRole((int) roomUser.getManage());
        bizUserInfoResponse.setNoSpeaking(StringUtils.isNotBlank(roomUser.getBlackListType()));
        bizUserInfoResponse.setForbiddenSpeech(roomUser.getForbiddenSpeech());
        bizUserInfoResponse.setClose(roomUser.getClose());
        bizUserInfoResponse.setDeleteChatRecord(roomUser.getDeleteChatRecord());

        BizSysDictionaryResponse dictionaryResponse = bizSysDictionaryService.getValue("cs", "username");
        String dicValue = dictionaryResponse.getDicValue();
        String[] split = dicValue.split(",");
        List<String> cs = Arrays.asList(split);
        bizUserInfoResponse.setIsCs(cs.contains(bizUserInfo.getPhone()));
        return bizUserInfoResponse;
    }

    @Override
    public void resetPassWord(UserPasswordResetRequest request) {
        ExceptionTool.assertNotBlank(request.getPhone(), ErrorCode.BUSINESS_ERROR, "请输入手机号码");
        ExceptionTool.assertTrue(bizCommonService.checkSmsCaptcha(SmsType.reset_password, request.getPhone(), request.getCode()), ErrorCode.BUSINESS_ERROR, "验证码错误");
        BizUserInfo userInfo = this.getByPhone(request.getPhone());
        ExceptionTool.assertNotNull(userInfo, ErrorCode.BUSINESS_ERROR, "账号不存在");
        BizUserInfo update = new BizUserInfo();
        update.setId(userInfo.getId());
        update.setPassword(BCrypt.hashpw(request.getNewPassword(), userInfo.getSalt()));
        baseMapper.updateById(update);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void register(UserRegisterRequest request) {
        Integer type = request.getType();
        BizUserInfo userInfo;
        if (type == 2) {
            ExceptionTool.assertNotBlank(request.getPhone(), ErrorCode.BUSINESS_ERROR, "请输入手机号码");
            ExceptionTool.assertTrue(bizCommonService.checkSmsCaptcha(SmsType.register, request.getPhone(), request.getCode()), ErrorCode.BUSINESS_ERROR, "验证码错误");
            userInfo = this.getByPhone(request.getPhone());
        } else {
            userInfo = this.getByUsername(request.getUsername());
        }
        ExceptionTool.assertNull(userInfo, ErrorCode.BUSINESS_ERROR, "账号已存在");
        userInfo = new BizUserInfo();
        if (StringUtils.isNotBlank(request.getInviteCode())) {
            BizUserInfo bizUserInfo = findByUserNo(request.getInviteCode());
            ExceptionTool.assertNotNull(bizUserInfo, ErrorCode.BUSINESS_ERROR, "邀请码错误");
            userInfo.setPid(bizUserInfo.getId());
        }
        userInfo.setUserNo(this.randomUserNo() + "");
        userInfo.setPhone(request.getPhone());
        userInfo.setUserName(request.getUsername());
        userInfo.setSalt(BCrypt.gensalt());
        userInfo.setPassword(BCrypt.hashpw(request.getPassword(), userInfo.getSalt()));
        userInfo.setNickName(request.getNickname());
        baseMapper.insert(userInfo);
        userInfo.setUserNo(userInfo.getId().toString());
        baseMapper.updateById(userInfo);
        //添加进聊天室
        bizChatRoomUserService.initChatUser(userInfo);
    }

    @Override
    public long randomUserNo() {
        String appName = ReqUtils.getAppName();
        do {
            long userNo = RandomUtil.randomLong(10000000, 100000000);
            if (!this.exists(new LambdaQueryWrapper<BizUserInfo>().eq(BizUserInfo::getUserNo, userNo).eq(StringUtils.isNotBlank(appName), BizUserInfo::getAppName, appName))) {
                return userNo;
            }
        } while (true);
    }
}
