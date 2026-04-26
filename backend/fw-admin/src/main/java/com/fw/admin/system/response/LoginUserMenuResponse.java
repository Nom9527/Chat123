package com.fw.admin.system.response;

import lombok.Data;

import java.util.List;

/**
 * @Author jiang
 * @Date 2023-05-08
 */
@Data
public class LoginUserMenuResponse {
    String name;
    String path;
    String redirect;
    String component;
    String code;
    List<LoginUserMenuResponse> children;
}
