package com.fw.biz.chat.dao;

import com.fw.biz.chat.entity.BizChatRoomQuickReply;
import com.fw.biz.chat.response.ChatRoomQuickReplyResponse;
import com.fw.framework.mybatis.plus.core.BaseMapperX;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

/**
 * <p>
 * 快捷短语 Mapper 接口
 * </p>
 *
 * @author allen
 * @since 2024-08-21
 */
public interface BizChatRoomQuickReplyMapper extends BaseMapperX<BizChatRoomQuickReply> {

    /**
     * 查询数据
     *
     * @param limit
     * @return
     */
    @Select("select * from biz_chat_room_quick_reply where type = #{type} order by create_time limit #{limit}")
    List<ChatRoomQuickReplyResponse> listData(@Param("limit") Integer limit, @Param("type") Integer type);

}
