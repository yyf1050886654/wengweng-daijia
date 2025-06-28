CREATE DATABASE IF NOT EXISTS `daijia_customer_0`;
USE `daijia_customer_0`;

CREATE TABLE `customer_info_0` (
                                   `id` bigint(20) NOT NULL COMMENT '主键',
                                   `wx_open_id` varchar(200) NOT NULL DEFAULT '' COMMENT '微信openId',
                                   `nickname` varchar(200) DEFAULT '' COMMENT '客户昵称',
                                   `gender` char(1) NOT NULL DEFAULT '1' COMMENT '性别',
                                   `avatar_url` varchar(200) DEFAULT NULL COMMENT '头像',
                                   `phone` char(11) DEFAULT NULL COMMENT '电话',
                                   `status` tinyint(3) DEFAULT '1' COMMENT '1有效，2禁用',
                                   `create_time` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
                                   `update_time` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
                                   `is_deleted` tinyint(3) NOT NULL DEFAULT '0',
                                   PRIMARY KEY (`id`) USING BTREE,
                                   UNIQUE KEY `uni_open_id` (`wx_open_id`) USING BTREE
) ENGINE=InnoDB DEFAULT CHARSET=utf8 ROW_FORMAT=DYNAMIC COMMENT='客户表';

CREATE TABLE `customer_info_1` (
                                   `id` bigint(20) NOT NULL COMMENT '主键',
                                   `wx_open_id` varchar(200) NOT NULL DEFAULT '' COMMENT '微信openId',
                                   `nickname` varchar(200) DEFAULT '' COMMENT '客户昵称',
                                   `gender` char(1) NOT NULL DEFAULT '1' COMMENT '性别',
                                   `avatar_url` varchar(200) DEFAULT NULL COMMENT '头像',
                                   `phone` char(11) DEFAULT NULL COMMENT '电话',
                                   `status` tinyint(3) DEFAULT '1' COMMENT '1有效，2禁用',
                                   `create_time` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
                                   `update_time` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
                                   `is_deleted` tinyint(3) NOT NULL DEFAULT '0',
                                   PRIMARY KEY (`id`) USING BTREE,
                                   UNIQUE KEY `uni_open_id` (`wx_open_id`) USING BTREE
) ENGINE=InnoDB DEFAULT CHARSET=utf8 ROW_FORMAT=DYNAMIC COMMENT='客户表';

