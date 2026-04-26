package com.fw.biz.chat.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.fw.biz.chat.entity.BizChatCustomerService;
import com.fw.biz.chat.dao.BizChatCustomerServiceMapper;
import com.fw.biz.chat.request.DeleteChatRequest;
import com.fw.biz.chat.service.BizChatCustomerServiceLogService;
import com.fw.biz.chat.service.BizChatCustomerServiceService;
import com.fw.biz.chat.service.BizChatRoomUserService;
import com.fw.biz.dictionary.response.BizSysDictionaryResponse;
import com.fw.biz.dictionary.service.BizSysDictionaryService;
import com.fw.biz.system.entity.BizUserInfo;
import com.fw.biz.system.service.BizUserInfoService;
import com.fw.framework.common.exception.ErrorCode;
import com.fw.framework.common.exception.ExceptionTool;
import com.fw.framework.mybatis.plus.page.PageInfo;
import com.fw.framework.mybatis.plus.page.PageUtil;
import com.fw.framework.security.core.util.SecurityUtils;
import com.github.pagehelper.page.PageMethod;
import com.github.yulichang.base.MPJBaseServiceImpl;
import jakarta.annotation.Resource;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;

import java.util.*;

/**
 * <p>
 * 聊天，客服 服务实现类
 * </p>
 *
 * @author allen
 * @since 2024-09-19
 */
@Service
public class BizChatCustomerServiceServiceImpl extends MPJBaseServiceImpl<BizChatCustomerServiceMapper, BizChatCustomerService> implements BizChatCustomerServiceService {

    @Resource
    private BizSysDictionaryService bizSysDictionaryService;

    @Resource
    private BizUserInfoService bizUserInfoService;

    @Resource
    private BizChatCustomerServiceLogService bizChatCustomerServiceLogService;

    @Resource
    private BizChatRoomUserService bizChatRoomUserService;

    @Override
    public PageInfo<BizChatCustomerService> list(Integer pageNum, Integer limit) {
        Long loginUserId = SecurityUtils.getLoginUserId();

        BizSysDictionaryResponse dictionaryResponse = bizSysDictionaryService.getValue("cs", "username");
        String dicValue = dictionaryResponse.getDicValue();
        String[] split = dicValue.split(",");
        List<Long> userIds = new ArrayList<>();
        for (String phone : split) {
            BizUserInfo bizUserInfo = bizUserInfoService.getByPhone(phone);
            if (bizUserInfo == null){
                continue;
            }
            Long count = countByUserId(loginUserId, bizUserInfo.getId());
            if (count == 0) {
                if (!Objects.equals(loginUserId, bizUserInfo.getId())) {
                    BizChatCustomerService bizChatCustomerService = new BizChatCustomerService();
                    bizChatCustomerService.setUserId(loginUserId);
                    bizChatCustomerService.setCsId(bizUserInfo.getId());
                    bizChatCustomerService.setCreateTime(new Date());
                    baseMapper.insert(bizChatCustomerService);
                }
            }
            userIds.add(bizUserInfo.getId());
        }
        LambdaQueryWrapper<BizChatCustomerService> wrapper = new LambdaQueryWrapper<>();
        if (userIds.contains(loginUserId)) {
            wrapper.eq(BizChatCustomerService::getIsDelete, false);
            wrapper.eq(BizChatCustomerService::getCsId, loginUserId);
            wrapper.orderByDesc(BizChatCustomerService::getLastMsgTime);
        } else {
            wrapper.eq(BizChatCustomerService::getUserId, loginUserId);
            wrapper.orderByDesc(BizChatCustomerService::getLastMsgTime);
        }
        Page<BizChatCustomerService> page = new Page<>(pageNum, limit);
        page = baseMapper.selectPage(page, wrapper);
        List<BizChatCustomerService> records = page.getRecords();
        long total = page.getTotal();
        List<BizChatCustomerService> newRecords = new ArrayList<>();
        if (!CollectionUtils.isEmpty(records)) {
            List<String> list = Arrays.asList(split);
            for (BizChatCustomerService record : records) {
                BizUserInfo csUser = bizUserInfoService.getByUserId(record.getCsId());
                String phone = csUser.getPhone();
                if (list.contains(phone)) {
                    BizUserInfo userInfo = bizUserInfoService.getByUserId(record.getUserId());
                    record.setCsNickname(csUser.getNickName());
                    record.setCsPhoto(csUser.getPhoto());
                    record.setUserNickname(userInfo.getNickName());
                    record.setUserPhoto(userInfo.getPhoto());
                    Integer unreadNum = bizChatCustomerServiceLogService.countUnreadNum(record.getCsId(), record.getUserId(), loginUserId);
                    record.setUnreadNum(unreadNum);
                    newRecords.add(record);
                } else {
                    total--;
                }
            }
        }
        page.setTotal(total);
        page.setRecords(newRecords);
        return new PageInfo<>(page);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void deleteChat(DeleteChatRequest request) {
        List<Long> ids = request.getIds();
        if (!CollectionUtils.isEmpty(ids)) {
            for (Long id : ids) {
                BizChatCustomerService bizChatCustomerService = baseMapper.selectById(id);
                if (bizChatCustomerService != null) {
                    bizChatCustomerService.setIsDelete(true);
                    baseMapper.updateById(bizChatCustomerService);
                }
            }
        }
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void deleteChatAll() {
        Long loginUserId = SecurityUtils.getLoginUserId();
        BizUserInfo bizUserInfo = bizUserInfoService.getById(loginUserId);
        BizSysDictionaryResponse dictionaryResponse = bizSysDictionaryService.getValue("cs", "username");
        String dicValue = dictionaryResponse.getDicValue();
        if (StringUtils.isNotBlank(dicValue)) {
            String[] split = dicValue.split(",");
            List<String> list = Arrays.asList(split);
            if (list.contains(bizUserInfo.getPhone())) {
                baseMapper.deleteChatAll(loginUserId);
            }
        }
    }

    @Override
    public Long countByUserId(Long userId, Long csId) {
        LambdaQueryWrapper<BizChatCustomerService> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(BizChatCustomerService::getUserId, userId);
        wrapper.eq(BizChatCustomerService::getCsId, csId);
        return baseMapper.selectCount(wrapper);
    }

    @Override
    public BizChatCustomerService findByCsId(Long csId, Long userId) {
        LambdaQueryWrapper<BizChatCustomerService> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(BizChatCustomerService::getCsId, csId);
        wrapper.eq(BizChatCustomerService::getUserId, userId);
        return baseMapper.selectOne(wrapper);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void noSpeaking(BizUserInfo noSpeakUser, BizUserInfo adminUser, Integer status) {
        BizSysDictionaryResponse dictionaryResponse = bizSysDictionaryService.getValue("cs", "username");
        String dicValue = dictionaryResponse.getDicValue();
        String[] split = dicValue.split(",");
        List<String> list = Arrays.asList(split);
        ExceptionTool.assertTrue(list.contains(adminUser.getPhone()), ErrorCode.INSUFFICIENT_PERMISSION);
        BizChatCustomerService customerService = findByCsId(adminUser.getId(), noSpeakUser.getId());
        if (customerService != null) {
            bizChatRoomUserService.noSpeaking(noSpeakUser, adminUser, 2L, status);
        }
    }

}
