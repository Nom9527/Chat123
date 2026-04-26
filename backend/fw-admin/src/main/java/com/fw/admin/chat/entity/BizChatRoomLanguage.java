package com.fw.admin.chat.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.io.Serializable;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;

/**
 * <p>
 * 开通语系
 * </p>
 *
 * @author allen
 * @since 2024-08-22
 */
@Getter
@Setter
@TableName("biz_chat_room_language")
@Schema(name = "BizChatRoomLanguage", description = "开通语系")
public class BizChatRoomLanguage implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    @Schema(description = "语言")
    @TableField("language")
    private String language;

    @Schema(description = "聊天室类型  1英语 2中文 3日语 4葡萄牙语 5法语 6德语 7俄语 8韩语")
    @TableField("type")
    private Integer type;
}
