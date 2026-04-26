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
 * 聊天室举报列表
 * </p>
 *
 * @author allen
 * @since 2024-08-22
 */
@Getter
@Setter
@TableName("biz_chat_room_report")
@Schema(name = "BizChatRoomReport", description = "聊天室举报列表")
public class BizChatRoomReport implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    @Schema(description = "用户id")
    @TableField("user_id")
    private Long userId;

    @Schema(description = "用户名")
    @TableField("user_name")
    private String userName;

    @Schema(description = "昵称")
    @TableField("nickname")
    private String nickname;

    @Schema(description = "消息id")
    @TableField("title_id")
    private Long titleId;

    @Schema(description = "内容")
    @TableField("content")
    private String content;

    @Schema(description = "内容类型 1文字 2图片  3语音 4视频")
    @TableField("content_type")
    private Integer contentType;

    @Schema(description = "聊天室类型 1英语 2中文 3日语 4葡萄牙语 5法语 6德语 7俄语 8韩语")
    @TableField("type")
    private Integer type;

    @Schema(description = "举报次数")
    @TableField("report_number")
    private Integer reportNumber;

    @Schema(description = "创建时间")
    @TableField("create_time")
    private Long createTime;

    @Schema(description = "修改时间")
    @TableField("update_time")
    private Long updateTime;

    @Schema(description = "是否删除 0否  1 删除")
    @TableField("deleted")
    private Integer deleted;
}
