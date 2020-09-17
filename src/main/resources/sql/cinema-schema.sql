/*
Navicat MySQL Data Transfer

Source Server         : 192.168.3.205
Source Server Version : 50731
Source Host           : 192.168.3.205:3306
Source Database       : cinema

Target Server Type    : MYSQL
Target Server Version : 50731
File Encoding         : 65001

Date: 2020-09-15 19:29:01
*/

SET FOREIGN_KEY_CHECKS=0;

-- ----------------------------
-- Table structure for ca_adverting_material
-- ----------------------------
CREATE TABLE `ca_adverting_material` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `org_id` bigint(20) DEFAULT NULL COMMENT '所属组织ID',
  `org_tag` varchar(100) DEFAULT NULL COMMENT '组织标志',
  `name` varchar(255) DEFAULT NULL COMMENT '素材名称',
  `advertiser_resource_url` varchar(255) DEFAULT NULL COMMENT '广告主云盘地址',
  `advertiser_resource_password` varchar(255) DEFAULT NULL COMMENT '广告主云盘密码',
  `assistant_resource_url` varchar(255) DEFAULT NULL COMMENT '商务人员主云盘地址',
  `assistant_resource_password` varchar(255) DEFAULT NULL COMMENT '商务人员云盘密码',
  `file_url` varchar(255) DEFAULT NULL COMMENT '素材url',
  `del_flag` char(1) DEFAULT 0 COMMENT '删除状态（0-未删除，1-已删除）',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `note` text COMMENT '说明 备注',
  PRIMARY KEY (`id`),
  UNIQUE (`org_id`)
) ENGINE=InnoDB AUTO_INCREMENT=4 DEFAULT CHARSET=utf8;

-- ----------------------------
-- Table structure for ca_adverting_plan
-- ----------------------------
CREATE TABLE `ca_adverting_plan` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `org_id` bigint(20) DEFAULT NULL COMMENT '所属组织ID',
  `org_tag` varchar(100) DEFAULT NULL COMMENT '组织标志',
  `film_id` bigint(20) DEFAULT NULL COMMENT '影片id(可以为空)',
  `advertiser_id` bigint(20) NOT NULL COMMENT '广告主id',
  `assistant_id` bigint(20) NOT NULL COMMENT '店小二id',
  `plan_number` varchar(50) NOT NULL COMMENT '计划编号',
  `name` varchar(255) DEFAULT NULL COMMENT '广告名称',
  `budget` decimal(10,2) DEFAULT NULL COMMENT '广告预算',
  `time_slot` varchar(255) DEFAULT NULL COMMENT '广告播放时间段（一分钟内、1-3分钟、3分钟后）',
  `release_type` varchar(50) DEFAULT NULL COMMENT '广告投放类型(贴片， 按场次)',
  `release_start_time` datetime DEFAULT NULL COMMENT '投放开始日期',
  `release_end_time` datetime DEFAULT NULL COMMENT '投放结束日期',
  `type` varchar(50) DEFAULT NULL COMMENT '广告类型',
  `duration` smallint(6) DEFAULT NULL COMMENT '广告时长',
  `district` varchar(255) DEFAULT NULL COMMENT '已选区域',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `apply_time` datetime DEFAULT NULL COMMENT '申请时间',
  `note` text COMMENT '说明 备注',
  `status` varchar(50) DEFAULT NULL COMMENT '广告计划状态（待审核、已审核、已下单、已拒绝）',
  `reason` text COMMENT '拒绝原因',
  PRIMARY KEY (`id`),
  UNIQUE (`org_id`,`plan_number`)
) ENGINE=InnoDB AUTO_INCREMENT=5 DEFAULT CHARSET=utf8;


