package com.fw.admin.user.request;

import com.fw.framework.common.page.PageCondition;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * biz用户
 *
 * @author allen
 *
 * @date 2024/3/14
 */
@EqualsAndHashCode(callSuper = true)
@Data
@Schema(name = "私聊-聊天记录")
public class BizChatCustomerLogQryRequest extends PageCondition {

    @Schema(description = "发送人-昵称")
    private String fromNickname;


}