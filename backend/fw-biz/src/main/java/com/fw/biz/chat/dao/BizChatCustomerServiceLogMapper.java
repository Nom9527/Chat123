package com.fw.biz.chat.dao;

import com.fw.biz.chat.entity.BizChatCustomerServiceLog;
import com.fw.framework.mybatis.plus.core.BaseMapperX;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

/**
 * <p>
 * 聊天，客服聊天记录 Mapper 接口
 * </p>
 *
 * @author allen
 * @since 2024-09-19
 */
public interface BizChatCustomerServiceLogMapper extends BaseMapperX<BizChatCustomerServiceLog> {

    @Select("update biz_chat_customer_service_log set is_read=1 where cs_id=#{csId} and user_id=#{userId} and from_user_id<>#{fromUserId}")
    void readMsg(@Param("csId") Long csId, @Param("userId") Long userId, @Param("fromUserId") Long fromUserId);

}