-- ----------------------------
-- Table structure for ca_advertiser
-- ----------------------------
DROP TABLE IF EXISTS `ca_advertiser`;
CREATE TABLE `ca_advertiser` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `company_name` varchar(50) NOT NULL COMMENT '公司名',
  `contact_name` varchar(20) NOT NULL COMMENT '联系人名字',
  `contact_phone` varchar(20) NOT NULL COMMENT '联系人电话',
  `contact_id` bigint(20) DEFAULT NULL COMMENT '联系人id  有id的话按id的信息来 为空按照上面的字段为主',
  `balance` decimal(10,2) DEFAULT '0.00' COMMENT '金额',
  `come_from` int(10) DEFAULT '0' COMMENT '来源 0-系统创建 1-用户注册',
  `status` varchar(20) DEFAULT 'PENDING_APPROVAL' COMMENT '状态   PASS-已审核 PENDING_APPROVAL-待审核 REFUSE-已拒绝',
  `address` varchar(255) DEFAULT NULL COMMENT '所在地区',
  `assistant_id` bigint(20) DEFAULT NULL COMMENT '店小二id',
  `org_id` bigint(20) NOT NULL,
  `login_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '最近登录时间',
  `created_time` datetime DEFAULT CURRENT_TIMESTAMP,
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  `note` text COMMENT '说明 备注',
  PRIMARY KEY (`id`),
  UNIQUE (`org_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COMMENT='广告主表';

-- ----------------------------
-- Table structure for ca_cinema
-- ----------------------------
DROP TABLE IF EXISTS `ca_cinema`;
CREATE TABLE `ca_cinema` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `name` varchar(60) NOT NULL COMMENT '影院名称',
  `province` varchar(20) NOT NULL COMMENT '所在省',
  `city` varchar(20) NOT NULL COMMENT '所在城市',
  `area` varchar(60) DEFAULT NULL COMMENT '地区，例如：  华北地区',
  `line_id` int(10) NOT NULL COMMENT '所属影线',
  `qualification_number` varchar(50) NOT NULL COMMENT '专资编号',
  `room_number` int(10) DEFAULT '0' COMMENT '影厅数',
  `seat_number` int(10) DEFAULT '0' COMMENT '总座位数',
  `contact_name` varchar(20) NOT NULL COMMENT '联系人名字',
  `contact` varchar(20) NOT NULL COMMENT '联系电话',
  `business_area` varchar(30) NOT NULL COMMENT '所属商圈',
  `address` varchar(255) NOT NULL COMMENT '详细地址',
  `org_id` bigint(20) NOT NULL,
  `note` text COMMENT '备注 说明',
  `created_time` datetime DEFAULT CURRENT_TIMESTAMP,
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  `line_name` varchar(60) NOT NULL COMMENT '影线名称',
  `pcd_id` bigint(20) DEFAULT NULL COMMENT '所在省市的pcdid',
  `district` varchar(20) DEFAULT NULL COMMENT '市区',
  `city_level` varchar(20) DEFAULT '一线城市' COMMENT '城市级别',
  `assistant_id` bigint(20) DEFAULT NULL COMMENT '商务id',
  PRIMARY KEY (`id`),
  UNIQUE (`org_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8;

-- ----------------------------
-- Table structure for ca_cinema_line
-- ----------------------------
DROP TABLE IF EXISTS `ca_cinema_line`;
CREATE TABLE `ca_cinema_line` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `name` varchar(50) NOT NULL COMMENT '影线名称',
  `org_id` bigint(20) NOT NULL,
  `created_time` datetime DEFAULT CURRENT_TIMESTAMP,
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  `note` text COMMENT '说明 备注',
  PRIMARY KEY (`id`),
  UNIQUE (`org_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COMMENT='影线表';

-- ----------------------------
-- Table structure for ca_film
-- ----------------------------
DROP TABLE IF EXISTS `ca_film`;
CREATE TABLE `ca_film` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `org_id` bigint(20) DEFAULT NULL COMMENT '所属组织ID',
  `org_tag` varchar(100) DEFAULT NULL COMMENT '组织标志',
  `name` varchar(255) NOT NULL COMMENT '影片名称',
  `manufacture_areas` varchar(255) NOT NULL COMMENT '出品地区',
  `cover` varchar(255) NOT NULL COMMENT '影片封面',
  `producer` varchar(255) NOT NULL COMMENT '影片出品方',
  `film_code` varchar(50) NOT NULL COMMENT '影片编号',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`),
  UNIQUE (`org_id`)
) ENGINE=InnoDB AUTO_INCREMENT=2 DEFAULT CHARSET=utf8;

-- ----------------------------
-- Table structure for ca_film_schedule
-- ----------------------------
DROP TABLE IF EXISTS `ca_film_schedule`;
CREATE TABLE `ca_film_schedule` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `org_id` bigint(20) DEFAULT NULL COMMENT '所属组织ID',
  `org_tag` varchar(100) DEFAULT NULL COMMENT '组织标志',
  `film_id` bigint(20) NOT NULL COMMENT '影片id',
  `film_name` varchar(100) NOT NULL COMMENT '影片名称',
  `manufacture_areas` varchar(255) NOT NULL COMMENT '出品地区',
  `producer` varchar(255) NOT NULL COMMENT '影片出品方',
  `film_start_time` datetime DEFAULT NULL COMMENT '播放开始时间',
  `film_end_time` datetime DEFAULT NULL COMMENT '播放结束时间',
  `status` varchar(50) NOT NULL COMMENT '上映状态（未上映，上映中，已上映）',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`),
  UNIQUE (`org_id`)
) ENGINE=InnoDB AUTO_INCREMENT=2 DEFAULT CHARSET=utf8;

