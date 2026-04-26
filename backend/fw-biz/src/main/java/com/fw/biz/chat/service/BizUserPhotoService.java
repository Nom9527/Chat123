package com.fw.biz.chat.service;

import com.fw.biz.chat.entity.BizUserPhoto;
import com.github.yulichang.base.MPJBaseService;

import java.util.List;

/**
 * <p>
 * 通用头像 服务类
 * </p>
 *
 * @author allen
 * @since 2024-09-19
 */
public interface BizUserPhotoService extends MPJBaseService<BizUserPhoto> {

    /**
     * 查询头像列表
     * @return
     */
    List<String> listUrls();

}
