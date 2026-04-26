package com.fw.admin.chat.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.fw.admin.chat.entity.BizChatRoomOperatorLog;
import com.fw.admin.chat.entity.BizChatRoomUser;
import com.fw.admin.chat.dao.BizChatRoomUserMapper;
import com.fw.admin.chat.service.BizChatRoomOperatorLogService;
import com.fw.admin.chat.service.BizChatRoomUserService;
import com.fw.admin.user.entity.BizUserInfo;
import com.fw.admin.user.request.BizUserChatMangeRequest;
import com.fw.admin.user.service.BizUserInfoService;
import com.fw.framework.security.core.LoginUser;
import com.fw.framework.security.core.util.SecurityUtils;
import com.github.yulichang.base.MPJBaseServiceImpl;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * <p>
 * 聊天室成员 服务实现类
 * </p>
 *
 * @author allen
 * @since 2024-08-22
 */
@Service
public class BizChatRoomUserServiceImpl extends MPJBaseServiceImpl<BizChatRoomUserMapper, BizChatRoomUser> implements BizChatRoomUserService {

    @Resource
    private BizChatRoomOperatorLogService bizChatRoomOperatorLogService;

    @Resource
    private BizUserInfoService bizUserInfoService;

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void setMange(BizUserChatMangeRequest request) {
        BizUserInfo bizUserInfo = bizUserInfoService.getById(request.getId());
        BizChatRoomUser dto = findByUserId(bizUserInfo.getId(), 2);
        BizChatRoomOperatorLog roomOperatorLogDTO = new BizChatRoomOperatorLog();
        Boolean manage = request.getManage();
        if (manage != null) {
            if (request.getManage()) {
                dto.setManage((byte) 1);
                dto.setHonor(request.getHonor());
                roomOperatorLogDTO.setOperatorContent("将用户[" + dto.getNickname() + "]设置为管理员");
            } else {
                dto.setManage((byte) 0);
                roomOperatorLogDTO.setOperatorContent("取消用户[" + dto.getNickname() + "]的管理员");
                dto.setHonor("");
            }
        }

//        Boolean deleteChatRecord = dto.getDeleteChatRecord();
//        if (deleteChatRecord != null) {
//            dto.setDeleteChatRecord(deleteChatRecord);
//            roomOperatorLogDTO.setOperatorContent(deleteChatRecord ? "开启用户[" + dto.getNickname() + "]删除聊天记录权限" : "关闭用户[" + dto.getNickname() + "]删除聊天记录权限");
//        }
//        Boolean forbiddenSpeech = dto.getForbiddenSpeech();
//        if (forbiddenSpeech != null) {
//            dto.setForbiddenSpeech(forbiddenSpeech);
//            roomOperatorLogDTO.setOperatorContent(forbiddenSpeech ? "开启用户[" + dto.getNickname() + "]禁言权限" : "关闭用户[" + dto.getNickname() + "]禁言权限");
//        }
//        Boolean close = dto.getClose();
//        if (close != null) {
//            dto.setClose(close);
//            roomOperatorLogDTO.setOperatorContent(close ? "开启用户[" + dto.getNickname() + "]封号权限" : "关闭用户[" + dto.getNickname() + "]封号权限");
//        }


        baseMapper.updateById(dto);
        //设置操作日志
        roomOperatorLogDTO.setUserId(dto.getUserId());
        roomOperatorLogDTO.setNickname(dto.getNickname());
        roomOperatorLogDTO.setUserName(dto.getUserName());
        roomOperatorLogDTO.setType(3);
        roomOperatorLogDTO.setChatType(dto.getType());


        LoginUser loginUser = SecurityUtils.getLoginUser();
        roomOperatorLogDTO.setOperatorName(loginUser.getUserName());
        roomOperatorLogDTO.setOperatorId(loginUser.getId());
        roomOperatorLogDTO.setCreateTime(System.currentTimeMillis());
        roomOperatorLogDTO.setContentType(1);
        bizChatRoomOperatorLogService.save(roomOperatorLogDTO);
    }

    @Override
    public BizChatRoomUser findByUserId(Long userId, Integer type) {
        LambdaQueryWrapper<BizChatRoomUser> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(BizChatRoomUser::getUserId, userId);
        wrapper.eq(BizChatRoomUser::getType, type);
        return baseMapper.selectOne(wrapper);
    }

}
