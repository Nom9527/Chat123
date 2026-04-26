package com.fw.biz.chat.response;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * 快捷短语
 *
 * @author allen 
 * @since 1.0.0 2023-12-26
 */
@Data
@Schema(name = "快捷短语")
public class ChatRoomQuickReplyResponse {

    @Schema(description = "id")
	private Long id;

    @Schema(description = "类型  1英语 2中文 3日语 4葡萄牙语 5法语 6德语 7俄语 8韩语")
	private Integer type;

    @Schema(description = "内容")
	private String content;

    @Schema(description = "创建时间")
    private Long createTime;
}