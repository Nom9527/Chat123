package com.fw.admin.chat.request;

import com.fw.framework.common.page.PageCondition;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 快捷短语查询
 *
 * @author allen
 *
 * @date 2024/3/14
 */
@EqualsAndHashCode(callSuper = true)
@Data
@Schema(name = "快捷短语查询")
public class BizChatRoomQuickReplyQryRequest extends PageCondition {

    @Schema(description = "类型  1英语 2中文 3日语 4葡萄牙语 5法语 6德语 7俄语 8韩语")
    private Integer type;

}