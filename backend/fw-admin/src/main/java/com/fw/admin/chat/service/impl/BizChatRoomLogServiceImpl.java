package com.fw.admin.chat.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.fw.admin.chat.entity.BizChatRoomLog;
import com.fw.admin.chat.dao.BizChatRoomLogMapper;
import com.fw.admin.chat.entity.BizChatRoomOperatorLog;
import com.fw.admin.chat.service.BizChatRoomLogService;
import com.fw.admin.chat.service.BizChatRoomOperatorLogService;
import com.fw.admin.user.entity.BizUserInfo;
import com.fw.admin.user.request.BizChatRoomLogQryRequest;
import com.fw.admin.user.response.BizUserResponse;
import com.fw.framework.mybatis.plus.page.PageInfo;
import com.fw.framework.mybatis.plus.page.PageUtil;
import com.fw.framework.security.core.LoginUser;
import com.fw.framework.security.core.util.SecurityUtils;
import com.github.pagehelper.page.PageMethod;
import com.github.yulichang.base.MPJBaseServiceImpl;
import jakarta.annotation.Resource;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 聊天记录 服务实现类
 * </p>
 *
 * @author allen
 * @since 2024-08-22
 */
@Service
public class BizChatRoomLogServiceImpl extends MPJBaseServiceImpl<BizChatRoomLogMapper, BizChatRoomLog> implements BizChatRoomLogService {

    @Resource
    private BizChatRoomOperatorLogService bizChatRoomOperatorLogService;

    @Override
    public PageInfo<BizChatRoomLog> page(BizChatRoomLogQryRequest request) {
        QueryWrapper<BizChatRoomLog> wrapper = new QueryWrapper<>();
        wrapper.like(StringUtils.isNotBlank(request.getUserName()), "from_user_name", request.getUserName());
        wrapper.like(StringUtils.isNotBlank(request.getNickName()), "from_nickname", request.getNickName());
        wrapper.like(StringUtils.isNotBlank(request.getContent()), "content", request.getContent());
        wrapper.eq("deleted", 0);
        wrapper.orderByDesc("create_time");
        PageMethod.startPage(request.getPageNum(), request.getPageSize(), PageUtil.buildSort(request, "id desc"));
        List<BizChatRoomLog> list = baseMapper.selectList(wrapper);
        return new PageInfo<>(list);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void deleteInfo(Long[] ids) {
        for (Long id: ids){
            BizChatRoomLog dto = baseMapper.selectById(id);
            dto.setDeleted(1);
            baseMapper.updateById(dto);
            //新增操作日志
            BizChatRoomOperatorLog roomOperatorLogDTO = new BizChatRoomOperatorLog();
            roomOperatorLogDTO.setUserId(dto.getFromUserId());
            roomOperatorLogDTO.setNickname(dto.getFromNickname());
            roomOperatorLogDTO.setUserName(dto.getFromUserName());
            roomOperatorLogDTO.setType(1);
            roomOperatorLogDTO.setChatType(dto.getType());
            //内容类型 1文字 2图片 3语音 4系统消息
            Integer contentType = dto.getContentType();
            if (contentType == 1 || contentType == 4) {
                roomOperatorLogDTO.setOperatorContent("删除用户[" + dto.getFromNickname() + "]的聊天内容[" + dto.getContent() + "]");
            } else {
                roomOperatorLogDTO.setOperatorContent("删除用户[" + dto.getFromNickname() + "]的聊天内容");
            }
            roomOperatorLogDTO.setContent(dto.getContent());
            roomOperatorLogDTO.setTitleId(dto.getId());
            roomOperatorLogDTO.setContentType(dto.getContentType());
            roomOperatorLogDTO.setCreateTime(System.currentTimeMillis());
            LoginUser loginUser = SecurityUtils.getLoginUser();
            roomOperatorLogDTO.setOperatorName(loginUser.getUserName());
            roomOperatorLogDTO.setOperatorId(loginUser.getId());
            bizChatRoomOperatorLogService.save(roomOperatorLogDTO);
        }
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void deleteAll() {
        baseMapper.delete(new QueryWrapper<>());
    }

}
