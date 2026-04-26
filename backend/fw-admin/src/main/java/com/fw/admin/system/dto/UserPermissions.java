package com.fw.admin.system.dto;

import lombok.Data;

import java.io.Serializable;

/**
 * @Author jiangshijian
 * @Date 2023/12/30
 */
@Data
public class UserPermissions implements Serializable {
    /**
     * 权限编码
     */
    private String code;

    /**
     * 权限类型（M菜单 B按钮）
     */
    private String menuType;
}
