/*
 Navicat Premium Data Transfer

 Source Server         : 疯玩-MySQL-5.7-腾讯云-内网
 Source Server Type    : MySQL
 Source Server Version : 50718
 Source Host           : 172.16.0.12:3306
 Source Schema         : framework

 Target Server Type    : MySQL
 Target Server Version : 50718
 File Encoding         : 65001

 Date: 09/04/2024 11:22:07
*/

SET NAMES utf8mb4;
SET
FOREIGN_KEY_CHECKS = 0;

-- ----------------------------
-- Table structure for sys_dept
-- ----------------------------
DROP TABLE IF EXISTS `sys_dept`;
CREATE TABLE `sys_dept`
(
    `id`          bigint(20) NOT NULL AUTO_INCREMENT COMMENT 'id',
    `pid`         bigint(20) DEFAULT NULL COMMENT '上级ID',
    `pids`        varchar(500) DEFAULT NULL COMMENT '所有上级ID，用逗号分开',
    `name`        varchar(50)  DEFAULT NULL COMMENT '部门名称',
    `sort`        int(10) unsigned DEFAULT NULL COMMENT '排序',
    `creator`     bigint(20) DEFAULT NULL COMMENT '创建者',
    `create_date` datetime     DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `updater`     bigint(20) DEFAULT NULL COMMENT '更新者',
    `update_date` datetime     DEFAULT NULL ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    PRIMARY KEY (`id`) USING BTREE,
    KEY           `idx_pid` (`pid`) USING BTREE,
    KEY           `idx_sort` (`sort`) USING BTREE
) ENGINE=InnoDB AUTO_INCREMENT=74 DEFAULT CHARSET=utf8mb4 COMMENT='部门管理';

-- ----------------------------
-- Records of sys_dept
-- ----------------------------
BEGIN;
INSERT INTO `sys_dept` (`id`, `pid`, `pids`, `name`, `sort`, `creator`, `create_date`, `updater`, `update_date`)
VALUES (62, 63, '66,63', '技术部', 2, 1, '2024-03-28 11:33:01', 1, '2024-03-28 11:33:01');
INSERT INTO `sys_dept` (`id`, `pid`, `pids`, `name`, `sort`, `creator`, `create_date`, `updater`, `update_date`)
VALUES (63, 66, '66', '长沙分公司', 1, 1, '2024-03-28 11:33:01', 1, '2024-03-28 11:33:01');
INSERT INTO `sys_dept` (`id`, `pid`, `pids`, `name`, `sort`, `creator`, `create_date`, `updater`, `update_date`)
VALUES (64, 66, '66', '上海分公司', 0, 1, '2024-03-28 11:33:01', 1, '2024-03-28 11:33:01');
INSERT INTO `sys_dept` (`id`, `pid`, `pids`, `name`, `sort`, `creator`, `create_date`, `updater`, `update_date`)
VALUES (65, 64, '66,64', '市场部', 0, 1, '2024-03-28 11:33:01', 1, '2024-03-28 11:33:01');
INSERT INTO `sys_dept` (`id`, `pid`, `pids`, `name`, `sort`, `creator`, `create_date`, `updater`, `update_date`)
VALUES (66, 0, '0', '人人开源集团', 0, 1, '2024-03-28 11:33:01', 1, '2024-03-28 11:33:01');
INSERT INTO `sys_dept` (`id`, `pid`, `pids`, `name`, `sort`, `creator`, `create_date`, `updater`, `update_date`)
VALUES (67, 64, '66,64', '销售部', 0, 1, '2024-03-28 11:33:01', 1, '2024-03-28 11:33:01');
INSERT INTO `sys_dept` (`id`, `pid`, `pids`, `name`, `sort`, `creator`, `create_date`, `updater`, `update_date`)
VALUES (68, 63, '66,63', '产品部', 1, 1, '2024-03-28 11:33:01', 1, '2024-03-28 11:33:01');
COMMIT;