-- ----------------------------
-- Table structure for ca_order_task
-- ----------------------------
DROP TABLE IF EXISTS `ca_order_task`;
CREATE TABLE `ca_order_task` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `task_number` varchar(255) DEFAULT NULL COMMENT '子订单编号',
  `org_id` bigint(20) DEFAULT NULL COMMENT '所属组织ID',
  `org_tag` varchar(100) DEFAULT NULL COMMENT '组织标志',
  `planning_order_id` bigint(20) NOT NULL COMMENT '总订单id',
  `type` varchar(50) DEFAULT NULL COMMENT '广告类型(贴片， 按场次)',
  `film_id` bigint(20) DEFAULT NULL COMMENT '影片id(可以为空)',
  `film_start_date` datetime DEFAULT NULL COMMENT '排期播放开始日期',
  `film_end_date` datetime DEFAULT NULL COMMENT '排期播放结束日期',
  `cinema_id` bigint(20) DEFAULT NULL COMMENT '影院id',
  `report_file_url` varchar(255) DEFAULT NULL COMMENT '子订单结案文件url',
  `report_file_name` varchar(255) DEFAULT NULL COMMENT '子订单结案文件名称',
  `status` varchar(50) DEFAULT NULL COMMENT '订单状态（待投放、投放中、投放结束、已结案、已结算 ）',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  PRIMARY KEY (`id`),
  UNIQUE (`org_id`,`task_number`)
) ENGINE=InnoDB AUTO_INCREMENT=2 DEFAULT CHARSET=utf8;


-- ----------------------------
-- Table structure for ca_order_task_history
-- ----------------------------
DROP TABLE IF EXISTS `ca_order_task_history`;
CREATE TABLE `ca_order_task_history` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `order_task_id` bigint(20) NOT NULL COMMENT '子订单id',
  `operator` bigint(20) DEFAULT NULL COMMENT '执行人id',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `film_name` varchar(100) DEFAULT NULL COMMENT '影片名',
  `film_id` bigint(20) NOT NULL COMMENT '影片id',
  `from_film_start_date` datetime DEFAULT NULL COMMENT '排期播放开始日期',
  `from_film_end_date` datetime DEFAULT NULL COMMENT '排期播放结束日期',
  `to_film_start_date` datetime DEFAULT NULL COMMENT '排期播放开始日期',
  `to_film_end_date` datetime DEFAULT NULL COMMENT '排期播放结束日期',
  `from_duration` smallint(6) DEFAULT NULL COMMENT '广告时长 // 秒',
  `to_duration` smallint(6) DEFAULT NULL COMMENT '广告时长 // 秒',
  `from_round` smallint(6) DEFAULT NULL COMMENT '场次',
  `to_round` smallint(6) DEFAULT NULL COMMENT '场次',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=3 DEFAULT CHARSET=utf8;

-- ----------------------------
-- Table structure for ca_order_task_schedule
-- ----------------------------
DROP TABLE IF EXISTS `ca_order_task_schedule`;
CREATE TABLE `ca_order_task_schedule` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `order_task_id` bigint(20) NOT NULL COMMENT '子订单id',
  `film_name` varchar(100) DEFAULT NULL COMMENT '影片名',
  `status` varchar(50) DEFAULT NULL COMMENT '影片投放状态（未投放，已投放，已拒绝）',
  `film_start_date` datetime DEFAULT NULL COMMENT '排期播放开始日期',
  `film_end_date` datetime DEFAULT NULL COMMENT '排期播放结束日期',
  `round` smallint(6) DEFAULT NULL COMMENT '场次 (每天)',
  `room_number` smallint(6) DEFAULT NULL COMMENT '影厅数',
  `cast_show_time` datetime DEFAULT NULL COMMENT '投放时间 // 具体时间',
  `duration` smallint(6) DEFAULT NULL COMMENT '广告时长 // 秒',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=3 DEFAULT CHARSET=utf8;

