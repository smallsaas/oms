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
DROP TABLE IF EXISTS `ca_adverting_material`;
CREATE TABLE `ca_adverting_material` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `org_id` bigint(20) DEFAULT NULL COMMENT '所属组织ID',
  `org_tag` varchar(100) DEFAULT NULL COMMENT '组织标志',
  `name` varchar(255) NOT NULL COMMENT '素材名称',
  `advertiser_resource_url` varchar(255) DEFAULT NULL COMMENT '广告主云盘地址',
  `advertiser_resource_password` varchar(255) DEFAULT NULL COMMENT '广告主云盘密码',
  `assistant_resource_url` varchar(255) DEFAULT NULL COMMENT '商务人员主云盘地址',
  `assistant_resource_password` varchar(255) DEFAULT NULL COMMENT '商务人员云盘密码',
  `file_url` varchar(255) DEFAULT NULL COMMENT '素材url',
  `another_resource_url` varchar(255) DEFAULT NULL COMMENT '其他方式',
  `del_flag` char(1) DEFAULT 0 COMMENT '删除状态（0-未删除，1-已删除）',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
   `assistant_id` bigint(20) DEFAULT NULL COMMENT '店小二id',
   `assistant_business_id` bigint(20) DEFAULT NULL COMMENT '商务id',
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `note` text COMMENT '说明 备注',
  PRIMARY KEY (`id`),
  UNIQUE (`org_id`, `name`),
  UNIQUE (`org_id`, `file_url`)
) ENGINE=InnoDB AUTO_INCREMENT=4 DEFAULT CHARSET=utf8;

-- ----------------------------
-- Table structure for ca_adverting_plan
-- ----------------------------
DROP TABLE IF EXISTS `ca_adverting_plan`;
CREATE TABLE `ca_adverting_plan` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `org_id` bigint(20) DEFAULT NULL COMMENT '所属组织ID',
  `org_tag` varchar(100) DEFAULT NULL COMMENT '组织标志',
  `film_id` bigint(20) DEFAULT NULL COMMENT '影片id(可以为空)',
  `advertiser_id` bigint(20) NOT NULL COMMENT '广告主id',
  `assistant_id` bigint(20) NOT NULL COMMENT '店小二id',
  `plan_number` varchar(50) NOT NULL COMMENT '计划编号',
  `name` varchar(255) NOT NULL COMMENT '广告名称',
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
  `status` varchar(50) NOT NULL COMMENT '广告计划状态（待审核、已审核、已下单、已拒绝）',
  `reason` text COMMENT '拒绝原因',
  PRIMARY KEY (`id`),
  UNIQUE (`org_id`,`plan_number`)
) ENGINE=InnoDB AUTO_INCREMENT=5 DEFAULT CHARSET=utf8;