-- ----------------------------
-- Table structure for sys_green_text
-- ----------------------------
DROP TABLE IF EXISTS `sys_green_text`;
CREATE TABLE `sys_green_text`
(
    `id`           bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键id',
    `content`      varchar(2000) NOT NULL COMMENT '文本内容',
    `content_md5`  varchar(255)  NOT NULL COMMENT '文本内容md5',
    `channel`      varchar(127)  NOT NULL COMMENT '检查渠道',
    `check_scene`  varchar(255)  DEFAULT NULL COMMENT '检查场景',
    `check_status` tinyint(4) NOT NULL DEFAULT '0' COMMENT '检查状态 0待检测 1通过 2未通过',
    `labels`       varchar(1023) DEFAULT NULL COMMENT '未通过原因，各个平台的code',
    `res_data`     longtext COMMENT '结果原始对象',
    `status`       tinyint(4) DEFAULT '1' COMMENT '状态（1正常 0停用）',
    `create_by`    varchar(255)  DEFAULT NULL COMMENT '创建者',
    `create_time`  timestamp NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `update_by`    varchar(255)  DEFAULT NULL COMMENT '更新者',
    `update_time`  timestamp NULL DEFAULT NULL ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    PRIMARY KEY (`id`),
    UNIQUE KEY `unq_channel_md5` (`channel`,`content_md5`) USING BTREE COMMENT '每个文本每个渠道只检查一次，防止过滤调用api'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='文本内容安全';

-- ----------------------------
-- Records of sys_green_text
-- ----------------------------
BEGIN;
COMMIT;

-- ----------------------------
-- Table structure for sys_log_admin
-- ----------------------------
DROP TABLE IF EXISTS `sys_log_admin`;
CREATE TABLE `sys_log_admin`
(
    `oper_id`        bigint(20) NOT NULL AUTO_INCREMENT COMMENT '日志主键',
    `title`          varchar(50)  DEFAULT NULL COMMENT '模块标题',
    `business_type`  int(11) DEFAULT NULL COMMENT '业务类型（0其它 1新增 2修改 3删除）',
    `method`         varchar(100) DEFAULT NULL COMMENT '方法名称',
    `request_method` varchar(10)  DEFAULT NULL COMMENT '请求方式',
    `operator_type`  int(11) DEFAULT NULL COMMENT '操作类别（0其它 1后台用户 2手机端用户）',
    `oper_name`      varchar(50)  DEFAULT NULL COMMENT '操作人员',
    `dept_name`      varchar(50)  DEFAULT NULL COMMENT '部门名称',
    `oper_url`       varchar(255) DEFAULT NULL COMMENT '请求URL',
    `oper_ip`        varchar(128) DEFAULT NULL COMMENT '主机地址',
    `oper_location`  varchar(255) DEFAULT NULL COMMENT '操作地点',
    `oper_param`     text COMMENT '请求参数',
    `json_result`    text COMMENT '返回参数',
    `status`         int(11) DEFAULT NULL COMMENT '操作状态（0正常 1异常）',
    `error_msg`      text COMMENT '错误消息',
    `oper_time`      datetime     DEFAULT NULL COMMENT '操作时间',
    `cost_time`      bigint(20) DEFAULT NULL COMMENT '消耗时间',
    `oper_user_id`   bigint(20) DEFAULT NULL COMMENT '操作人id',
    PRIMARY KEY (`oper_id`)
) ENGINE=InnoDB AUTO_INCREMENT=97 DEFAULT CHARSET=utf8mb4 COMMENT='操作日志记录';

-- ----------------------------
-- Records of sys_log_admin
-- ----------------------------
BEGIN;
COMMIT;

-- ----------------------------
-- Table structure for sys_log_admin_login
-- ----------------------------
DROP TABLE IF EXISTS `sys_log_admin_login`;
CREATE TABLE `sys_log_admin_login`
(
    `info_id`        bigint(20) NOT NULL AUTO_INCREMENT COMMENT '访问ID',
    `user_name`      varchar(50)  DEFAULT NULL COMMENT '用户账号',
    `ipaddr`         varchar(128) DEFAULT NULL COMMENT '登录IP地址',
    `login_location` varchar(255) DEFAULT NULL COMMENT '登录地点',
    `browser`        varchar(50)  DEFAULT NULL COMMENT '浏览器类型',
    `os`             varchar(50)  DEFAULT NULL COMMENT '操作系统',
    `status`         tinyint(4) DEFAULT NULL COMMENT '登录状态（1成功 0失败）',
    `msg`            varchar(255) DEFAULT NULL COMMENT '提示消息',
    `login_time`     datetime     DEFAULT CURRENT_TIMESTAMP COMMENT '访问时间',
    PRIMARY KEY (`info_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='系统访问记录';

-- ----------------------------
-- Records of sys_log_admin_login
-- ----------------------------
BEGIN;
COMMIT;

-- ----------------------------
-- Table structure for sys_log_biz
-- ----------------------------
DROP TABLE IF EXISTS `sys_log_biz`;
CREATE TABLE `sys_log_biz`
(
    `oper_id`        bigint(20) NOT NULL AUTO_INCREMENT COMMENT '日志主键',
    `title`          varchar(50)  DEFAULT NULL COMMENT '模块标题',
    `business_type`  int(11) DEFAULT NULL COMMENT '业务类型（0其它 1新增 2修改 3删除）',
    `method`         varchar(100) DEFAULT NULL COMMENT '方法名称',
    `request_method` varchar(10)  DEFAULT NULL COMMENT '请求方式',
    `operator_type`  int(11) DEFAULT NULL COMMENT '操作类别（0其它 1后台用户 2手机端用户）',
    `oper_name`      varchar(50)  DEFAULT NULL COMMENT '操作人员',
    `dept_name`      varchar(50)  DEFAULT NULL COMMENT '部门名称',
    `oper_url`       varchar(255) DEFAULT NULL COMMENT '请求URL',
    `oper_ip`        varchar(128) DEFAULT NULL COMMENT '主机地址',
    `oper_location`  varchar(255) DEFAULT NULL COMMENT '操作地点',
    `oper_param`     text COMMENT '请求参数',
    `json_result`    text COMMENT '返回参数',
    `status`         int(11) DEFAULT NULL COMMENT '操作状态（0正常 1异常）',
    `error_msg`      text COMMENT '错误消息',
    `oper_time`      datetime     DEFAULT NULL COMMENT '操作时间',
    `cost_time`      bigint(20) DEFAULT NULL COMMENT '消耗时间',
    `oper_user_id`   bigint(20) DEFAULT NULL COMMENT '操作人id',
    PRIMARY KEY (`oper_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='操作日志记录';

-- ----------------------------
-- Records of sys_log_biz
-- ----------------------------
BEGIN;
COMMIT;

-- ----------------------------
-- Table structure for sys_log_biz_login
-- ----------------------------
DROP TABLE IF EXISTS `sys_log_biz_login`;
CREATE TABLE `sys_log_biz_login`
(
    `info_id`        bigint(20) NOT NULL AUTO_INCREMENT COMMENT '访问ID',
    `user_name`      varchar(50)  DEFAULT NULL COMMENT '用户账号',
    `ipaddr`         varchar(128) DEFAULT NULL COMMENT '登录IP地址',
    `login_location` varchar(255) DEFAULT NULL COMMENT '登录地点',
    `browser`        varchar(50)  DEFAULT NULL COMMENT '浏览器类型',
    `os`             varchar(50)  DEFAULT NULL COMMENT '操作系统',
    `status`         tinyint(4) DEFAULT NULL COMMENT '登录状态（1成功 0失败）',
    `msg`            varchar(255) DEFAULT NULL COMMENT '提示消息',
    `login_time`     datetime     DEFAULT CURRENT_TIMESTAMP COMMENT '访问时间',
    PRIMARY KEY (`info_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='系统访问记录';

-- ----------------------------
-- Records of sys_log_biz_login
-- ----------------------------
BEGIN;
COMMIT;

-- ----------------------------
-- Table structure for sys_menu
-- ----------------------------
DROP TABLE IF EXISTS `sys_menu`;
CREATE TABLE `sys_menu`
(
    `id`          bigint(20) NOT NULL AUTO_INCREMENT COMMENT 'id',
    `pid`         bigint(20) DEFAULT NULL COMMENT '上级ID，一级菜单为0',
    `name`        varchar(200) DEFAULT NULL COMMENT '名称',
    `url`         varchar(200) DEFAULT NULL COMMENT '菜单URL',
    `permissions` varchar(500) DEFAULT NULL COMMENT '授权(多个用逗号分隔，如：sys:user:list,sys:user:save)',
    `menu_type`   tinyint(3) unsigned DEFAULT NULL COMMENT '类型   0：菜单   1：按钮',
    `icon`        varchar(50)  DEFAULT NULL COMMENT '菜单图标',
    `sort`        int(11) DEFAULT NULL COMMENT '排序',
    `creator`     bigint(20) DEFAULT NULL COMMENT '创建者',
    `create_date` datetime     DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `updater`     bigint(20) DEFAULT NULL COMMENT '更新者',
    `update_date` datetime     DEFAULT NULL ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    PRIMARY KEY (`id`) USING BTREE,
    KEY           `idx_pid` (`pid`) USING BTREE,
    KEY           `idx_sort` (`sort`) USING BTREE
) ENGINE=InnoDB AUTO_INCREMENT=74 DEFAULT CHARSET=utf8mb4 COMMENT='菜单管理';

-- ----------------------------
-- Records of sys_menu
-- ----------------------------
BEGIN;
INSERT INTO `sys_menu` (`id`, `pid`, `name`, `url`, `permissions`, `menu_type`, `icon`, `sort`, `creator`,
                        `create_date`, `updater`, `update_date`)
VALUES (2, 0, '系统管理', NULL, NULL, 0, 'angularjs-fill', 1, 1, '2024-03-28 11:31:33', 1, '2024-03-28 16:07:01');
INSERT INTO `sys_menu` (`id`, `pid`, `name`, `url`, `permissions`, `menu_type`, `icon`, `sort`, `creator`,
                        `create_date`, `updater`, `update_date`)
VALUES (3, 55, '新增', NULL, 'sys:user:save,sys:dept:list,sys:role:list', 1, NULL, 1, 1, '2024-03-28 11:31:33', 1,
        '2024-03-28 11:31:33');
INSERT INTO `sys_menu` (`id`, `pid`, `name`, `url`, `permissions`, `menu_type`, `icon`, `sort`, `creator`,
                        `create_date`, `updater`, `update_date`)
VALUES (4, 55, '修改', NULL, 'sys:user:update,sys:dept:list,sys:role:list', 1, NULL, 2, 1, '2024-03-28 11:31:33', 1,
        '2024-03-28 11:31:33');
INSERT INTO `sys_menu` (`id`, `pid`, `name`, `url`, `permissions`, `menu_type`, `icon`, `sort`, `creator`,
                        `create_date`, `updater`, `update_date`)
VALUES (5, 55, '删除', NULL, 'sys:user:delete', 1, NULL, 3, 1, '2024-03-28 11:31:33', 1, '2024-03-28 11:31:33');
INSERT INTO `sys_menu` (`id`, `pid`, `name`, `url`, `permissions`, `menu_type`, `icon`, `sort`, `creator`,
                        `create_date`, `updater`, `update_date`)
VALUES (6, 55, '导出', NULL, 'sys:user:export', 1, NULL, 4, 1, '2024-03-28 11:31:33', 1, '2024-03-28 11:31:33');
INSERT INTO `sys_menu` (`id`, `pid`, `name`, `url`, `permissions`, `menu_type`, `icon`, `sort`, `creator`,
                        `create_date`, `updater`, `update_date`)
VALUES (7, 2, '角色管理', 'sys/role', NULL, 0, 'account-circle-fill', 2, 1, '2024-03-28 11:31:33', 1,
        '2024-03-28 11:45:35');
INSERT INTO `sys_menu` (`id`, `pid`, `name`, `url`, `permissions`, `menu_type`, `icon`, `sort`, `creator`,
                        `create_date`, `updater`, `update_date`)
VALUES (8, 7, '查看', NULL, 'sys:role:page,sys:role:info', 1, NULL, 0, 1, '2024-03-28 11:31:33', 1,
        '2024-03-28 11:31:33');
INSERT INTO `sys_menu` (`id`, `pid`, `name`, `url`, `permissions`, `menu_type`, `icon`, `sort`, `creator`,
                        `create_date`, `updater`, `update_date`)
VALUES (9, 7, '新增', NULL, 'sys:role:save,sys:menu:select,sys:dept:list', 1, NULL, 1, 1, '2024-03-28 11:31:33', 1,
        '2024-03-28 11:31:33');
INSERT INTO `sys_menu` (`id`, `pid`, `name`, `url`, `permissions`, `menu_type`, `icon`, `sort`, `creator`,
                        `create_date`, `updater`, `update_date`)
VALUES (10, 7, '修改', NULL, 'sys:role:update,sys:menu:select,sys:dept:list', 1, NULL, 2, 1, '2024-03-28 11:31:33', 1,
        '2024-03-28 11:31:33');
INSERT INTO `sys_menu` (`id`, `pid`, `name`, `url`, `permissions`, `menu_type`, `icon`, `sort`, `creator`,
                        `create_date`, `updater`, `update_date`)
VALUES (11, 7, '删除', NULL, 'sys:role:delete', 1, NULL, 3, 1, '2024-03-28 11:31:33', 1, '2024-03-28 11:31:33');
INSERT INTO `sys_menu` (`id`, `pid`, `name`, `url`, `permissions`, `menu_type`, `icon`, `sort`, `creator`,
                        `create_date`, `updater`, `update_date`)
VALUES (12, 2, '部门管理', 'sys/dept', NULL, 0, 'building-4-fill', 1, 1, '2024-03-28 11:31:33', 1,
        '2024-03-28 11:45:58');
INSERT INTO `sys_menu` (`id`, `pid`, `name`, `url`, `permissions`, `menu_type`, `icon`, `sort`, `creator`,
                        `create_date`, `updater`, `update_date`)
VALUES (14, 12, '查看', NULL, 'sys:dept:list,sys:dept:info', 1, NULL, 0, 1, '2024-03-28 11:31:33', 1,
        '2024-03-28 11:31:33');
INSERT INTO `sys_menu` (`id`, `pid`, `name`, `url`, `permissions`, `menu_type`, `icon`, `sort`, `creator`,
                        `create_date`, `updater`, `update_date`)
VALUES (15, 12, '新增', NULL, 'sys:dept:save', 1, NULL, 1, 1, '2024-03-28 11:31:33', 1, '2024-03-28 11:31:33');
INSERT INTO `sys_menu` (`id`, `pid`, `name`, `url`, `permissions`, `menu_type`, `icon`, `sort`, `creator`,
                        `create_date`, `updater`, `update_date`)
VALUES (16, 12, '修改', NULL, 'sys:dept:update', 1, NULL, 2, 1, '2024-03-28 11:31:33', 1, '2024-03-28 11:31:33');
INSERT INTO `sys_menu` (`id`, `pid`, `name`, `url`, `permissions`, `menu_type`, `icon`, `sort`, `creator`,
                        `create_date`, `updater`, `update_date`)
VALUES (17, 12, '删除', NULL, 'sys:dept:delete', 1, NULL, 3, 1, '2024-03-28 11:31:34', 1, '2024-03-28 11:31:34');
INSERT INTO `sys_menu` (`id`, `pid`, `name`, `url`, `permissions`, `menu_type`, `icon`, `sort`, `creator`,
                        `create_date`, `updater`, `update_date`)
VALUES (25, 2, '菜单管理', 'sys/menu', NULL, 0, 'align-justify', 4, 1, '2024-03-28 11:31:34', 1, '2024-03-28 11:57:50');
INSERT INTO `sys_menu` (`id`, `pid`, `name`, `url`, `permissions`, `menu_type`, `icon`, `sort`, `creator`,
                        `create_date`, `updater`, `update_date`)
VALUES (26, 25, '查看', NULL, 'sys:menu:list,sys:menu:info', 1, NULL, 0, 1, '2024-03-28 11:31:34', 1,
        '2024-03-28 11:31:34');
INSERT INTO `sys_menu` (`id`, `pid`, `name`, `url`, `permissions`, `menu_type`, `icon`, `sort`, `creator`,
                        `create_date`, `updater`, `update_date`)
VALUES (27, 25, '新增', NULL, 'sys:menu:save', 1, NULL, 1, 1, '2024-03-28 11:31:34', 1, '2024-03-28 11:31:34');
INSERT INTO `sys_menu` (`id`, `pid`, `name`, `url`, `permissions`, `menu_type`, `icon`, `sort`, `creator`,
                        `create_date`, `updater`, `update_date`)
VALUES (28, 25, '修改', NULL, 'sys:menu:update', 1, NULL, 2, 1, '2024-03-28 11:31:34', 1, '2024-03-28 11:31:34');
INSERT INTO `sys_menu` (`id`, `pid`, `name`, `url`, `permissions`, `menu_type`, `icon`, `sort`, `creator`,
                        `create_date`, `updater`, `update_date`)
VALUES (29, 25, '删除', NULL, 'sys:menu:delete', 1, NULL, 3, 1, '2024-03-28 11:31:34', 1, '2024-03-28 11:31:34');
INSERT INTO `sys_menu` (`id`, `pid`, `name`, `url`, `permissions`, `menu_type`, `icon`, `sort`, `creator`,
                        `create_date`, `updater`, `update_date`)
VALUES (41, 2, '字典管理', 'sys/dict', NULL, 0, 'book-mark-fill', 5, 1, '2024-03-28 11:31:35', 1,
        '2024-03-28 11:56:44');
INSERT INTO `sys_menu` (`id`, `pid`, `name`, `url`, `permissions`, `menu_type`, `icon`, `sort`, `creator`,
                        `create_date`, `updater`, `update_date`)
VALUES (42, 41, '查看', NULL, 'sys:dict:page,sys:dict:info', 1, NULL, 0, 1, '2024-03-28 11:31:35', 1,
        '2024-03-28 11:31:35');
INSERT INTO `sys_menu` (`id`, `pid`, `name`, `url`, `permissions`, `menu_type`, `icon`, `sort`, `creator`,
                        `create_date`, `updater`, `update_date`)
VALUES (43, 41, '新增', NULL, 'sys:dict:save', 1, NULL, 1, 1, '2024-03-28 11:31:35', 1, '2024-03-28 11:31:35');
INSERT INTO `sys_menu` (`id`, `pid`, `name`, `url`, `permissions`, `menu_type`, `icon`, `sort`, `creator`,
                        `create_date`, `updater`, `update_date`)
VALUES (44, 41, '修改', NULL, 'sys:dict:update', 1, NULL, 2, 1, '2024-03-28 11:31:35', 1, '2024-03-28 11:31:35');
INSERT INTO `sys_menu` (`id`, `pid`, `name`, `url`, `permissions`, `menu_type`, `icon`, `sort`, `creator`,
                        `create_date`, `updater`, `update_date`)
VALUES (45, 41, '删除', NULL, 'sys:dict:delete', 1, NULL, 3, 1, '2024-03-28 11:31:35', 1, '2024-03-28 11:31:35');
INSERT INTO `sys_menu` (`id`, `pid`, `name`, `url`, `permissions`, `menu_type`, `icon`, `sort`, `creator`,
                        `create_date`, `updater`, `update_date`)
VALUES (55, 2, '用户管理', 'sys/user', NULL, 0, 'account-circle-fill', 3, 1, '2024-03-28 11:31:35', 1,
        '2024-03-28 11:56:49');
INSERT INTO `sys_menu` (`id`, `pid`, `name`, `url`, `permissions`, `menu_type`, `icon`, `sort`, `creator`,
                        `create_date`, `updater`, `update_date`)
VALUES (56, 55, '查看', NULL, 'sys:user:page,sys:user:info', 1, NULL, 0, 1, '2024-03-28 11:31:35', 1,
        '2024-03-28 11:31:35');
INSERT INTO `sys_menu` (`id`, `pid`, `name`, `url`, `permissions`, `menu_type`, `icon`, `sort`, `creator`,
                        `create_date`, `updater`, `update_date`)
VALUES (69, 0, '业务管理', '', '', 0, 'book-read-fill', 0, NULL, '2024-03-28 16:48:33', NULL, NULL);
INSERT INTO `sys_menu` (`id`, `pid`, `name`, `url`, `permissions`, `menu_type`, `icon`, `sort`, `creator`,
                        `create_date`, `updater`, `update_date`)
VALUES (70, 69, '用户管理', 'biz/user/index', 'biz:user:page,biz:user:info', 0, 'account-circle-line', 1, NULL,
        '2024-03-28 16:49:35', NULL, '2024-04-03 10:40:38');
INSERT INTO `sys_menu` (`id`, `pid`, `name`, `url`, `permissions`, `menu_type`, `icon`, `sort`, `creator`,
                        `create_date`, `updater`, `update_date`)
VALUES (71, 69, '作品管理', 'biz/work/index', 'sys:work:page,sys:work:info', 0, 'draft-fill', 1, NULL,
        '2024-04-02 14:57:39', NULL, '2024-04-03 10:36:07');
INSERT INTO `sys_menu` (`id`, `pid`, `name`, `url`, `permissions`, `menu_type`, `icon`, `sort`, `creator`,
                        `create_date`, `updater`, `update_date`)
VALUES (72, 69, '会话管理', 'biz/session/index', 'sys:session:page,sys:session:info', 0, 'parent-fill', 3, NULL,
        '2024-04-02 17:11:21', NULL, '2024-04-03 10:36:07');
INSERT INTO `sys_menu` (`id`, `pid`, `name`, `url`, `permissions`, `menu_type`, `icon`, `sort`, `creator`,
                        `create_date`, `updater`, `update_date`)
VALUES (73, 69, '参数配置', 'biz/params/index', 'sys:params:page,sys:params:info', 0, 'settings-5-fill', 4, NULL,
        '2024-04-02 18:14:33', NULL, '2024-04-03 10:36:07');
COMMIT;

-- ----------------------------
-- Table structure for sys_role
-- ----------------------------
DROP TABLE IF EXISTS `sys_role`;
CREATE TABLE `sys_role`
(
    `id`          bigint(20) NOT NULL AUTO_INCREMENT COMMENT 'id',
    `name`        varchar(50)  DEFAULT NULL COMMENT '角色名称',
    `code`        varchar(127) DEFAULT NULL COMMENT '角色编码',
    `remark`      varchar(100) DEFAULT NULL COMMENT '备注',
    `dept_id`     bigint(20) DEFAULT NULL COMMENT '部门ID',
    `creator`     bigint(20) DEFAULT NULL COMMENT '创建者',
    `create_date` datetime     DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `updater`     bigint(20) DEFAULT NULL COMMENT '更新者',
    `update_date` datetime     DEFAULT NULL ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    PRIMARY KEY (`id`) USING BTREE,
    KEY           `idx_dept_id` (`dept_id`) USING BTREE
) ENGINE=InnoDB AUTO_INCREMENT=3 DEFAULT CHARSET=utf8mb4 COMMENT='角色管理';

-- ----------------------------
-- Records of sys_role
-- ----------------------------
BEGIN;
INSERT INTO `sys_role` (`id`, `name`, `code`, `remark`, `dept_id`, `creator`, `create_date`, `updater`, `update_date`)
VALUES (2, '产品总监2', NULL, '产品角色', NULL, NULL, '2024-03-27 18:09:37', NULL, '2024-03-27 18:20:52');
COMMIT;

-- ----------------------------
-- Table structure for sys_role_data_scope
-- ----------------------------
DROP TABLE IF EXISTS `sys_role_data_scope`;
CREATE TABLE `sys_role_data_scope`
(
    `id`          bigint(20) NOT NULL AUTO_INCREMENT COMMENT 'id',
    `role_id`     bigint(20) DEFAULT NULL COMMENT '角色ID',
    `dept_id`     bigint(20) DEFAULT NULL COMMENT '部门ID',
    `creator`     bigint(20) DEFAULT NULL COMMENT '创建者',
    `create_date` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    PRIMARY KEY (`id`) USING BTREE,
    KEY           `idx_role_id` (`role_id`) USING BTREE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='角色数据权限';

-- ----------------------------
-- Records of sys_role_data_scope
-- ----------------------------
BEGIN;
COMMIT;

-- ----------------------------
-- Table structure for sys_role_menu
-- ----------------------------
DROP TABLE IF EXISTS `sys_role_menu`;
CREATE TABLE `sys_role_menu`
(
    `id`          bigint(20) NOT NULL AUTO_INCREMENT COMMENT 'id',
    `role_id`     bigint(20) DEFAULT NULL COMMENT '角色ID',
    `menu_id`     bigint(20) DEFAULT NULL COMMENT '菜单ID',
    `creator`     bigint(20) DEFAULT NULL COMMENT '创建者',
    `create_date` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    PRIMARY KEY (`id`) USING BTREE,
    KEY           `idx_role_id` (`role_id`) USING BTREE,
    KEY           `idx_menu_id` (`menu_id`) USING BTREE
) ENGINE=InnoDB AUTO_INCREMENT=17 DEFAULT CHARSET=utf8mb4 COMMENT='角色菜单关系';

-- ----------------------------
-- Records of sys_role_menu
-- ----------------------------
BEGIN;
INSERT INTO `sys_role_menu` (`id`, `role_id`, `menu_id`, `creator`, `create_date`)
VALUES (11, 2, 2, NULL, '2024-03-27 18:20:53');
INSERT INTO `sys_role_menu` (`id`, `role_id`, `menu_id`, `creator`, `create_date`)
VALUES (12, 2, 7, NULL, '2024-03-27 18:20:53');
INSERT INTO `sys_role_menu` (`id`, `role_id`, `menu_id`, `creator`, `create_date`)
VALUES (13, 2, 9, NULL, '2024-03-27 18:20:53');
INSERT INTO `sys_role_menu` (`id`, `role_id`, `menu_id`, `creator`, `create_date`)
VALUES (14, 2, 10, NULL, '2024-03-27 18:20:53');
INSERT INTO `sys_role_menu` (`id`, `role_id`, `menu_id`, `creator`, `create_date`)
VALUES (15, 2, 35, NULL, '2024-03-27 18:20:53');
INSERT INTO `sys_role_menu` (`id`, `role_id`, `menu_id`, `creator`, `create_date`)
VALUES (16, 2, 8, NULL, '2024-03-27 18:20:53');
COMMIT;

-- ----------------------------
-- Table structure for sys_role_user
-- ----------------------------
DROP TABLE IF EXISTS `sys_role_user`;
CREATE TABLE `sys_role_user`
(
    `id`          bigint(20) NOT NULL AUTO_INCREMENT COMMENT 'id',
    `role_id`     bigint(20) DEFAULT NULL COMMENT '角色ID',
    `user_id`     bigint(20) DEFAULT NULL COMMENT '用户ID',
    `creator`     bigint(20) DEFAULT NULL COMMENT '创建者',
    `create_date` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    PRIMARY KEY (`id`) USING BTREE,
    KEY           `idx_role_id` (`role_id`) USING BTREE,
    KEY           `idx_user_id` (`user_id`) USING BTREE
) ENGINE=InnoDB AUTO_INCREMENT=4 DEFAULT CHARSET=utf8mb4 COMMENT='角色用户关系';

-- ----------------------------
-- Records of sys_role_user
-- ----------------------------
BEGIN;
INSERT INTO `sys_role_user` (`id`, `role_id`, `user_id`, `creator`, `create_date`)
VALUES (3, 2, 3, NULL, '2024-03-28 10:02:34');
COMMIT;

-- ----------------------------
-- Table structure for sys_token
-- ----------------------------
DROP TABLE IF EXISTS `sys_token`;
CREATE TABLE `sys_token`
(
    `id`                        bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键id',
    `user_id`                   bigint(20) DEFAULT NULL COMMENT '用户id',
    `user_type`                 int(11) DEFAULT '1' COMMENT '用户类型 1后台用户 2APP用户',
    `token`                     varchar(255) DEFAULT NULL COMMENT 'token',
    `expire_time`               timestamp NULL DEFAULT NULL COMMENT '过期时间',
    `refresh_token`             varchar(255) DEFAULT NULL COMMENT 'refresh_token令牌',
    `refresh_token_expire_time` timestamp NULL DEFAULT NULL COMMENT 'refresh_token令牌过期时间',
    `token_data`                longtext COMMENT 'token对应的信息',
    `status`                    tinyint(4) DEFAULT '1' COMMENT '部门状态（1正常 0停用）',
    `del_flag`                  tinyint(4) DEFAULT '0' COMMENT '删除标志（0未删除 1已删除）',
    `create_by`                 varchar(255) DEFAULT NULL COMMENT '创建者',
    `create_time`               timestamp NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `update_by`                 varchar(255) DEFAULT NULL COMMENT '更新者',
    `update_time`               timestamp NULL DEFAULT NULL ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=36 DEFAULT CHARSET=utf8mb4 COMMENT='登录信息';

-- ----------------------------
-- Records of sys_token
-- ----------------------------
BEGIN;
COMMIT;

-- ----------------------------
-- Table structure for sys_user
-- ----------------------------
DROP TABLE IF EXISTS `sys_user`;
CREATE TABLE `sys_user`
(
    `id`          bigint(20) NOT NULL COMMENT 'id',
    `username`    varchar(50) NOT NULL COMMENT '用户名',
    `password`    varchar(100) DEFAULT NULL COMMENT '密码',
    `real_name`   varchar(50)  DEFAULT NULL COMMENT '姓名',
    `head_url`    varchar(200) DEFAULT NULL COMMENT '头像',
    `gender`      tinyint(3) unsigned DEFAULT NULL COMMENT '用户性别，0: 未知；1:男性；2:女性',
    `email`       varchar(100) DEFAULT NULL COMMENT '邮箱',
    `mobile`      varchar(100) DEFAULT NULL COMMENT '手机号',
    `dept_id`     bigint(20) DEFAULT NULL COMMENT '部门ID',
    `super_admin` tinyint(3) unsigned DEFAULT '0' COMMENT '超级管理员   0：否   1：是',
    `status`      tinyint(4) DEFAULT NULL COMMENT '状态  0：停用   1：正常',
    `creator`     bigint(20) DEFAULT NULL COMMENT '创建者',
    `create_date` datetime     DEFAULT NULL COMMENT '创建时间',
    `updater`     bigint(20) DEFAULT NULL COMMENT '更新者',
    `update_date` datetime     DEFAULT NULL COMMENT '更新时间',
    PRIMARY KEY (`id`) USING BTREE,
    UNIQUE KEY `uk_username` (`username`) USING BTREE,
    KEY           `idx_create_date` (`create_date`) USING BTREE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='系统用户';

-- ----------------------------
-- Records of sys_user
-- ----------------------------
BEGIN;
INSERT INTO `sys_user` (`id`, `username`, `password`, `real_name`, `head_url`, `gender`, `email`, `mobile`, `dept_id`,
                        `super_admin`, `status`, `creator`, `create_date`, `updater`, `update_date`)
VALUES (1, 'admin', '$2a$10$012Kx2ba5jzqr9gLlG4MX.bnQJTD9UWqF57XDo2N3.fPtLne02u/m', '管理员', NULL, 0,
        'admin@fengwan666.com', '18123232340', 1, 1, 1, 1, '2024-03-14 16:30:33', 1, '2024-03-14 16:30:33');
COMMIT;

SET
FOREIGN_KEY_CHECKS = 1;
