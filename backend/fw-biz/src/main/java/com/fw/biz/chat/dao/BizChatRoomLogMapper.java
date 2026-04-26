package com.fw.biz.chat.dao;

import com.fw.biz.chat.entity.BizChatRoomLog;
import com.fw.framework.mybatis.plus.core.BaseMapperX;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

/**
 * <p>
 * 聊天记录 Mapper 接口
 * </p>
 *
 * @author allen
 * @since 2024-08-21
 */
public interface BizChatRoomLogMapper extends BaseMapperX<BizChatRoomLog> {

    @Select("select * from biz_chat_room_log where deleted=0 and group_id=#{groupId} order by create_time desc limit #{beginIndex},#{limit}")
    List<BizChatRoomLog> pl(@Param("groupId") Long groupId,
                               @Param("beginIndex") Integer beginIndex,
                               @Param("limit") Integer limit);

    @Select("select count(*) from biz_chat_room_log where deleted=0 and group_id=#{groupId}")
    Integer count(@Param("groupId") Long groupId);

}
