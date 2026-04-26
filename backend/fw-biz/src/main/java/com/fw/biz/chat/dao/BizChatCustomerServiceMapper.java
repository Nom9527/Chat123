package com.fw.biz.chat.dao;

import com.fw.biz.chat.entity.BizChatCustomerService;
import com.fw.framework.mybatis.plus.core.BaseMapperX;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

/**
 * <p>
 * 聊天，客服 Mapper 接口
 * </p>
 *
 * @author allen
 * @since 2024-09-19
 */
public interface BizChatCustomerServiceMapper extends BaseMapperX<BizChatCustomerService> {

    @Select("update biz_chat_customer_service set is_delete=1 where cs_id = #{csId}")
    void deleteChatAll(@Param("csId") Long csId);

}
