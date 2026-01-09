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
  `planning_order_id` bigint(20) NOT NULL COMMENT '总订单id',
  `cinema_id` bigint(20) DEFAULT NULL COMMENT '影院id',
  `report_file_url` varchar(255) DEFAULT NULL COMMENT '子订单结案文件url',
  `report_file_name` varchar(255) DEFAULT NULL COMMENT '子订单结案文件名称',
  `status` varchar(50)  NOT NULL COMMENT '订单状态（待投放、投放中、投放结束、已结案、已结算 ）',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '更新时间',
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
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=3 DEFAULT CHARSET=utf8;

-- ----------------------------
-- Table structure for ca_order_task_schedule
-- ----------------------------
DROP TABLE IF EXISTS `ca_order_task_schedule`;
CREATE TABLE `ca_order_task_schedule` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `order_task_id` bigint(20) NOT NULL COMMENT '子订单id',
  `status` varchar(50) NOT NULL COMMENT '影片投放状态（未投放，已投放，已拒绝）',
  `round` smallint(6) DEFAULT NULL COMMENT '场次 (每天)',
  `room_number` smallint(6) DEFAULT NULL COMMENT '影厅数',
  `cast_show_time` datetime DEFAULT NULL COMMENT '投放时间 // 具体时间',
  `duration` smallint(6) DEFAULT NULL COMMENT '广告时长 // 秒',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=3 DEFAULT CHARSET=utf8;


-- ----------------------------
-- Table structure for ca_planning_order
-- ----------------------------
DROP TABLE IF EXISTS `ca_planning_order`;
CREATE TABLE `ca_planning_order` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `org_id` bigint(20) DEFAULT NULL COMMENT '所属组织ID',
  `org_tag` varchar(100) DEFAULT NULL COMMENT '组织标志',
  `order_number` varchar(255) NOT NULL COMMENT '订单编号',
  `fee` decimal(10,2) DEFAULT NULL COMMENT '预计最大预算',
  `status` varchar(50) NOT NULL COMMENT '订单状态（执行中、已作废、执行完毕）',
  `advertiser_id` bigint(20) NOT NULL COMMENT '广告主id',
  `assistant_id` bigint(20) NOT NULL COMMENT '店小二id',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '更新时间',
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
  `price` decimal(10,2) DEFAULT NULL COMMENT '单价',
  `retail_price` decimal(10,2) DEFAULT NULL COMMENT '刊例价（零售价）',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime DEFAULT NULL  COMMENT '更新时间',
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
  `update_time` datetime NULL COMMENT '更新时间',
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
  `update_time` datetime NULL COMMENT '更新时间',
    `del_flag` char(1) NOT NULL DEFAULT '0' COMMENT '逻辑删除(0=正常，1=删除)',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8;
