package com.fw.biz.chat.response;

import com.baomidou.mybatisplus.annotation.TableField;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * 开通的聊天室
 *
 * @author allen 
 * @since 1.0.0 2023-12-20
 */
@Data
@Schema(name = "聊天室信息")
public class ChatRoomResponse {

    /**
     * id
     */
    @Schema(description = "聊天室id")
	private Long id;
    /**
     * 语言
     */
    @Schema(description = "语言")
	private String language;
    /**
     * 图片 true开启 false 关闭
     */
    @Schema(description = "是否能发送图片，true开启 false 关闭")
	private Boolean picture;
    /**
     * 单包最小人数
     */
    @Schema(description = "红包，最小人数")
	private Integer minNumber;
    /**
     * 单包最大人数
     */
    @Schema(description = "红包，最大人数")
	private Integer maxNumber;
    /**
     * 开奖时间(秒)
     */
    @Schema(description = "开奖时间(秒)")
	private Long drawingTime;
    /**
     * 红包祝福语
     */
    @Schema(description = "红包祝福语")
    private String greetings;
    /**
     * 规则内容
     */
    @Schema(description = "规则内容")
	private String ruleContent;
    /**
     * 类型  1英语 2中文 3日葡萄牙语 5法语 6德语 7俄语 8韩语
     */
    @Schema(description = "类型  1英语 2中文 3日语 4葡萄牙语 5法语 6德语 7俄语 8韩语")
	private Integer type;

    @Schema(description = "是否禁止发言 1-禁止")
    private Boolean prohibitSpeak;

    /**
     * 直播地址
     */
    @Schema(description = "直播地址")
    private String liveAddress;
}