-- ----------------------------
-- Table structure for ca_plan_material
-- ----------------------------
DROP TABLE IF EXISTS `ca_plan_material`;
CREATE TABLE `ca_plan_material` (
  `id` bigint(20) NOT NULL,
  `plan_id` bigint(20) NOT NULL COMMENT '广告计划id',
  `material_id` bigint(20) DEFAULT NULL COMMENT '广告素材id',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8;

-- ----------------------------
-- Table structure for ca_planning_order
-- ----------------------------
DROP TABLE IF EXISTS `ca_planning_order`;
CREATE TABLE `ca_planning_order` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `org_id` bigint(20) DEFAULT NULL COMMENT '所属组织ID',
  `org_tag` varchar(100) DEFAULT NULL COMMENT '组织标志',
  `plan_id` bigint(20) NOT NULL COMMENT '广告计划id',
  `order_number` varchar(255) NOT NULL COMMENT '订单编号',
  `fee` decimal(10,2) DEFAULT NULL COMMENT '预计最大预算',
  `release_start_time` datetime DEFAULT NULL COMMENT '投放开始日期',
  `release_end_time` datetime DEFAULT NULL COMMENT '投放结束日期',
  `status` varchar(50) DEFAULT NULL COMMENT '订单状态（执行中、已作废、执行完毕）',
  `advertiser_id` bigint(20) NOT NULL COMMENT '广告主id',
  `assistant_id` bigint(20) NOT NULL COMMENT '店小二id',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `report_file_url` varchar(255) DEFAULT NULL COMMENT '订单结案文件url',
  `report_file_name` varchar(255) DEFAULT NULL COMMENT '订单结案文件名称',
  PRIMARY KEY (`id`),
  UNIQUE (`org_id`,`order_number`)
) ENGINE=InnoDB AUTO_INCREMENT=4 DEFAULT CHARSET=utf8;

DROP TABLE IF EXISTS `ca_billing_strategy`;
CREATE TABLE `ca_billing_strategy` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `city_level` varchar(255) DEFAULT NULL COMMENT '城市级别',
  `box_office` varchar(255) DEFAULT NULL COMMENT '票房级别',
  `time_slot` varchar(255) DEFAULT NULL COMMENT '广告位（时间段）',
  `price` decimal(10,2) DEFAULT NULL COMMENT '单价',
  `retail_price` decimal(10,2) DEFAULT NULL COMMENT '刊例价（零售价）',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime DEFAULT NULL  COMMENT '更新时间',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;


-- ----------------------------
-- Table structure for pcd
-- ----------------------------
DROP TABLE IF EXISTS `pcd`;
CREATE TABLE `pcd` (
  `id` bigint(20) NOT NULL,
  `name` varchar(50) NOT NULL,
  `type` varchar(50) NOT NULL,
  `pid` bigint(20) DEFAULT NULL,
  PRIMARY KEY (`id`),
  KEY `pid` (`pid`),
  CONSTRAINT `pcd_ibfk_1` FOREIGN KEY (`pid`) REFERENCES `pcd` (`id`) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8;

-- ----------------------------
-- Table structure for sys_perm
-- ----------------------------
DROP TABLE IF EXISTS `sys_perm`;
CREATE TABLE `sys_perm` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键id',
  `group_id` bigint(20) DEFAULT NULL COMMENT '权限所属组',
  `identifier` varchar(50) NOT NULL COMMENT '权限值',
  `name` varchar(50) DEFAULT NULL COMMENT '权限名',
  `tag` smallint(6) DEFAULT '0' COMMENT '标签，0：普通权限，1：菜单',
  PRIMARY KEY (`id`),
  KEY `group_id` (`group_id`),
  CONSTRAINT `sys_perm_ibfk_1` FOREIGN KEY (`group_id`) REFERENCES `sys_perm_group` (`id`) ON DELETE CASCADE
) ENGINE=InnoDB AUTO_INCREMENT=1012573379300782091 DEFAULT CHARSET=utf8;


