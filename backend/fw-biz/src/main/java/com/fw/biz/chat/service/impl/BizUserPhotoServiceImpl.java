package com.fw.biz.chat.service.impl;

import com.fw.biz.chat.entity.BizUserPhoto;
import com.fw.biz.chat.dao.BizUserPhotoMapper;
import com.fw.biz.chat.service.BizUserPhotoService;
import com.github.yulichang.base.MPJBaseServiceImpl;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * <p>
 * 通用头像 服务实现类
 * </p>
 *
 * @author allen
 * @since 2024-09-19
 */
@Service
public class BizUserPhotoServiceImpl extends MPJBaseServiceImpl<BizUserPhotoMapper, BizUserPhoto> implements BizUserPhotoService {

    @Override
    public List<String> listUrls() {
        return baseMapper.listUrls();
    }

}
