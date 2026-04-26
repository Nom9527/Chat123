package com.fw.admin.user.request;

import com.fw.framework.common.page.PageCondition;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * biz用户 设置聊天室管理员
 *
 * @author allen
 *
 * @date 2024/3/14
 */
@EqualsAndHashCode(callSuper = true)
@Data
@Schema(name = "设置聊天室管理员")
public class BizUserChatMangeRequest extends PageCondition {

    @Schema(description = "id")
    private Long id;

    /**
     * 是否管理  false否 true是
     */
    @Schema(description = "是否管理  false否 true是")
    private Boolean manage;

    /**
     * 头衔
     */
    @Schema(description = "头衔")
    private String honor;

    @Schema(description = "是否拥有删除聊天记录权限 false否 true是")
    private Boolean deleteChatRecord;

    @Schema(description = "是否拥有禁言权限 false否 true是")
    private Boolean forbiddenSpeech;

    @Schema(description = "是否拥有封禁权限 false否 true是")
    private Boolean close;


}