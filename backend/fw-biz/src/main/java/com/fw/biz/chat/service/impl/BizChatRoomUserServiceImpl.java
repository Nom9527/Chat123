package com.fw.biz.chat.service.impl;

import cn.hutool.crypto.digest.BCrypt;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.fw.biz.chat.entity.BizChatRoomConfig;
import com.fw.biz.chat.entity.BizChatRoomOperatorLog;
import com.fw.biz.chat.entity.BizChatRoomUser;
import com.fw.biz.chat.dao.BizChatRoomUserMapper;
import com.fw.biz.chat.service.BizChatRoomConfigService;
import com.fw.biz.chat.service.BizChatRoomOperatorLogService;
import com.fw.biz.chat.service.BizChatRoomUserService;
import com.fw.biz.system.entity.BizUserInfo;
import com.fw.biz.system.service.BizUserInfoService;
import com.fw.framework.common.enums.UserTypeEnum;
import com.fw.framework.common.exception.ErrorCode;
import com.fw.framework.common.exception.ExceptionTool;
import com.fw.framework.security.core.service.SysTokenService;
import com.github.yulichang.base.MPJBaseServiceImpl;
import jakarta.annotation.Resource;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;

import java.util.List;

/**
 * <p>
 * 聊天室成员 服务实现类
 * </p>
 *
 * @author allen
 * @since 2024-08-21
 */
@Service
public class BizChatRoomUserServiceImpl extends MPJBaseServiceImpl<BizChatRoomUserMapper, BizChatRoomUser> implements BizChatRoomUserService {

    @Resource
    private BizChatRoomOperatorLogService bizChatRoomOperatorLogService;

    @Resource
    private BizChatRoomConfigService bizChatRoomConfigService;

    @Resource
    private SysTokenService sysTokenService;

    @Resource
    private BizUserInfoService bizUserInfoService;

    @Override
    public BizChatRoomUser findByUserId(Long userId) {
        LambdaQueryWrapper<BizChatRoomUser> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(BizChatRoomUser::getUserId, userId);
        return baseMapper.selectOne(wrapper);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void closeUser(Long userId) {
        BizUserInfo bizUserInfo = bizUserInfoService.getByUserId(userId);
        if (bizUserInfo != null){
            BizChatRoomUser chatRoomUser = findUser(userId, 2);
            bizUserInfo.setEnabled(3);
            chatRoomUser.setBlackListType("2");
            baseMapper.updateById(chatRoomUser);
            sysTokenService.removeUserId(userId, UserTypeEnum.APP.getValue());
        }
    }

    @Override
    public BizChatRoomUser findUser(Long userId, Integer type) {
        LambdaQueryWrapper<BizChatRoomUser> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(BizChatRoomUser::getUserId, userId);
        wrapper.eq(BizChatRoomUser::getType, type);
        return baseMapper.selectOne(wrapper);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void initChatUser(BizUserInfo bizUserInfo) {
        List<BizChatRoomConfig> roomConfigs = bizChatRoomConfigService.getAll();
        if (!CollectionUtils.isEmpty(roomConfigs)) {
            for (BizChatRoomConfig config : roomConfigs) {
                BizChatRoomUser userEntity = new BizChatRoomUser();
                userEntity.setUserId(bizUserInfo.getId());
                userEntity.setNickname(bizUserInfo.getNickName());
                userEntity.setUserName(bizUserInfo.getUserName());
                userEntity.setAvatarUrl(bizUserInfo.getPhoto());
                userEntity.setType(config.getType());
                userEntity.setManage((byte)0);
                userEntity.setDeleted(0);
                userEntity.setCreateTime(System.currentTimeMillis());
                userEntity.setUpdateTime(System.currentTimeMillis());
                baseMapper.insert(userEntity);
            }
        }
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void noSpeaking(BizUserInfo noSpeakUser, BizUserInfo adminUser, Long groupId,Integer status) {
        BizChatRoomUser adminUserEntity = findByUserId(adminUser.getId());
        ExceptionTool.assertTrue(adminUserEntity.getManage() == 1, ErrorCode.INSUFFICIENT_PERMISSION);
        BizChatRoomUser userEntity = findByUserId(noSpeakUser.getId());
        String blackList = userEntity.getBlackListType();
        if (status == 1) {


            if (StringUtils.isNotBlank(blackList) && blackList.contains(groupId.toString())) {
                return;
            }
            if (StringUtils.isBlank(blackList)) {
                userEntity.setBlackListType(groupId.toString());
            } else {
                blackList = blackList + "," + groupId;
                userEntity.setBlackListType(blackList);
            }
            baseMapper.updateById(userEntity);

            BizChatRoomOperatorLog logEntity = new BizChatRoomOperatorLog();
            logEntity.setUserId(noSpeakUser.getId());
            logEntity.setNickname(noSpeakUser.getNickName());
            logEntity.setUserName(noSpeakUser.getUserName());
            logEntity.setType(2);
            logEntity.setChatType(userEntity.getType());
            logEntity.setOperatorContent("将用户[" + noSpeakUser.getNickName() + "]禁言");
            logEntity.setOperatorId(adminUser.getId());
            logEntity.setOperatorName(adminUser.getNickName());
            logEntity.setCreateTime(System.currentTimeMillis());
            bizChatRoomOperatorLogService.save(logEntity);
        }else {
            //解禁
            userEntity.setBlackListType("");
            baseMapper.updateById(userEntity);

            BizChatRoomOperatorLog logEntity = new BizChatRoomOperatorLog();
            logEntity.setUserId(noSpeakUser.getId());
            logEntity.setNickname(noSpeakUser.getNickName());
            logEntity.setUserName(noSpeakUser.getUserName());
            logEntity.setType(2);
            logEntity.setChatType(userEntity.getType());
            logEntity.setOperatorContent("将用户[" + noSpeakUser.getNickName() + "]解禁");
            logEntity.setOperatorId(adminUser.getId());
            logEntity.setOperatorName(adminUser.getNickName());
            logEntity.setCreateTime(System.currentTimeMillis());
            bizChatRoomOperatorLogService.save(logEntity);
        }
    }

}
