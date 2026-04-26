package com.fw.admin.user.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.fw.admin.chat.entity.BizChatRoomUser;
import com.fw.admin.chat.service.BizChatRoomUserService;
import com.fw.admin.system.entity.SysDept;
import com.fw.admin.system.entity.SysUser;
import com.fw.admin.system.response.SysUserResponse;
import com.fw.admin.user.entity.BizUserInfo;
import com.fw.admin.user.dao.BizUserInfoMapper;
import com.fw.admin.user.request.BizUserQryRequest;
import com.fw.admin.user.response.BizUserResponse;
import com.fw.admin.user.service.BizUserInfoService;
import com.fw.framework.common.enums.UserTypeEnum;
import com.fw.framework.common.util.BeanUtil;
import com.fw.framework.mybatis.plus.page.PageInfo;
import com.fw.framework.mybatis.plus.page.PageUtil;
import com.fw.framework.security.core.service.SysTokenService;
import com.github.pagehelper.page.PageMethod;
import com.github.yulichang.base.MPJBaseServiceImpl;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 用户基本信息 服务实现类
 * </p>
 *
 * @author allen
 * @since 2024-08-22
 */
@Slf4j
@Service
public class BizUserInfoServiceImpl extends MPJBaseServiceImpl<BizUserInfoMapper, BizUserInfo> implements BizUserInfoService {

    @Resource
    private SysTokenService sysTokenService;

    @Resource
    private BizChatRoomUserService bizChatRoomUserService;

    @Override
    public PageInfo<BizUserResponse> page(BizUserQryRequest request) {
        LambdaQueryWrapper<BizUserInfo> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(StringUtils.isNotBlank(request.getPhone()), BizUserInfo::getPhone, request.getPhone());
        wrapper.eq(StringUtils.isNotBlank(request.getUserNo()), BizUserInfo::getUserNo, request.getUserNo());
        wrapper.like(StringUtils.isNotBlank(request.getNickName()), BizUserInfo::getNickName, request.getNickName());
        wrapper.like(StringUtils.isNotBlank(request.getId()), BizUserInfo::getId, request.getId());
        PageMethod.startPage(request.getPageNum(), request.getPageSize(), PageUtil.buildSort(request, "id desc"));
        List<BizUserInfo> list = baseMapper.selectList(wrapper);
        return new PageInfo<>(list, this::build);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void handleUser(Long userId) {
        BizUserInfo bizUserInfo = baseMapper.selectById(userId);
        Byte enabled = bizUserInfo.getEnabled();
        BizChatRoomUser chatRoomUser = bizChatRoomUserService.findByUserId(userId, 2);

        boolean temp = false;
        if (enabled == 1) {
            bizUserInfo.setEnabled((byte) 3);
            temp = true;
            chatRoomUser.setBlackListType("2");
            bizChatRoomUserService.updateById(chatRoomUser);
        } else {
            bizUserInfo.setEnabled((byte) 1);
            chatRoomUser.setBlackListType("0");
            bizChatRoomUserService.updateById(chatRoomUser);
        }
        baseMapper.updateById(bizUserInfo);

        if (temp) {
            sysTokenService.removeUserId(userId, UserTypeEnum.APP.getValue());
        }
    }

    @Override
    public BizUserInfo findByUserNo(String userNo) {
        LambdaQueryWrapper<BizUserInfo> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(BizUserInfo::getUserNo, userNo);
        return baseMapper.selectOne(queryWrapper);
    }

    private BizUserResponse build(BizUserInfo user) {
        BizUserResponse bizUserResponse = BeanUtil.copyProperties(user, BizUserResponse.class);
        if (bizUserResponse != null) {
            BizChatRoomUser chatRoomUser = bizChatRoomUserService.findByUserId(user.getId(), 2);
            if (chatRoomUser != null) {
                bizUserResponse.setIsCrAdmin(chatRoomUser.getManage() == 1);
                bizUserResponse.setDeleteChatRecord(chatRoomUser.getDeleteChatRecord());
                bizUserResponse.setClose(chatRoomUser.getClose());
                bizUserResponse.setForbiddenSpeech(chatRoomUser.getForbiddenSpeech());
            }
            Long pid = user.getPid();
            if (pid != null) {
                BizUserInfo bizUserInfo = baseMapper.selectById(pid);
                bizUserResponse.setFid(bizUserInfo.getId());
                bizUserResponse.setFUserNo(bizUserInfo.getUserNo());
                bizUserResponse.setFUserName(bizUserInfo.getUserName());
                bizUserResponse.setFNickName(bizUserInfo.getNickName());
            }
        }
        return bizUserResponse;
    }

}
