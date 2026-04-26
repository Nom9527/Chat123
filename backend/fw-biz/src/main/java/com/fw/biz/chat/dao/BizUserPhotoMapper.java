package com.fw.biz.chat.dao;

import com.fw.biz.chat.entity.BizUserPhoto;
import com.fw.framework.mybatis.plus.core.BaseMapperX;
import org.apache.ibatis.annotations.Select;

import java.util.List;

/**
 * <p>
 * 通用头像 Mapper 接口
 * </p>
 *
 * @author allen
 * @since 2024-09-19
 */
public interface BizUserPhotoMapper extends BaseMapperX<BizUserPhoto> {

    @Select("select url from biz_user_photo")
    List<String> listUrls();

}