-- ----------------------------
-- Table structure for sys_perm_group
-- ----------------------------
DROP TABLE IF EXISTS `sys_perm_group`;
CREATE TABLE `sys_perm_group` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键id',
  `org_id` bigint(20) NOT NULL COMMENT '资源隔离字段',
  `pid` bigint(20) DEFAULT NULL COMMENT '父部门id',
  `identifier` varchar(50) NOT NULL COMMENT '标识符',
  `name` varchar(50) DEFAULT NULL COMMENT '名称',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=876708082437197912 DEFAULT CHARSET=utf8;

-- ----------------------------
-- Table structure for sys_role
-- ----------------------------
DROP TABLE IF EXISTS `sys_role`;
CREATE TABLE `sys_role` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键id',
  `org_id` bigint(20) NOT NULL,
  `sort_order` int(11) NOT NULL DEFAULT '1' COMMENT '排序号',
  `pid` bigint(20) DEFAULT NULL,
  `name` varchar(255) DEFAULT NULL,
  `tips` varchar(255) DEFAULT NULL,
  `version` int(11) DEFAULT NULL,
  `delete_flag` int(11) NOT NULL DEFAULT '1',
  PRIMARY KEY (`id`),
  UNIQUE KEY `org_id` (`org_id`,`name`),
  CONSTRAINT `sys_role_ibfk_1` FOREIGN KEY (`org_id`) REFERENCES `t_sys_org` (`id`) ON DELETE CASCADE
) ENGINE=InnoDB AUTO_INCREMENT=876708082437197827 DEFAULT CHARSET=utf8;


-- ----------------------------
-- Table structure for sys_role_perm
-- ----------------------------
DROP TABLE IF EXISTS `sys_role_perm`;
CREATE TABLE `sys_role_perm` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键id',
  `perm_id` bigint(20) DEFAULT NULL,
  `role_id` bigint(20) DEFAULT NULL,
  PRIMARY KEY (`id`),
  KEY `role_id` (`role_id`),
  KEY `perm_id` (`perm_id`),
  CONSTRAINT `sys_role_perm_ibfk_1` FOREIGN KEY (`role_id`) REFERENCES `sys_role` (`id`) ON DELETE CASCADE,
  CONSTRAINT `sys_role_perm_ibfk_2` FOREIGN KEY (`perm_id`) REFERENCES `sys_perm` (`id`) ON DELETE CASCADE
) ENGINE=InnoDB AUTO_INCREMENT=876708082437197944 DEFAULT CHARSET=utf8;

-- ----------------------------
-- Table structure for sys_role_perm_group
-- ----------------------------
DROP TABLE IF EXISTS `sys_role_perm_group`;
CREATE TABLE `sys_role_perm_group` (
  `id` bigint(20) NOT NULL,
  `perm_group_id` bigint(20) NOT NULL,
  `role_id` bigint(20) NOT NULL,
  PRIMARY KEY (`id`),
  UNIQUE KEY `role_id` (`role_id`,`perm_group_id`),
  KEY `role_id_2` (`role_id`),
  KEY `perm_group_id` (`perm_group_id`),
  CONSTRAINT `sys_role_perm_group_ibfk_1` FOREIGN KEY (`role_id`) REFERENCES `sys_role` (`id`) ON DELETE CASCADE,
  CONSTRAINT `sys_role_perm_group_ibfk_2` FOREIGN KEY (`perm_group_id`) REFERENCES `sys_perm_group` (`id`) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8;

-- ----------------------------
-- Table structure for sys_user_role
-- ----------------------------
DROP TABLE IF EXISTS `sys_user_role`;
CREATE TABLE `sys_user_role` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键id',
  `user_id` bigint(20) NOT NULL,
  `role_id` bigint(20) NOT NULL,
  PRIMARY KEY (`id`),
  UNIQUE KEY `role_id` (`role_id`,`user_id`),
  KEY `user_id` (`user_id`),
  CONSTRAINT `sys_user_role_ibfk_1` FOREIGN KEY (`user_id`) REFERENCES `t_sys_user` (`id`) ON DELETE CASCADE,
  CONSTRAINT `sys_user_role_ibfk_2` FOREIGN KEY (`role_id`) REFERENCES `sys_role` (`id`) ON DELETE CASCADE
) ENGINE=InnoDB AUTO_INCREMENT=876708082437197831 DEFAULT CHARSET=utf8;