CREATE TABLE `customer_login_log_0` (
                                      `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '访问ID',
                                      `customer_id` varchar(50) DEFAULT '' COMMENT '客户id',
                                      `ipaddr` varchar(128) DEFAULT '' COMMENT '登录IP地址',
                                      `status` tinyint(1) DEFAULT '1' COMMENT '登录状态',
                                      `msg` varchar(255) DEFAULT '' COMMENT '提示信息',
                                      `create_time` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
                                      `update_time` timestamp NULL DEFAULT NULL ON UPDATE CURRENT_TIMESTAMP,
                                      `is_deleted` tinyint(3) NOT NULL DEFAULT '0' COMMENT '删除标记（0:不可用 1:可用）',
                                      PRIMARY KEY (`id`),
                                      KEY `idx_customer_id` (`customer_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COMMENT='客户登录记录';

CREATE TABLE `customer_login_log_1` (
                                        `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '访问ID',
                                        `customer_id` varchar(50) DEFAULT '' COMMENT '客户id',
                                        `ipaddr` varchar(128) DEFAULT '' COMMENT '登录IP地址',
                                        `status` tinyint(1) DEFAULT '1' COMMENT '登录状态',
                                        `msg` varchar(255) DEFAULT '' COMMENT '提示信息',
                                        `create_time` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
                                        `update_time` timestamp NULL DEFAULT NULL ON UPDATE CURRENT_TIMESTAMP,
                                        `is_deleted` tinyint(3) NOT NULL DEFAULT '0' COMMENT '删除标记（0:不可用 1:可用）',
                                        PRIMARY KEY (`id`),
                                        KEY `idx_customer_id` (`customer_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COMMENT='客户登录记录';


CREATE DATABASE IF NOT EXISTS `daijia_customer_1`;
USE `daijia_customer_1`;

CREATE TABLE `customer_info_3` (
                                   `id` bigint(20) NOT NULL COMMENT '主键',
                                   `wx_open_id` varchar(200) NOT NULL DEFAULT '' COMMENT '微信openId',
                                   `nickname` varchar(200) DEFAULT '' COMMENT '客户昵称',
                                   `gender` char(1) NOT NULL DEFAULT '1' COMMENT '性别',
                                   `avatar_url` varchar(200) DEFAULT NULL COMMENT '头像',
                                   `phone` char(11) DEFAULT NULL COMMENT '电话',
                                   `status` tinyint(3) DEFAULT '1' COMMENT '1有效，2禁用',
                                   `create_time` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
                                   `update_time` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
                                   `is_deleted` tinyint(3) NOT NULL DEFAULT '0',
                                   PRIMARY KEY (`id`) USING BTREE,
                                   UNIQUE KEY `uni_open_id` (`wx_open_id`) USING BTREE
) ENGINE=InnoDB DEFAULT CHARSET=utf8 ROW_FORMAT=DYNAMIC COMMENT='客户表';

CREATE TABLE `customer_info_4` (
                                   `id` bigint(20) NOT NULL COMMENT '主键',
                                   `wx_open_id` varchar(200) NOT NULL DEFAULT '' COMMENT '微信openId',
                                   `nickname` varchar(200) DEFAULT '' COMMENT '客户昵称',
                                   `gender` char(1) NOT NULL DEFAULT '1' COMMENT '性别',
                                   `avatar_url` varchar(200) DEFAULT NULL COMMENT '头像',
                                   `phone` char(11) DEFAULT NULL COMMENT '电话',
                                   `status` tinyint(3) DEFAULT '1' COMMENT '1有效，2禁用',
                                   `create_time` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
                                   `update_time` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
                                   `is_deleted` tinyint(3) NOT NULL DEFAULT '0',
                                   PRIMARY KEY (`id`) USING BTREE,
                                   UNIQUE KEY `uni_open_id` (`wx_open_id`) USING BTREE
) ENGINE=InnoDB DEFAULT CHARSET=utf8 ROW_FORMAT=DYNAMIC COMMENT='客户表';

CREATE TABLE `customer_login_log_3` (
                                        `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '访问ID',
                                        `customer_id` varchar(50) DEFAULT '' COMMENT '客户id',
                                        `ipaddr` varchar(128) DEFAULT '' COMMENT '登录IP地址',
                                        `status` tinyint(1) DEFAULT '1' COMMENT '登录状态',
                                        `msg` varchar(255) DEFAULT '' COMMENT '提示信息',
                                        `create_time` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
                                        `update_time` timestamp NULL DEFAULT NULL ON UPDATE CURRENT_TIMESTAMP,
                                        `is_deleted` tinyint(3) NOT NULL DEFAULT '0' COMMENT '删除标记（0:不可用 1:可用）',
                                        PRIMARY KEY (`id`),
                                        KEY `idx_customer_id` (`customer_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COMMENT='客户登录记录';

CREATE TABLE `customer_login_log_4` (
                                        `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '访问ID',
                                        `customer_id` varchar(50) DEFAULT '' COMMENT '客户id',
                                        `ipaddr` varchar(128) DEFAULT '' COMMENT '登录IP地址',
                                        `status` tinyint(1) DEFAULT '1' COMMENT '登录状态',
                                        `msg` varchar(255) DEFAULT '' COMMENT '提示信息',
                                        `create_time` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
                                        `update_time` timestamp NULL DEFAULT NULL ON UPDATE CURRENT_TIMESTAMP,
                                        `is_deleted` tinyint(3) NOT NULL DEFAULT '0' COMMENT '删除标记（0:不可用 1:可用）',
                                        PRIMARY KEY (`id`),
                                        KEY `idx_customer_id` (`customer_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COMMENT='客户登录记录';