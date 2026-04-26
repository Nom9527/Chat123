package com.fw.biz.chat.dao;

import com.fw.biz.chat.entity.BizChatRoomConfig;
import com.fw.biz.chat.response.ChatRoomResponse;
import com.fw.framework.mybatis.plus.core.BaseMapperX;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

/**
 * <p>
 * 聊天室参数设置 Mapper 接口
 * </p>
 *
 * @author allen
 * @since 2024-08-21
 */
public interface BizChatRoomConfigMapper extends BaseMapperX<BizChatRoomConfig> {

    /**
     * 查询所有开放的聊天室
     * @return
     */
    @Select("select id,language,picture,min_number,max_number,drawing_time,rule_content,type,greetings,live_address,prohibit_speak from biz_chat_room_config where deleted=0 and type = #{type}")
    ChatRoomResponse getConfig(@Param("type") Integer type);

}
