package com.fw.biz.chat.request;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.List;

@Data
@Schema(name = "删除单聊")
public class DeleteChatRequest {

    @Schema(description = "列表id 集合")
    private List<Long> ids;

}
