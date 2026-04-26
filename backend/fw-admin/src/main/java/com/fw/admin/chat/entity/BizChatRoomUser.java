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
 * 聊天室成员
 * </p>
 *
 * @author allen
 * @since 2024-08-22
 */
@Getter
@Setter
@TableName("biz_chat_room_user")
@Schema(name = "BizChatRoomUser", description = "聊天室成员")
public class BizChatRoomUser implements Serializable {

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

    @Schema(description = "头像")
    @TableField("avatar_url")
    private String avatarUrl;

    @Schema(description = "聊天室类型  1英语 2中文 3日语 4葡萄牙语 5法语 6德语 7俄语 8韩语")
    @TableField("type")
    private Integer type;

    @Schema(description = "是否管理  0否 1是")
    @TableField("manage")
    private Byte manage;

    @Schema(description = "是否拥有删除聊天记录权限 false否 true是")
    @TableField("delete_chat_record")
    private Boolean deleteChatRecord;

    @Schema(description = "是否拥有禁言权限 false否 true是")
    @TableField("forbidden_speech")
    private Boolean forbiddenSpeech;

    @Schema(description = "是否拥有封禁权限 false否 true是")
    @TableField("close")
    private Boolean close;

    @Schema(description = "黑名单聊天室 1英语 2中文 3日语 4葡萄牙语 5法语 6德语 7俄语 8韩语")
    @TableField("black_list_type")
    private String blackListType;

    @Schema(description = "操作人id")
    @TableField("operator_id")
    private Long operatorId;

    @Schema(description = "操作人姓名")
    @TableField("operator_name")
    private String operatorName;

    @Schema(description = "备注")
    @TableField("remark")
    private String remark;

    @Schema(description = "操作时间")
    @TableField("operator_time")
    private Long operatorTime;

    @Schema(description = "创建时间")
    @TableField("create_time")
    private Long createTime;

    @Schema(description = "修改时间")
    @TableField("update_time")
    private Long updateTime;

    @Schema(description = "是否删除 0否  1 删除")
    @TableField("deleted")
    private Integer deleted;

    @Schema(description = "头衔")
    @TableField("honor")
    private String honor;
}