-- ----------------------------
-- Table structure for ca_film
-- ----------------------------
DROP TABLE IF EXISTS `ca_film`;
CREATE TABLE `ca_film` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `name` varchar(255) NOT NULL COMMENT '影片名称',
  `manufacture_areas` varchar(255) NOT NULL COMMENT '出品地区',
  `cover` varchar(255) DEFAULT NULL COMMENT '影片封面',
  `producer` varchar(255) DEFAULT NULL COMMENT '影片出品方',
  `film_code` varchar(50) DEFAULT NULL COMMENT '影片编号',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`),
  UNIQUE (`name`)
) ENGINE=InnoDB AUTO_INCREMENT=2 DEFAULT CHARSET=utf8;

-- ----------------------------
-- Table structure for ca_film_schedule
-- ----------------------------
DROP TABLE IF EXISTS `ca_film_schedule`;
CREATE TABLE `ca_film_schedule` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `film_id` bigint(20) DEFAULT NULL COMMENT '影片id',
  `film_name` varchar(100) NOT NULL COMMENT '影片名称',
  `manufacture_areas` varchar(255) NOT NULL COMMENT '出品地区',
  `producer` varchar(255) NOT NULL COMMENT '影片出品方',
  `film_start_time` datetime DEFAULT NULL COMMENT '播放开始时间',
  `film_end_time` datetime DEFAULT NULL COMMENT '播放结束时间',
  `status` varchar(50) DEFAULT NULL COMMENT '上映状态（TO_BE_RELEASE(未上映)，BEING_RELEASE(上映中)，ALREADY_RELEASED(下架)）',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=2 DEFAULT CHARSET=utf8;

-- ----------------------------
-- Table structure for ca_order_task
-- ----------------------------
DROP TABLE IF EXISTS `ca_order_task`;
CREATE TABLE `ca_order_task` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `task_number` varchar(255) NOT NULL COMMENT '子订单编号',
  `org_id` bigint(20) DEFAULT NULL COMMENT '所属组织ID',
  `org_tag` varchar(100) DEFAULT NULL COMMENT '组织标志',
  `advertiser_id` bigint(20) NOT NULL COMMENT '广告主id',
  `assistant_id` bigint(20) NOT NULL COMMENT '店小二id',
  `plan_id` bigint(20) NOT NULL COMMENT '广告计划id',
  `planning_order_id` bigint(20) NOT NULL COMMENT '总订单id',
  `release_type` varchar(50) DEFAULT NULL COMMENT '广告投放类型(贴片， 按场次)',
  `film_id` bigint(20) DEFAULT NULL COMMENT '影片id(可以为空)',
  `film_start_date` datetime DEFAULT NULL COMMENT '排期播放开始日期',
  `film_end_date` datetime DEFAULT NULL COMMENT '排期播放结束日期',
  `cinema_id` bigint(20) DEFAULT NULL COMMENT '影院id',
  `round` smallint(6) DEFAULT NULL COMMENT '场次',
  `time_slot` varchar(255) NULL COMMENT '广告播放时间段（一分钟内、1-3分钟、3分钟后）',
  `report_file_url` varchar(255) DEFAULT NULL COMMENT '子订单结案文件url',
  `report_file_name` varchar(255) DEFAULT NULL COMMENT '子订单结案文件名称',
  `status` varchar(50)  NOT NULL COMMENT '订单状态（待投放、投放中、投放结束、已结案、已结算 ）',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `room_number` int(10) NULL DEFAULT 0 COMMENT '影厅数',
  `budget` decimal(10,2) DEFAULT NULL COMMENT '子订单预算',
  `reason` varchar(255) DEFAULT NULL COMMENT '拒绝原因',
  `start_alarm` char(1) NOT NULL DEFAULT 0 COMMENT '投放开始时间提醒',
  `end_alarm` char(1) NOT NULL DEFAULT 0 COMMENT '投放结束时间提醒',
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
  `film_id` bigint(20) DEFAULT NULL COMMENT '影片id',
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
  `status` varchar(50) NOT NULL COMMENT '影片投放状态（未投放，已投放，已拒绝）',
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
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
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
  `status` varchar(50) NOT NULL COMMENT '订单状态（执行中、已作废、执行完毕）',
  `advertiser_id` bigint(20) NOT NULL COMMENT '广告主id',
  `assistant_id` bigint(20) NOT NULL COMMENT '店小二id',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `report_file_url` varchar(255) DEFAULT NULL COMMENT '订单结案文件url',
  `report_file_name` varchar(255) DEFAULT NULL COMMENT '订单结案文件名称',
  `round` smallint(6) NULL DEFAULT NULL COMMENT '总场次',
  PRIMARY KEY (`id`),
  UNIQUE (`org_id`,`order_number`)
) ENGINE=InnoDB AUTO_INCREMENT=4 DEFAULT CHARSET=utf8;

DROP TABLE IF EXISTS `ca_billing_strategy`;
CREATE TABLE `ca_billing_strategy` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `name` varchar(255) NOT NULL COMMENT '策略名称',
  `city_level` varchar(50) DEFAULT NULL COMMENT '城市级别',
  `box_office` varchar(50) DEFAULT NULL COMMENT '票房级别',
  `time_slot` varchar(50) DEFAULT NULL COMMENT '广告位（时间段）',
  `release_type` varchar(50) DEFAULT NULL COMMENT '投放类型',
  `note` varchar(255) DEFAULT NULL COMMENT '备注',
  `price` decimal(10,2) DEFAULT NULL COMMENT '单价',
  `retail_price` decimal(10,2) DEFAULT NULL COMMENT '刊例价（零售价）',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime DEFAULT NULL  COMMENT '更新时间',
  PRIMARY KEY (`id`),
  UNIQUE (`city_level`,`box_office`,`time_slot`,`release_type`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

DROP TABLE IF EXISTS `ca_plan_cinema`;
CREATE TABLE `ca_plan_cinema` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `plan_id` bigint(20) NOT NULL COMMENT '广告计划id',
  `cinema_id` bigint(20) NOT NULL COMMENT '影院id',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8;

DROP TABLE IF EXISTS `ca_plan_material`;
CREATE TABLE `ca_plan_material`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `plan_id` bigint(20) NOT NULL COMMENT '广告计划id',
  `material_id` bigint(20) NULL DEFAULT NULL COMMENT '广告素材id',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8;

-- ----------------------------
-- Table structure for ca_order_material_relation
-- ----------------------------
DROP TABLE IF EXISTS `ca_order_material_relation`;
CREATE TABLE `ca_order_material_relation` (
  `id` bigint(20) NOT NULL,
  `order_id` bigint(20) NOT NULL COMMENT '总订单id',
  `material_id` bigint(20) DEFAULT NULL COMMENT '广告素材id',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8;

DROP TABLE IF EXISTS `ca_plan_operate_log`;
CREATE TABLE `ca_plan_operate_log` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `plan_id` bigint(20) NOT NULL COMMENT '计划id',
  `operator` bigint(20) DEFAULT NULL COMMENT '操作人',
  `status` varchar(255) NOT NULL COMMENT '状态',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime DEFAULT NULL COMMENT '更新时间',
  `note` varchar(255) DEFAULT NULL COMMENT '备注',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

DROP TABLE IF EXISTS `ca_order_operate_log`;
CREATE TABLE `ca_order_operate_log`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `order_id` bigint(20) NOT NULL COMMENT '订单id',
  `operator` bigint(20) DEFAULT NULL COMMENT '操作人',
  `status` varchar(255) NOT NULL COMMENT '状态',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime DEFAULT NULL COMMENT '更新时间',
  `note` varchar(255) DEFAULT NULL COMMENT '备注',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

DROP TABLE IF EXISTS `ca_task_operate_log`;
CREATE TABLE `ca_task_operate_log`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `task_id` bigint(20) NOT NULL COMMENT '子订单id',
  `operator` bigint(20) DEFAULT NULL COMMENT '操作人',
  `status` varchar(255) NOT NULL COMMENT '状态',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime DEFAULT NULL COMMENT '更新时间',
  `note` varchar(255) DEFAULT NULL COMMENT '备注',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

DROP TABLE IF EXISTS `ca_task_file`;
CREATE TABLE `ca_task_file` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `task_id` bigint(20) DEFAULT NULL COMMENT '子订单id',
  `file_url` varchar(255) DEFAULT NULL COMMENT '文件url',
  `file_name` varchar(255) DEFAULT NULL COMMENT '文件名称',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime NULL on update CURRENT_TIMESTAMP COMMENT '更新时间',
  `del_flag` char(1) NOT NULL DEFAULT '0' COMMENT '逻辑删除(0=正常，1=删除)',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8;

DROP TABLE IF EXISTS `ca_order_file`;
CREATE TABLE `ca_order_file` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `order_id` bigint(20) DEFAULT NULL COMMENT '订单id',
  `file_url` varchar(255) DEFAULT NULL COMMENT '文件url',
  `file_name` varchar(255) DEFAULT NULL COMMENT '文件名称',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime NULL on update CURRENT_TIMESTAMP COMMENT '更新时间',
    `del_flag` char(1) NOT NULL DEFAULT '0' COMMENT '逻辑删除(0=正常，1=删除)',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8;