-- ----------------------------
-- Table structure for t_config_field
-- ----------------------------
DROP TABLE IF EXISTS `t_config_field`;
CREATE TABLE `t_config_field` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `field` varchar(100) NOT NULL COMMENT '领域',
  `group_id` bigint(20) NOT NULL COMMENT '所属分组',
  `lang` varchar(8) DEFAULT NULL COMMENT '区分语言',
  `name` varchar(26) NOT NULL COMMENT '配置名称',
  `value` text COMMENT '值',
  `data_type` varchar(26) DEFAULT NULL COMMENT '值类型',
  `description` text COMMENT '配置描述',
  `org_id` bigint(20) NOT NULL COMMENT '资源隔离字段',
  PRIMARY KEY (`id`),
  UNIQUE KEY `field` (`field`,`lang`,`org_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8;

-- ----------------------------
-- Table structure for t_config_field_group
-- ----------------------------
DROP TABLE IF EXISTS `t_config_field_group`;
CREATE TABLE `t_config_field_group` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `pid` bigint(20) DEFAULT NULL COMMENT '上级分组id',
  `lang` varchar(8) DEFAULT NULL COMMENT '区分语言',
  `name` varchar(26) NOT NULL COMMENT '分组名称',
  `comment` text COMMENT '分组描述',
  `sort` int(11) DEFAULT NULL COMMENT '排序',
  `type` varchar(26) DEFAULT NULL COMMENT '类型(区分不同分组)',
  `org_id` bigint(20) NOT NULL COMMENT '资源隔离字段',
  PRIMARY KEY (`id`),
  UNIQUE KEY `lang` (`lang`,`name`,`type`,`org_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8;

-- ----------------------------
-- Table structure for t_config_field_item
-- ----------------------------
DROP TABLE IF EXISTS `t_config_field_item`;
CREATE TABLE `t_config_field_item` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `field` varchar(100) NOT NULL COMMENT '领域',
  `lang` varchar(8) DEFAULT NULL COMMENT '区分语言',
  `name` varchar(26) DEFAULT NULL COMMENT '独立语言名称',
  `value` text COMMENT '值',
  `org_id` bigint(20) NOT NULL COMMENT '资源隔离字段',
  PRIMARY KEY (`id`),
  UNIQUE KEY `lang` (`lang`,`name`,`org_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8;

-- ----------------------------
-- Table structure for t_config_global
-- ----------------------------
DROP TABLE IF EXISTS `t_config_global`;
CREATE TABLE `t_config_global` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `lang` varchar(8) NOT NULL COMMENT '选定的语言',
  `selected` smallint(6) DEFAULT '0' COMMENT '选定的语言',
  `org_id` bigint(20) NOT NULL COMMENT '资源隔离字段',
  PRIMARY KEY (`id`),
  UNIQUE KEY `lang` (`lang`,`org_id`)
) ENGINE=InnoDB AUTO_INCREMENT=5 DEFAULT CHARSET=utf8;

-- ----------------------------
-- Table structure for t_operation_log
-- ----------------------------
DROP TABLE IF EXISTS `t_operation_log`;
CREATE TABLE `t_operation_log` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT 'id',
  `org_id` bigint(20) DEFAULT '0' COMMENT '组织id',
  `log_type` varchar(50) DEFAULT NULL COMMENT '日志类型',
  `log_name` varchar(200) DEFAULT NULL COMMENT '日志名称',
  `user_id` bigint(20) DEFAULT NULL COMMENT '操作用户ID',
  `user_name` varchar(200) DEFAULT NULL COMMENT '操作用户名称',
  `target_id` bigint(20) DEFAULT NULL COMMENT '[未知]',
  `target_type` varchar(50) DEFAULT NULL COMMENT '[未知]',
  `class_name` varchar(200) DEFAULT NULL COMMENT '操作类名称',
  `method` varchar(200) DEFAULT NULL COMMENT '操作方法名称',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '日志创建时间',
  `result` varchar(200) DEFAULT NULL COMMENT '操作结果',
  `message` text COMMENT '附带信息',
  `module` varchar(100) DEFAULT NULL COMMENT '模块',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8;

-- ----------------------------
-- Table structure for t_org_user_relation
-- ----------------------------
DROP TABLE IF EXISTS `t_org_user_relation`;
CREATE TABLE `t_org_user_relation` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键id',
  `user_id` bigint(20) NOT NULL COMMENT '员工ID',
  `org_position` varchar(100) NOT NULL COMMENT '职位(职称)',
  `org_id` bigint(20) NOT NULL COMMENT '组织id',
  `position_id` bigint(20) NOT NULL COMMENT '职位id',
  `is_leader` smallint(6) NOT NULL DEFAULT '0' COMMENT '是否是管理员',
  `is_primary` smallint(6) NOT NULL DEFAULT '0' COMMENT '是否为主要的',
  PRIMARY KEY (`id`),
  UNIQUE KEY `user_id` (`user_id`,`org_id`)
) ENGINE=InnoDB AUTO_INCREMENT=16 DEFAULT CHARSET=utf8;

-- ----------------------------
-- Table structure for t_server_org
-- ----------------------------
DROP TABLE IF EXISTS `t_server_org`;
CREATE TABLE `t_server_org` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键id',
  `server_name` varchar(255) NOT NULL COMMENT '域名',
  `org_id` bigint(20) DEFAULT NULL COMMENT '部门 id ',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间，可理解为注册时间',
  PRIMARY KEY (`id`),
  UNIQUE KEY `server_name` (`server_name`,`org_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8;

-- ----------------------------
-- Table structure for t_stock_images
-- ----------------------------
DROP TABLE IF EXISTS `t_stock_images`;
CREATE TABLE `t_stock_images` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `url` varchar(255) NOT NULL COMMENT 'images address',
  `stock_id` bigint(20) NOT NULL COMMENT 'owner id',
  `stock_type` varchar(20) NOT NULL COMMENT 'owner type:like product/member and etc...',
  `image_name` varchar(100) DEFAULT NULL COMMENT 'owner type:like product/member and etc...',
  `image_note` varchar(255) DEFAULT NULL COMMENT 'owner type:like product/member and etc...',
  `is_primary` smallint(5) DEFAULT '0' COMMENT 'is primary,0 means not ,1 means primary ',
  `create_time` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT 'upload time',
  PRIMARY KEY (`id`),
  UNIQUE KEY `url` (`url`,`stock_id`,`stock_type`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8;

-- ----------------------------
-- Table structure for t_stock_tag
-- ----------------------------
DROP TABLE IF EXISTS `t_stock_tag`;
CREATE TABLE `t_stock_tag` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `tag_name` varchar(50) NOT NULL COMMENT 'tag name',
  `sort_order` smallint(6) NOT NULL DEFAULT '1' COMMENT 'sort value',
  `tag_type` varchar(50) DEFAULT NULL COMMENT 'tag type: like product or member or article and etc...',
  `is_primary` smallint(5) DEFAULT '0' COMMENT 'is primary,0 means not ,1 means primary ',
  PRIMARY KEY (`id`),
  UNIQUE KEY `tag_name` (`tag_name`,`tag_type`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8;

-- ----------------------------
-- Table structure for t_stock_tag_relation
-- ----------------------------
DROP TABLE IF EXISTS `t_stock_tag_relation`;
CREATE TABLE `t_stock_tag_relation` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `tag_id` bigint(20) NOT NULL COMMENT 'tag name',
  `stock_id` bigint(20) NOT NULL COMMENT 'tag value',
  `stock_type` varchar(50) NOT NULL COMMENT 'type: like product or member or article and etc...',
  `create_time` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT 'create time',
  PRIMARY KEY (`id`),
  UNIQUE KEY `tag_id` (`tag_id`,`stock_id`,`stock_type`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8;

-- ----------------------------
-- Table structure for t_sys_org
-- ----------------------------
DROP TABLE IF EXISTS `t_sys_org`;
CREATE TABLE `t_sys_org` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键id',
  `pid` bigint(20) DEFAULT NULL COMMENT '父部门id',
  `name` varchar(60) NOT NULL COMMENT '部门名称',
  `org_code` varchar(50) DEFAULT NULL COMMENT '部门编号',
  `full_name` varchar(128) DEFAULT NULL COMMENT '部门全称',
  `node_level` int(11) NOT NULL DEFAULT '0' COMMENT '所在层级 (0,1,2)',
  `left_num` int(11) NOT NULL DEFAULT '1' COMMENT '左下标',
  `right_num` int(11) NOT NULL DEFAULT '2' COMMENT '右下标',
  `note` text COMMENT '部门描述',
  `status` varchar(26) NOT NULL DEFAULT 'NORMAL' COMMENT '状态',
  `org_type` smallint(6) NOT NULL DEFAULT '0' COMMENT '默认 org_type = 1 时信息为租户，非租户 org_type = 0 ,platform org_type = 2',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `update_time` datetime DEFAULT NULL ON UPDATE CURRENT_TIMESTAMP,
  PRIMARY KEY (`id`),
  UNIQUE KEY `pid` (`pid`,`name`),
  UNIQUE KEY `org_code` (`org_code`)
) ENGINE=InnoDB AUTO_INCREMENT=100000000000000051 DEFAULT CHARSET=utf8;

-- ----------------------------
-- Table structure for t_sys_position
-- ----------------------------
DROP TABLE IF EXISTS `t_sys_position`;
CREATE TABLE `t_sys_position` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `name` varchar(20) NOT NULL COMMENT '职位名称',
  `pos_code` varchar(20) NOT NULL COMMENT '职位代码',
  `org_id` bigint(20) NOT NULL COMMENT '职位所属部门id',
  `note` text COMMENT '职位描述',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=5 DEFAULT CHARSET=utf8;


-- ----------------------------
-- Table structure for t_sys_user
-- ----------------------------
DROP TABLE IF EXISTS `t_sys_user`;
CREATE TABLE `t_sys_user` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键id',
  `avatar` varchar(255) DEFAULT NULL COMMENT '头像',
  `account` varchar(100) NOT NULL COMMENT '账号(登录账号)',
  `org_id` bigint(20) DEFAULT NULL COMMENT '部门 id ',
  `openid` varchar(100) DEFAULT NULL COMMENT '第三方授权ID',
  `password` varchar(100) DEFAULT NULL COMMENT '密码MD5值',
  `salt` varchar(45) DEFAULT NULL COMMENT '盐值',
  `name` varchar(45) DEFAULT NULL COMMENT '昵称',
  `birthday` datetime DEFAULT NULL COMMENT '生日',
  `sex` int(11) DEFAULT NULL COMMENT '性别',
  `email` varchar(45) DEFAULT NULL COMMENT '邮箱',
  `email_validated` smallint(6) NOT NULL DEFAULT '0' COMMENT '邮箱是否验证，默认 0-未验证,1-验证',
  `phone` varchar(45) DEFAULT NULL COMMENT '电话',
  `status` int(11) DEFAULT '1' COMMENT '状态',
  `createtime` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间，可理解为注册时间',
  `version` int(11) DEFAULT NULL COMMENT '版本',
  `delete_flag` int(11) NOT NULL DEFAULT '1' COMMENT '逻辑删除字段',
  `is_app_user` int(11) NOT NULL DEFAULT '0' COMMENT '是否为APP 用户 ,已过时',
  `password_reset` int(11) NOT NULL DEFAULT '0' COMMENT '重置密码',
  `user_type` int(11) DEFAULT '0' COMMENT '用户类型 0-默认-平台用户(传统用户，隔离在租户下) 1-组织管理人 2-个人用户 101-管理员（租户管理员 自动跳过权限检查） 102-观察者用户 所有看的权限',
  `tenant_org_id` bigint(20) DEFAULT NULL COMMENT '租户id',
  `extra_user_type` int(11) DEFAULT '0' COMMENT '可以有多种隔离方式的用户类型 1-测试用户（自动分配所有权限只适用于测试用户） 2-运维人员',
  PRIMARY KEY (`id`),
  UNIQUE KEY `email` (`email`),
  UNIQUE KEY `phone` (`phone`),
  UNIQUE KEY `account` (`account`,`org_id`)
) ENGINE=InnoDB AUTO_INCREMENT=876708082437197832 DEFAULT CHARSET=utf8;

-- ----------------------------
-- Table structure for t_tenant
-- ----------------------------
DROP TABLE IF EXISTS `t_tenant`;
CREATE TABLE `t_tenant` (
  `id` bigint(11) unsigned NOT NULL AUTO_INCREMENT,
  `name` varchar(50) NOT NULL DEFAULT '' COMMENT '租户名',
  `org_id` bigint(11) NOT NULL COMMENT 'orgId',
  `app_id` bigint(20) DEFAULT NULL COMMENT 'appId',
  `domain` varchar(50) DEFAULT NULL COMMENT '域名',
  `status` tinyint(1) NOT NULL DEFAULT '0' COMMENT '0 -> 停用, 1-> 启动',
  `start_time` datetime DEFAULT NULL COMMENT '上次启动的时间',
  `logo` varchar(50) DEFAULT NULL COMMENT '租户标志',
  `title` varchar(50) DEFAULT NULL COMMENT '租户标题',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=49 DEFAULT CHARSET=utf8;

