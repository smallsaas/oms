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
  `name` varchar(255) DEFAULT NULL COMMENT '素材名称',
  `advertiser_resource_url` varchar(255) DEFAULT NULL COMMENT '广告主云盘地址',
  `advertiser_resource_password` varchar(255) DEFAULT NULL COMMENT '广告主云盘密码',
  `assistant_resource_url` varchar(255) DEFAULT NULL COMMENT '商务人员主云盘地址',
  `assistant_resource_password` varchar(255) DEFAULT NULL COMMENT '商务人员云盘密码',
  `file_url` varchar(255) DEFAULT NULL COMMENT '素材url',
  `del_flag` char(1) DEFAULT NULL COMMENT '删除状态（0-未删除，1-已删除）',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `note` text COMMENT '说明 备注',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=4 DEFAULT CHARSET=utf8;

-- ----------------------------
-- Records of ca_adverting_material
-- ----------------------------
INSERT INTO `ca_adverting_material` VALUES ('1', '0', null, '1', '1111', '111', '111', '111', '111', '0', '2020-09-15 10:55:38', '2020-09-15 10:55:43', null);
INSERT INTO `ca_adverting_material` VALUES ('2', null, null, '家装床垫', 'http://123', '123', 'http://123', '123', null, '1', '2020-09-15 11:44:11', '2020-09-15 11:44:11', '家具');
INSERT INTO `ca_adverting_material` VALUES ('3', null, null, '家装床垫', 'http://123', '123', 'http://123', '123', null, '1', '2020-09-15 11:49:41', '2020-09-15 11:49:41', '家具');

-- ----------------------------
-- Table structure for ca_adverting_plan
-- ----------------------------
DROP TABLE IF EXISTS `ca_adverting_plan`;
CREATE TABLE `ca_adverting_plan` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `org_id` bigint(20) DEFAULT NULL COMMENT '所属组织ID',
  `org_tag` varchar(100) DEFAULT NULL COMMENT '组织标志',
  `fim_id` bigint(20) DEFAULT NULL COMMENT '影片id(可以为空)',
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
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=3 DEFAULT CHARSET=utf8;

-- ----------------------------
-- Records of ca_adverting_plan
-- ----------------------------
INSERT INTO `ca_adverting_plan` VALUES ('1', null, null, null, '1', '1', '1', '1', '1.00', null, null, '2020-09-14 11:39:50', '2020-09-14 11:39:53', '1', '1', '1', '2020-09-14 11:40:06', '2020-09-14 11:40:09', '2020-09-14 11:40:15', '1', 'TO_BE_AUDIT', '1');
INSERT INTO `ca_adverting_plan` VALUES ('2', null, null, null, '1', '2', '123456', '123456', '1.00', null, null, '2020-09-15 18:30:42', '2020-09-15 18:30:44', '2', '1', '1', '2020-09-15 12:00:19', '2020-09-15 12:00:19', null, '1', 'ORDER_PLACED', '1');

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
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COMMENT='广告主表';

-- ----------------------------
-- Records of ca_advertiser
-- ----------------------------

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
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COMMENT='影院表';

-- ----------------------------
-- Records of ca_cinema
-- ----------------------------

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
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COMMENT='影线表';

-- ----------------------------
-- Records of ca_cinema_line
-- ----------------------------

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
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8;

-- ----------------------------
-- Records of ca_film
-- ----------------------------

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
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8;

-- ----------------------------
-- Records of ca_film_schedule
-- ----------------------------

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
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=2 DEFAULT CHARSET=utf8;

-- ----------------------------
-- Records of ca_order_task
-- ----------------------------
INSERT INTO `ca_order_task` VALUES ('1', null, null, null, '76', null, null, null, null, null, null, null, null, '2020-09-14 11:17:17');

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
-- Records of ca_order_task_history
-- ----------------------------
INSERT INTO `ca_order_task_history` VALUES ('1', '1', null, '2020-09-14 16:43:01', '2020-09-14 16:43:04', null, '1', null, null, null, null, null, null, null, null);
INSERT INTO `ca_order_task_history` VALUES ('2', '1', null, '2020-09-14 16:43:16', '2020-09-14 16:43:19', null, '1', null, null, null, null, null, null, null, null);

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
-- Records of ca_order_task_schedule
-- ----------------------------
INSERT INTO `ca_order_task_schedule` VALUES ('1', '1', '1', '1', '2020-09-14 16:43:29', null, null, null, null, null);
INSERT INTO `ca_order_task_schedule` VALUES ('2', '1', '1', '1', '2020-09-14 16:43:39', null, null, null, null, null);

-- ----------------------------
-- Table structure for ca_plan_cinema
-- ----------------------------
DROP TABLE IF EXISTS `ca_plan_cinema`;
CREATE TABLE `ca_plan_cinema` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `plan_id` bigint(20) NOT NULL COMMENT '广告计划id',
  `cinema_id` bigint(20) NOT NULL COMMENT '影院id',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8;

-- ----------------------------
-- Records of ca_plan_cinema
-- ----------------------------

-- ----------------------------
-- Table structure for ca_plan_film
-- ----------------------------
DROP TABLE IF EXISTS `ca_plan_film`;
CREATE TABLE `ca_plan_film` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `plan_id` bigint(20) NOT NULL COMMENT '广告计划id',
  `film_id` bigint(20) NOT NULL COMMENT '影片id',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8;

-- ----------------------------
-- Records of ca_plan_film
-- ----------------------------

-- ----------------------------
-- Table structure for ca_plan_material
-- ----------------------------
DROP TABLE IF EXISTS `ca_plan_material`;
CREATE TABLE `ca_plan_material` (
  `id` bigint(20) NOT NULL,
  `plan_id` bigint(20) NOT NULL COMMENT '广告计划id',
  `material_id` bigint(20) DEFAULT NULL COMMENT '广告素材id',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '创建时间',
  `note` text COMMENT '说明 备注',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8;

-- ----------------------------
-- Records of ca_plan_material
-- ----------------------------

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
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=4 DEFAULT CHARSET=utf8;

-- ----------------------------
-- Records of ca_planning_order
-- ----------------------------
INSERT INTO `ca_planning_order` VALUES ('1', '1', null, '1', '12354789', null, '2020-09-15 10:45:53', null, '1', '1', '1', null, null, null);
INSERT INTO `ca_planning_order` VALUES ('2', '1', null, '1', '12354789', null, '2020-09-15 10:45:55', '2020-09-15 10:45:58', '1', '1', '1', '2020-09-14 18:22:41', null, null);
INSERT INTO `ca_planning_order` VALUES ('3', '1', null, '2', '12354789', null, '2020-09-15 08:00:00', '2020-09-15 08:00:00', '1', '2', '2', '2020-09-15 12:03:41', null, null);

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
-- Records of pcd
-- ----------------------------
INSERT INTO `pcd` VALUES ('1', '北京', 'p', null);
INSERT INTO `pcd` VALUES ('2', '北京', 'c', '1');
INSERT INTO `pcd` VALUES ('3', '东城区', 'd', '2');
INSERT INTO `pcd` VALUES ('4', '西城区', 'd', '2');
INSERT INTO `pcd` VALUES ('5', '崇文区', 'd', '2');
INSERT INTO `pcd` VALUES ('6', '宣武区', 'd', '2');
INSERT INTO `pcd` VALUES ('7', '朝阳区', 'd', '2');
INSERT INTO `pcd` VALUES ('8', '丰台区', 'd', '2');
INSERT INTO `pcd` VALUES ('9', '石景山区', 'd', '2');
INSERT INTO `pcd` VALUES ('10', '海淀区', 'd', '2');
INSERT INTO `pcd` VALUES ('11', '门头沟区', 'd', '2');
INSERT INTO `pcd` VALUES ('12', '房山区', 'd', '2');
INSERT INTO `pcd` VALUES ('13', '通州区', 'd', '2');
INSERT INTO `pcd` VALUES ('14', '顺义区', 'd', '2');
INSERT INTO `pcd` VALUES ('15', '昌平区', 'd', '2');
INSERT INTO `pcd` VALUES ('16', '大兴区', 'd', '2');
INSERT INTO `pcd` VALUES ('17', '平谷区', 'd', '2');
INSERT INTO `pcd` VALUES ('18', '怀柔区', 'd', '2');
INSERT INTO `pcd` VALUES ('19', '密云县', 'd', '2');
INSERT INTO `pcd` VALUES ('20', '延庆县', 'd', '2');
INSERT INTO `pcd` VALUES ('21', '天津', 'p', null);
INSERT INTO `pcd` VALUES ('22', '天津', 'c', '21');
INSERT INTO `pcd` VALUES ('23', '和平区', 'd', '22');
INSERT INTO `pcd` VALUES ('24', '河东区', 'd', '22');
INSERT INTO `pcd` VALUES ('25', '河西区', 'd', '22');
INSERT INTO `pcd` VALUES ('26', '南开区', 'd', '22');
INSERT INTO `pcd` VALUES ('27', '河北区', 'd', '22');
INSERT INTO `pcd` VALUES ('28', '红桥区', 'd', '22');
INSERT INTO `pcd` VALUES ('29', '塘沽区', 'd', '22');
INSERT INTO `pcd` VALUES ('30', '汉沽区', 'd', '22');
INSERT INTO `pcd` VALUES ('31', '大港区', 'd', '22');
INSERT INTO `pcd` VALUES ('32', '东丽区', 'd', '22');
INSERT INTO `pcd` VALUES ('33', '西青区', 'd', '22');
INSERT INTO `pcd` VALUES ('34', '津南区', 'd', '22');
INSERT INTO `pcd` VALUES ('35', '北辰区', 'd', '22');
INSERT INTO `pcd` VALUES ('36', '武清区', 'd', '22');
INSERT INTO `pcd` VALUES ('37', '宝坻区', 'd', '22');
INSERT INTO `pcd` VALUES ('38', '宁河县', 'd', '22');
INSERT INTO `pcd` VALUES ('39', '静海县', 'd', '22');
INSERT INTO `pcd` VALUES ('40', '蓟  县', 'd', '22');
INSERT INTO `pcd` VALUES ('41', '河北', 'p', null);
INSERT INTO `pcd` VALUES ('42', '石家庄', 'c', '41');
INSERT INTO `pcd` VALUES ('43', '长安区', 'd', '42');
INSERT INTO `pcd` VALUES ('44', '桥东区', 'd', '42');
INSERT INTO `pcd` VALUES ('45', '桥西区', 'd', '42');
INSERT INTO `pcd` VALUES ('46', '新华区', 'd', '42');
INSERT INTO `pcd` VALUES ('47', '郊  区', 'd', '42');
INSERT INTO `pcd` VALUES ('48', '井陉矿区', 'd', '42');
INSERT INTO `pcd` VALUES ('49', '井陉县', 'd', '42');
INSERT INTO `pcd` VALUES ('50', '正定县', 'd', '42');
INSERT INTO `pcd` VALUES ('51', '栾城县', 'd', '42');
INSERT INTO `pcd` VALUES ('52', '行唐县', 'd', '42');
INSERT INTO `pcd` VALUES ('53', '灵寿县', 'd', '42');
INSERT INTO `pcd` VALUES ('54', '高邑县', 'd', '42');
INSERT INTO `pcd` VALUES ('55', '深泽县', 'd', '42');
INSERT INTO `pcd` VALUES ('56', '赞皇县', 'd', '42');
INSERT INTO `pcd` VALUES ('57', '无极县', 'd', '42');
INSERT INTO `pcd` VALUES ('58', '平山县', 'd', '42');
INSERT INTO `pcd` VALUES ('59', '元氏县', 'd', '42');
INSERT INTO `pcd` VALUES ('60', '赵  县', 'd', '42');
INSERT INTO `pcd` VALUES ('61', '辛集市', 'd', '42');
INSERT INTO `pcd` VALUES ('62', '藁', 'd', '42');
INSERT INTO `pcd` VALUES ('63', '晋州市', 'd', '42');
INSERT INTO `pcd` VALUES ('64', '新乐市', 'd', '42');
INSERT INTO `pcd` VALUES ('65', '鹿泉市', 'd', '42');
INSERT INTO `pcd` VALUES ('66', '唐山', 'c', '41');
INSERT INTO `pcd` VALUES ('67', '路南区', 'd', '66');
INSERT INTO `pcd` VALUES ('68', '路北区', 'd', '66');
INSERT INTO `pcd` VALUES ('69', '古冶区', 'd', '66');
INSERT INTO `pcd` VALUES ('70', '开平区', 'd', '66');
INSERT INTO `pcd` VALUES ('71', '新  区', 'd', '66');
INSERT INTO `pcd` VALUES ('72', '丰润县', 'd', '66');
INSERT INTO `pcd` VALUES ('73', '滦  县', 'd', '66');
INSERT INTO `pcd` VALUES ('74', '滦南县', 'd', '66');
INSERT INTO `pcd` VALUES ('75', '乐亭县', 'd', '66');
INSERT INTO `pcd` VALUES ('76', '迁西县', 'd', '66');
INSERT INTO `pcd` VALUES ('77', '玉田县', 'd', '66');
INSERT INTO `pcd` VALUES ('78', '唐海县', 'd', '66');
INSERT INTO `pcd` VALUES ('79', '遵化市', 'd', '66');
INSERT INTO `pcd` VALUES ('80', '丰南市', 'd', '66');
INSERT INTO `pcd` VALUES ('81', '迁安市', 'd', '66');
INSERT INTO `pcd` VALUES ('82', '秦皇岛', 'c', '41');
INSERT INTO `pcd` VALUES ('83', '海港区', 'd', '82');
INSERT INTO `pcd` VALUES ('84', '山海关区', 'd', '82');
INSERT INTO `pcd` VALUES ('85', '北戴河区', 'd', '82');
INSERT INTO `pcd` VALUES ('86', '青龙满族自治县', 'd', '82');
INSERT INTO `pcd` VALUES ('87', '昌黎县', 'd', '82');
INSERT INTO `pcd` VALUES ('88', '抚宁县', 'd', '82');
INSERT INTO `pcd` VALUES ('89', '卢龙县', 'd', '82');
INSERT INTO `pcd` VALUES ('90', '邯郸', 'c', '41');
INSERT INTO `pcd` VALUES ('91', '邯山区', 'd', '90');
INSERT INTO `pcd` VALUES ('92', '丛台区', 'd', '90');
INSERT INTO `pcd` VALUES ('93', '复兴区', 'd', '90');
INSERT INTO `pcd` VALUES ('94', '峰峰矿区', 'd', '90');
INSERT INTO `pcd` VALUES ('95', '邯郸县', 'd', '90');
INSERT INTO `pcd` VALUES ('96', '临漳县', 'd', '90');
INSERT INTO `pcd` VALUES ('97', '成安县', 'd', '90');
INSERT INTO `pcd` VALUES ('98', '大名县', 'd', '90');
INSERT INTO `pcd` VALUES ('99', '涉  县', 'd', '90');
INSERT INTO `pcd` VALUES ('100', '磁  县', 'd', '90');
INSERT INTO `pcd` VALUES ('101', '肥乡县', 'd', '90');
INSERT INTO `pcd` VALUES ('102', '永年县', 'd', '90');
INSERT INTO `pcd` VALUES ('103', '邱  县', 'd', '90');
INSERT INTO `pcd` VALUES ('104', '鸡泽县', 'd', '90');
INSERT INTO `pcd` VALUES ('105', '广平县', 'd', '90');
INSERT INTO `pcd` VALUES ('106', '馆陶县', 'd', '90');
INSERT INTO `pcd` VALUES ('107', '魏  县', 'd', '90');
INSERT INTO `pcd` VALUES ('108', '曲周县', 'd', '90');
INSERT INTO `pcd` VALUES ('109', '武安市', 'd', '90');
INSERT INTO `pcd` VALUES ('110', '邢台', 'c', '41');
INSERT INTO `pcd` VALUES ('111', '桥东区', 'd', '110');
INSERT INTO `pcd` VALUES ('112', '桥西区', 'd', '110');
INSERT INTO `pcd` VALUES ('113', '邢台县', 'd', '110');
INSERT INTO `pcd` VALUES ('114', '临城县', 'd', '110');
INSERT INTO `pcd` VALUES ('115', '内丘县', 'd', '110');
INSERT INTO `pcd` VALUES ('116', '柏乡县', 'd', '110');
INSERT INTO `pcd` VALUES ('117', '隆尧县', 'd', '110');
INSERT INTO `pcd` VALUES ('118', '任  县', 'd', '110');
INSERT INTO `pcd` VALUES ('119', '南和县', 'd', '110');
INSERT INTO `pcd` VALUES ('120', '宁晋县', 'd', '110');
INSERT INTO `pcd` VALUES ('121', '巨鹿县', 'd', '110');
INSERT INTO `pcd` VALUES ('122', '新河县', 'd', '110');
INSERT INTO `pcd` VALUES ('123', '广宗县', 'd', '110');
INSERT INTO `pcd` VALUES ('124', '平乡县', 'd', '110');
INSERT INTO `pcd` VALUES ('125', '威  县', 'd', '110');
INSERT INTO `pcd` VALUES ('126', '清河县', 'd', '110');
INSERT INTO `pcd` VALUES ('127', '临西县', 'd', '110');
INSERT INTO `pcd` VALUES ('128', '南宫市', 'd', '110');
INSERT INTO `pcd` VALUES ('129', '沙河市', 'd', '110');
INSERT INTO `pcd` VALUES ('130', '保定', 'c', '41');
INSERT INTO `pcd` VALUES ('131', '新市区', 'd', '130');
INSERT INTO `pcd` VALUES ('132', '北市区', 'd', '130');
INSERT INTO `pcd` VALUES ('133', '南市区', 'd', '130');
INSERT INTO `pcd` VALUES ('134', '满城县', 'd', '130');
INSERT INTO `pcd` VALUES ('135', '清苑县', 'd', '130');
INSERT INTO `pcd` VALUES ('136', '涞水县', 'd', '130');
INSERT INTO `pcd` VALUES ('137', '阜平县', 'd', '130');
INSERT INTO `pcd` VALUES ('138', '徐水县', 'd', '130');
INSERT INTO `pcd` VALUES ('139', '定兴县', 'd', '130');
INSERT INTO `pcd` VALUES ('140', '唐  县', 'd', '130');
INSERT INTO `pcd` VALUES ('141', '高阳县', 'd', '130');
INSERT INTO `pcd` VALUES ('142', '容城县', 'd', '130');
INSERT INTO `pcd` VALUES ('143', '涞源县', 'd', '130');
INSERT INTO `pcd` VALUES ('144', '望都县', 'd', '130');
INSERT INTO `pcd` VALUES ('145', '安新县', 'd', '130');
INSERT INTO `pcd` VALUES ('146', '易  县', 'd', '130');
INSERT INTO `pcd` VALUES ('147', '曲阳县', 'd', '130');
INSERT INTO `pcd` VALUES ('148', '蠡  县', 'd', '130');
INSERT INTO `pcd` VALUES ('149', '顺平县', 'd', '130');
INSERT INTO `pcd` VALUES ('150', '博野', 'd', '130');
INSERT INTO `pcd` VALUES ('151', '雄县', 'd', '130');
INSERT INTO `pcd` VALUES ('152', '涿州市', 'd', '130');
INSERT INTO `pcd` VALUES ('153', '定州市', 'd', '130');
INSERT INTO `pcd` VALUES ('154', '安国市', 'd', '130');
INSERT INTO `pcd` VALUES ('155', '高碑店市', 'd', '130');
INSERT INTO `pcd` VALUES ('156', '张家口', 'c', '41');
INSERT INTO `pcd` VALUES ('157', '桥东区', 'd', '156');
INSERT INTO `pcd` VALUES ('158', '桥西区', 'd', '156');
INSERT INTO `pcd` VALUES ('159', '宣化区', 'd', '156');
INSERT INTO `pcd` VALUES ('160', '下花园区', 'd', '156');
INSERT INTO `pcd` VALUES ('161', '宣化县', 'd', '156');
INSERT INTO `pcd` VALUES ('162', '张北县', 'd', '156');
INSERT INTO `pcd` VALUES ('163', '康保县', 'd', '156');
INSERT INTO `pcd` VALUES ('164', '沽源县', 'd', '156');
INSERT INTO `pcd` VALUES ('165', '尚义县', 'd', '156');
INSERT INTO `pcd` VALUES ('166', '蔚  县', 'd', '156');
INSERT INTO `pcd` VALUES ('167', '阳原县', 'd', '156');
INSERT INTO `pcd` VALUES ('168', '怀安县', 'd', '156');
INSERT INTO `pcd` VALUES ('169', '万全县', 'd', '156');
INSERT INTO `pcd` VALUES ('170', '怀来县', 'd', '156');
INSERT INTO `pcd` VALUES ('171', '涿鹿县', 'd', '156');
INSERT INTO `pcd` VALUES ('172', '赤城县', 'd', '156');
INSERT INTO `pcd` VALUES ('173', '崇礼县', 'd', '156');
INSERT INTO `pcd` VALUES ('174', '承德', 'c', '41');
INSERT INTO `pcd` VALUES ('175', '双桥区', 'd', '174');
INSERT INTO `pcd` VALUES ('176', '双滦区', 'd', '174');
INSERT INTO `pcd` VALUES ('177', '鹰手营子矿区', 'd', '174');
INSERT INTO `pcd` VALUES ('178', '承德县', 'd', '174');
INSERT INTO `pcd` VALUES ('179', '兴隆县', 'd', '174');
INSERT INTO `pcd` VALUES ('180', '平泉县', 'd', '174');
INSERT INTO `pcd` VALUES ('181', '滦平县', 'd', '174');
INSERT INTO `pcd` VALUES ('182', '隆化县', 'd', '174');
INSERT INTO `pcd` VALUES ('183', '丰宁满族自治县', 'd', '174');
INSERT INTO `pcd` VALUES ('184', '宽城满族自治县', 'd', '174');
INSERT INTO `pcd` VALUES ('185', '围场满族蒙古族自治县', 'd', '174');
INSERT INTO `pcd` VALUES ('186', '沧州', 'c', '41');
INSERT INTO `pcd` VALUES ('187', '新华区', 'd', '186');
INSERT INTO `pcd` VALUES ('188', '运河区', 'd', '186');
INSERT INTO `pcd` VALUES ('189', '沧  县', 'd', '186');
INSERT INTO `pcd` VALUES ('190', '青  县', 'd', '186');
INSERT INTO `pcd` VALUES ('191', '东光县', 'd', '186');
INSERT INTO `pcd` VALUES ('192', '海兴县', 'd', '186');
INSERT INTO `pcd` VALUES ('193', '盐山县', 'd', '186');
INSERT INTO `pcd` VALUES ('194', '肃宁县', 'd', '186');
INSERT INTO `pcd` VALUES ('195', '南皮县', 'd', '186');
INSERT INTO `pcd` VALUES ('196', '吴桥县', 'd', '186');
INSERT INTO `pcd` VALUES ('197', '献  县', 'd', '186');
INSERT INTO `pcd` VALUES ('198', '孟村回族自治县', 'd', '186');
INSERT INTO `pcd` VALUES ('199', '泊头市', 'd', '186');
INSERT INTO `pcd` VALUES ('200', '任丘市', 'd', '186');
INSERT INTO `pcd` VALUES ('201', '黄骅市', 'd', '186');
INSERT INTO `pcd` VALUES ('202', '河间市', 'd', '186');
INSERT INTO `pcd` VALUES ('203', '廊坊', 'c', '41');
INSERT INTO `pcd` VALUES ('204', '安次区', 'd', '203');
INSERT INTO `pcd` VALUES ('205', '固安县', 'd', '203');
INSERT INTO `pcd` VALUES ('206', '永清县', 'd', '203');
INSERT INTO `pcd` VALUES ('207', '香河县', 'd', '203');
INSERT INTO `pcd` VALUES ('208', '大城县', 'd', '203');
INSERT INTO `pcd` VALUES ('209', '文安县', 'd', '203');
INSERT INTO `pcd` VALUES ('210', '大厂回族自治县', 'd', '203');
INSERT INTO `pcd` VALUES ('211', '霸州市', 'd', '203');
INSERT INTO `pcd` VALUES ('212', '三河市', 'd', '203');
INSERT INTO `pcd` VALUES ('213', '衡水', 'c', '41');
INSERT INTO `pcd` VALUES ('214', '桃城区', 'd', '213');
INSERT INTO `pcd` VALUES ('215', '枣强县', 'd', '213');
INSERT INTO `pcd` VALUES ('216', '武邑县', 'd', '213');
INSERT INTO `pcd` VALUES ('217', '武强县', 'd', '213');
INSERT INTO `pcd` VALUES ('218', '饶阳县', 'd', '213');
INSERT INTO `pcd` VALUES ('219', '安平县', 'd', '213');
INSERT INTO `pcd` VALUES ('220', '故城县', 'd', '213');
INSERT INTO `pcd` VALUES ('221', '景  县', 'd', '213');
INSERT INTO `pcd` VALUES ('222', '阜城县', 'd', '213');
INSERT INTO `pcd` VALUES ('223', '冀州市', 'd', '213');
INSERT INTO `pcd` VALUES ('224', '深州市', 'd', '213');
INSERT INTO `pcd` VALUES ('225', '山西', 'p', null);
INSERT INTO `pcd` VALUES ('226', '太原', 'c', '225');
INSERT INTO `pcd` VALUES ('227', '小店区', 'd', '226');
INSERT INTO `pcd` VALUES ('228', '迎泽区', 'd', '226');
INSERT INTO `pcd` VALUES ('229', '杏花岭区', 'd', '226');
INSERT INTO `pcd` VALUES ('230', '尖草坪区', 'd', '226');
INSERT INTO `pcd` VALUES ('231', '万柏林区', 'd', '226');
INSERT INTO `pcd` VALUES ('232', '晋源区', 'd', '226');
INSERT INTO `pcd` VALUES ('233', '清徐县', 'd', '226');
INSERT INTO `pcd` VALUES ('234', '阳曲县', 'd', '226');
INSERT INTO `pcd` VALUES ('235', '娄烦县', 'd', '226');
INSERT INTO `pcd` VALUES ('236', '古交市', 'd', '226');
INSERT INTO `pcd` VALUES ('237', '大同', 'c', '225');
INSERT INTO `pcd` VALUES ('238', '城  区', 'd', '237');
INSERT INTO `pcd` VALUES ('239', '矿  区', 'd', '237');
INSERT INTO `pcd` VALUES ('240', '南郊区', 'd', '237');
INSERT INTO `pcd` VALUES ('241', '新荣区', 'd', '237');
INSERT INTO `pcd` VALUES ('242', '阳高县', 'd', '237');
INSERT INTO `pcd` VALUES ('243', '天镇县', 'd', '237');
INSERT INTO `pcd` VALUES ('244', '广灵县', 'd', '237');
INSERT INTO `pcd` VALUES ('245', '灵丘县', 'd', '237');
INSERT INTO `pcd` VALUES ('246', '浑源县', 'd', '237');
INSERT INTO `pcd` VALUES ('247', '左云县', 'd', '237');
INSERT INTO `pcd` VALUES ('248', '大同县', 'd', '237');
INSERT INTO `pcd` VALUES ('249', '阳泉', 'c', '225');
INSERT INTO `pcd` VALUES ('250', '城  区', 'd', '249');
INSERT INTO `pcd` VALUES ('251', '矿  区', 'd', '249');
INSERT INTO `pcd` VALUES ('252', '郊  区', 'd', '249');
INSERT INTO `pcd` VALUES ('253', '平定县', 'd', '249');
INSERT INTO `pcd` VALUES ('254', '盂  县', 'd', '249');
INSERT INTO `pcd` VALUES ('255', '长治', 'c', '225');
INSERT INTO `pcd` VALUES ('256', '城  区', 'd', '255');
INSERT INTO `pcd` VALUES ('257', '郊  区', 'd', '255');
INSERT INTO `pcd` VALUES ('258', '长治县', 'd', '255');
INSERT INTO `pcd` VALUES ('259', '襄垣县', 'd', '255');
INSERT INTO `pcd` VALUES ('260', '屯留县', 'd', '255');
INSERT INTO `pcd` VALUES ('261', '平顺县', 'd', '255');
INSERT INTO `pcd` VALUES ('262', '黎城县', 'd', '255');
INSERT INTO `pcd` VALUES ('263', '壶关县', 'd', '255');
INSERT INTO `pcd` VALUES ('264', '长子县', 'd', '255');
INSERT INTO `pcd` VALUES ('265', '武乡县', 'd', '255');
INSERT INTO `pcd` VALUES ('266', '沁  县', 'd', '255');
INSERT INTO `pcd` VALUES ('267', '沁源县', 'd', '255');
INSERT INTO `pcd` VALUES ('268', '潞城市', 'd', '255');
INSERT INTO `pcd` VALUES ('269', '晋城', 'c', '225');
INSERT INTO `pcd` VALUES ('270', '城  区', 'd', '269');
INSERT INTO `pcd` VALUES ('271', '沁水县', 'd', '269');
INSERT INTO `pcd` VALUES ('272', '阳城县', 'd', '269');
INSERT INTO `pcd` VALUES ('273', '陵川县', 'd', '269');
INSERT INTO `pcd` VALUES ('274', '泽州县', 'd', '269');
INSERT INTO `pcd` VALUES ('275', '高平市', 'd', '269');
INSERT INTO `pcd` VALUES ('276', '朔州', 'c', '225');
INSERT INTO `pcd` VALUES ('277', '朔城区', 'd', '276');
INSERT INTO `pcd` VALUES ('278', '平鲁区', 'd', '276');
INSERT INTO `pcd` VALUES ('279', '山阴县', 'd', '276');
INSERT INTO `pcd` VALUES ('280', '应  县', 'd', '276');
INSERT INTO `pcd` VALUES ('281', '右玉县', 'd', '276');
INSERT INTO `pcd` VALUES ('282', '怀仁县', 'd', '276');
INSERT INTO `pcd` VALUES ('283', '忻州', 'c', '225');
INSERT INTO `pcd` VALUES ('284', '忻府区', 'd', '283');
INSERT INTO `pcd` VALUES ('285', '原平市', 'd', '283');
INSERT INTO `pcd` VALUES ('286', '定襄县', 'd', '283');
INSERT INTO `pcd` VALUES ('287', '五台县', 'd', '283');
INSERT INTO `pcd` VALUES ('288', '代  县', 'd', '283');
INSERT INTO `pcd` VALUES ('289', '繁峙县', 'd', '283');
INSERT INTO `pcd` VALUES ('290', '宁武县', 'd', '283');
INSERT INTO `pcd` VALUES ('291', '静乐县', 'd', '283');
INSERT INTO `pcd` VALUES ('292', '神池县', 'd', '283');
INSERT INTO `pcd` VALUES ('293', '五寨县', 'd', '283');
INSERT INTO `pcd` VALUES ('294', '岢岚县', 'd', '283');
INSERT INTO `pcd` VALUES ('295', '河曲县', 'd', '283');
INSERT INTO `pcd` VALUES ('296', '保德县', 'd', '283');
INSERT INTO `pcd` VALUES ('297', '偏关县', 'd', '283');
INSERT INTO `pcd` VALUES ('298', '吕梁', 'c', '225');
INSERT INTO `pcd` VALUES ('299', '离石区', 'd', '298');
INSERT INTO `pcd` VALUES ('300', '孝义市', 'd', '298');
INSERT INTO `pcd` VALUES ('301', '汾阳市', 'd', '298');
INSERT INTO `pcd` VALUES ('302', '文水县', 'd', '298');
INSERT INTO `pcd` VALUES ('303', '交城县', 'd', '298');
INSERT INTO `pcd` VALUES ('304', '兴  县', 'd', '298');
INSERT INTO `pcd` VALUES ('305', '临  县', 'd', '298');
INSERT INTO `pcd` VALUES ('306', '柳林县', 'd', '298');
INSERT INTO `pcd` VALUES ('307', '石楼县', 'd', '298');
INSERT INTO `pcd` VALUES ('308', '岚  县', 'd', '298');
INSERT INTO `pcd` VALUES ('309', '方山县', 'd', '298');
INSERT INTO `pcd` VALUES ('310', '中阳县', 'd', '298');
INSERT INTO `pcd` VALUES ('311', '交口县', 'd', '298');
INSERT INTO `pcd` VALUES ('312', '晋中', 'c', '225');
INSERT INTO `pcd` VALUES ('313', '榆次市', 'd', '312');
INSERT INTO `pcd` VALUES ('314', '介休市', 'd', '312');
INSERT INTO `pcd` VALUES ('315', '榆社县', 'd', '312');
INSERT INTO `pcd` VALUES ('316', '左权县', 'd', '312');
INSERT INTO `pcd` VALUES ('317', '和顺县', 'd', '312');
INSERT INTO `pcd` VALUES ('318', '昔阳县', 'd', '312');
INSERT INTO `pcd` VALUES ('319', '寿阳县', 'd', '312');
INSERT INTO `pcd` VALUES ('320', '太谷县', 'd', '312');
INSERT INTO `pcd` VALUES ('321', '祁  县', 'd', '312');
INSERT INTO `pcd` VALUES ('322', '平遥县', 'd', '312');
INSERT INTO `pcd` VALUES ('323', '灵石县', 'd', '312');
INSERT INTO `pcd` VALUES ('324', '临汾', 'c', '225');
INSERT INTO `pcd` VALUES ('325', '临汾市', 'd', '324');
INSERT INTO `pcd` VALUES ('326', '侯马市', 'd', '324');
INSERT INTO `pcd` VALUES ('327', '霍州市', 'd', '324');
INSERT INTO `pcd` VALUES ('328', '曲沃县', 'd', '324');
INSERT INTO `pcd` VALUES ('329', '翼城县', 'd', '324');
INSERT INTO `pcd` VALUES ('330', '襄汾县', 'd', '324');
INSERT INTO `pcd` VALUES ('331', '洪洞县', 'd', '324');
INSERT INTO `pcd` VALUES ('332', '古  县', 'd', '324');
INSERT INTO `pcd` VALUES ('333', '安泽县', 'd', '324');
INSERT INTO `pcd` VALUES ('334', '浮山县', 'd', '324');
INSERT INTO `pcd` VALUES ('335', '吉  县', 'd', '324');
INSERT INTO `pcd` VALUES ('336', '乡宁县', 'd', '324');
INSERT INTO `pcd` VALUES ('337', '蒲  县', 'd', '324');
INSERT INTO `pcd` VALUES ('338', '大宁县', 'd', '324');
INSERT INTO `pcd` VALUES ('339', '永和县', 'd', '324');
INSERT INTO `pcd` VALUES ('340', '隰  县', 'd', '324');
INSERT INTO `pcd` VALUES ('341', '汾西县', 'd', '324');
INSERT INTO `pcd` VALUES ('342', '运城', 'c', '225');
INSERT INTO `pcd` VALUES ('343', '运城市', 'd', '342');
INSERT INTO `pcd` VALUES ('344', '永济市', 'd', '342');
INSERT INTO `pcd` VALUES ('345', '河津市', 'd', '342');
INSERT INTO `pcd` VALUES ('346', '芮城县', 'd', '342');
INSERT INTO `pcd` VALUES ('347', '临猗县', 'd', '342');
INSERT INTO `pcd` VALUES ('348', '万荣县', 'd', '342');
INSERT INTO `pcd` VALUES ('349', '新绛县', 'd', '342');
INSERT INTO `pcd` VALUES ('350', '稷山县', 'd', '342');
INSERT INTO `pcd` VALUES ('351', '闻喜县', 'd', '342');
INSERT INTO `pcd` VALUES ('352', '夏  县', 'd', '342');
INSERT INTO `pcd` VALUES ('353', '绛  县', 'd', '342');
INSERT INTO `pcd` VALUES ('354', '平陆县', 'd', '342');
INSERT INTO `pcd` VALUES ('355', '垣曲县', 'd', '342');
INSERT INTO `pcd` VALUES ('356', '内蒙古', 'p', null);
INSERT INTO `pcd` VALUES ('357', '呼和浩特', 'c', '356');
INSERT INTO `pcd` VALUES ('358', '新城区', 'd', '357');
INSERT INTO `pcd` VALUES ('359', '回民区', 'd', '357');
INSERT INTO `pcd` VALUES ('360', '玉泉区', 'd', '357');
INSERT INTO `pcd` VALUES ('361', '郊  区', 'd', '357');
INSERT INTO `pcd` VALUES ('362', '土默特左旗', 'd', '357');
INSERT INTO `pcd` VALUES ('363', '托克托县', 'd', '357');
INSERT INTO `pcd` VALUES ('364', '和林格尔县', 'd', '357');
INSERT INTO `pcd` VALUES ('365', '清水河县', 'd', '357');
INSERT INTO `pcd` VALUES ('366', '武川县', 'd', '357');
INSERT INTO `pcd` VALUES ('367', '包头', 'c', '356');
INSERT INTO `pcd` VALUES ('368', '东河区', 'd', '367');
INSERT INTO `pcd` VALUES ('369', '昆都伦区', 'd', '367');
INSERT INTO `pcd` VALUES ('370', '青山区', 'd', '367');
INSERT INTO `pcd` VALUES ('371', '石拐矿区', 'd', '367');
INSERT INTO `pcd` VALUES ('372', '白云矿区', 'd', '367');
INSERT INTO `pcd` VALUES ('373', '郊  区', 'd', '367');
INSERT INTO `pcd` VALUES ('374', '土默特右旗', 'd', '367');
INSERT INTO `pcd` VALUES ('375', '固阳县', 'd', '367');
INSERT INTO `pcd` VALUES ('376', '达尔罕茂明安联合旗', 'd', '367');
INSERT INTO `pcd` VALUES ('377', '乌海', 'c', '356');
INSERT INTO `pcd` VALUES ('378', '海勃湾区', 'd', '377');
INSERT INTO `pcd` VALUES ('379', '海南区', 'd', '377');
INSERT INTO `pcd` VALUES ('380', '乌达区', 'd', '377');
INSERT INTO `pcd` VALUES ('381', '赤峰', 'c', '356');
INSERT INTO `pcd` VALUES ('382', '红山区', 'd', '381');
INSERT INTO `pcd` VALUES ('383', '元宝山区', 'd', '381');
INSERT INTO `pcd` VALUES ('384', '松山区', 'd', '381');
INSERT INTO `pcd` VALUES ('385', '阿鲁科尔沁旗', 'd', '381');
INSERT INTO `pcd` VALUES ('386', '巴林左旗', 'd', '381');
INSERT INTO `pcd` VALUES ('387', '巴林右旗', 'd', '381');
INSERT INTO `pcd` VALUES ('388', '林西县', 'd', '381');
INSERT INTO `pcd` VALUES ('389', '克什克腾旗', 'd', '381');
INSERT INTO `pcd` VALUES ('390', '翁牛特旗', 'd', '381');
INSERT INTO `pcd` VALUES ('391', '喀喇沁旗', 'd', '381');
INSERT INTO `pcd` VALUES ('392', '宁城县', 'd', '381');
INSERT INTO `pcd` VALUES ('393', '敖汉旗', 'd', '381');
INSERT INTO `pcd` VALUES ('394', '呼伦贝尔', 'c', '356');
INSERT INTO `pcd` VALUES ('395', '海拉尔市', 'd', '394');
INSERT INTO `pcd` VALUES ('396', '满洲里市', 'd', '394');
INSERT INTO `pcd` VALUES ('397', '扎兰屯市', 'd', '394');
INSERT INTO `pcd` VALUES ('398', '牙克石市', 'd', '394');
INSERT INTO `pcd` VALUES ('399', '根河市', 'd', '394');
INSERT INTO `pcd` VALUES ('400', '额尔古纳市', 'd', '394');
INSERT INTO `pcd` VALUES ('401', '阿荣旗', 'd', '394');
INSERT INTO `pcd` VALUES ('402', '莫力达瓦达斡尔族自治旗', 'd', '394');
INSERT INTO `pcd` VALUES ('403', '鄂伦春自治旗', 'd', '394');
INSERT INTO `pcd` VALUES ('404', '鄂温克族自治旗', 'd', '394');
INSERT INTO `pcd` VALUES ('405', '新巴尔虎右旗', 'd', '394');
INSERT INTO `pcd` VALUES ('406', '新巴尔虎左旗', 'd', '394');
INSERT INTO `pcd` VALUES ('407', '陈巴尔虎旗', 'd', '394');
INSERT INTO `pcd` VALUES ('408', '兴安盟', 'c', '356');
INSERT INTO `pcd` VALUES ('409', '乌兰浩特市', 'd', '408');
INSERT INTO `pcd` VALUES ('410', '阿尔山市', 'd', '408');
INSERT INTO `pcd` VALUES ('411', '科尔沁右翼前旗', 'd', '408');
INSERT INTO `pcd` VALUES ('412', '科尔沁右翼中旗', 'd', '408');
INSERT INTO `pcd` VALUES ('413', '扎赉特旗', 'd', '408');
INSERT INTO `pcd` VALUES ('414', '突泉县', 'd', '408');
INSERT INTO `pcd` VALUES ('415', '通辽', 'c', '356');
INSERT INTO `pcd` VALUES ('416', '科尔沁区', 'd', '415');
INSERT INTO `pcd` VALUES ('417', '霍林郭勒市', 'd', '415');
INSERT INTO `pcd` VALUES ('418', '科尔沁左翼中旗', 'd', '415');
INSERT INTO `pcd` VALUES ('419', '科尔沁左翼后旗', 'd', '415');
INSERT INTO `pcd` VALUES ('420', '开鲁县', 'd', '415');
INSERT INTO `pcd` VALUES ('421', '库伦旗', 'd', '415');
INSERT INTO `pcd` VALUES ('422', '奈曼旗', 'd', '415');
INSERT INTO `pcd` VALUES ('423', '扎鲁特旗', 'd', '415');
INSERT INTO `pcd` VALUES ('424', '锡林郭勒盟', 'c', '356');
INSERT INTO `pcd` VALUES ('425', '二连浩特市', 'd', '424');
INSERT INTO `pcd` VALUES ('426', '锡林浩特市', 'd', '424');
INSERT INTO `pcd` VALUES ('427', '阿巴嘎旗', 'd', '424');
INSERT INTO `pcd` VALUES ('428', '苏尼特左旗', 'd', '424');
INSERT INTO `pcd` VALUES ('429', '苏尼特右旗', 'd', '424');
INSERT INTO `pcd` VALUES ('430', '东乌珠穆沁旗', 'd', '424');
INSERT INTO `pcd` VALUES ('431', '西乌珠穆沁旗', 'd', '424');
INSERT INTO `pcd` VALUES ('432', '太仆寺旗', 'd', '424');
INSERT INTO `pcd` VALUES ('433', '镶黄旗', 'd', '424');
INSERT INTO `pcd` VALUES ('434', '正镶白旗', 'd', '424');
INSERT INTO `pcd` VALUES ('435', '正蓝旗', 'd', '424');
INSERT INTO `pcd` VALUES ('436', '多伦县', 'd', '424');
INSERT INTO `pcd` VALUES ('437', '乌兰察布盟', 'c', '356');
INSERT INTO `pcd` VALUES ('438', '集宁市', 'd', '437');
INSERT INTO `pcd` VALUES ('439', '丰镇市', 'd', '437');
INSERT INTO `pcd` VALUES ('440', '卓资县', 'd', '437');
INSERT INTO `pcd` VALUES ('441', '化德县', 'd', '437');
INSERT INTO `pcd` VALUES ('442', '商都县', 'd', '437');
INSERT INTO `pcd` VALUES ('443', '兴和县', 'd', '437');
INSERT INTO `pcd` VALUES ('444', '凉城县', 'd', '437');
INSERT INTO `pcd` VALUES ('445', '察哈尔右翼前旗', 'd', '437');
INSERT INTO `pcd` VALUES ('446', '察哈尔右翼中旗', 'd', '437');
INSERT INTO `pcd` VALUES ('447', '察哈尔右翼后旗', 'd', '437');
INSERT INTO `pcd` VALUES ('448', '四子王旗', 'd', '437');
INSERT INTO `pcd` VALUES ('449', '伊克昭盟', 'c', '356');
INSERT INTO `pcd` VALUES ('450', '东胜市', 'd', '449');
INSERT INTO `pcd` VALUES ('451', '达拉特旗', 'd', '449');
INSERT INTO `pcd` VALUES ('452', '准格尔旗', 'd', '449');
INSERT INTO `pcd` VALUES ('453', '鄂托克前旗', 'd', '449');
INSERT INTO `pcd` VALUES ('454', '鄂托克旗', 'd', '449');
INSERT INTO `pcd` VALUES ('455', '杭锦旗', 'd', '449');
INSERT INTO `pcd` VALUES ('456', '乌审旗', 'd', '449');
INSERT INTO `pcd` VALUES ('457', '伊金霍洛旗', 'd', '449');
INSERT INTO `pcd` VALUES ('458', '巴彦淖尔盟', 'c', '356');
INSERT INTO `pcd` VALUES ('459', '临河市', 'd', '458');
INSERT INTO `pcd` VALUES ('460', '五原县', 'd', '458');
INSERT INTO `pcd` VALUES ('461', '磴口县', 'd', '458');
INSERT INTO `pcd` VALUES ('462', '乌拉特前旗', 'd', '458');
INSERT INTO `pcd` VALUES ('463', '乌拉特中旗', 'd', '458');
INSERT INTO `pcd` VALUES ('464', '乌拉特后旗', 'd', '458');
INSERT INTO `pcd` VALUES ('465', '杭锦后旗', 'd', '458');
INSERT INTO `pcd` VALUES ('466', '阿拉善盟', 'c', '356');
INSERT INTO `pcd` VALUES ('467', '阿拉善左旗', 'd', '466');
INSERT INTO `pcd` VALUES ('468', '阿拉善右旗', 'd', '466');
INSERT INTO `pcd` VALUES ('469', '额济纳旗', 'd', '466');
INSERT INTO `pcd` VALUES ('470', '辽宁', 'p', null);
INSERT INTO `pcd` VALUES ('471', '沈阳', 'c', '470');
INSERT INTO `pcd` VALUES ('472', '沈河区', 'd', '471');
INSERT INTO `pcd` VALUES ('473', '皇姑区', 'd', '471');
INSERT INTO `pcd` VALUES ('474', '和平区', 'd', '471');
INSERT INTO `pcd` VALUES ('475', '大东区', 'd', '471');
INSERT INTO `pcd` VALUES ('476', '铁西区', 'd', '471');
INSERT INTO `pcd` VALUES ('477', '苏家屯区', 'd', '471');
INSERT INTO `pcd` VALUES ('478', '东陵区', 'd', '471');
INSERT INTO `pcd` VALUES ('479', '于洪区', 'd', '471');
INSERT INTO `pcd` VALUES ('480', '新民市', 'd', '471');
INSERT INTO `pcd` VALUES ('481', '法库县', 'd', '471');
INSERT INTO `pcd` VALUES ('482', '辽中县', 'd', '471');
INSERT INTO `pcd` VALUES ('483', '康平县', 'd', '471');
INSERT INTO `pcd` VALUES ('484', '新城子区', 'd', '471');
INSERT INTO `pcd` VALUES ('485', '其他', 'd', '471');
INSERT INTO `pcd` VALUES ('486', '大连', 'c', '470');
INSERT INTO `pcd` VALUES ('487', '西岗区', 'd', '486');
INSERT INTO `pcd` VALUES ('488', '中山区', 'd', '486');
INSERT INTO `pcd` VALUES ('489', '沙河口区', 'd', '486');
INSERT INTO `pcd` VALUES ('490', '甘井子区', 'd', '486');
INSERT INTO `pcd` VALUES ('491', '旅顺口区', 'd', '486');
INSERT INTO `pcd` VALUES ('492', '金州区', 'd', '486');
INSERT INTO `pcd` VALUES ('493', '瓦房店市', 'd', '486');
INSERT INTO `pcd` VALUES ('494', '普兰店市', 'd', '486');
INSERT INTO `pcd` VALUES ('495', '庄河市', 'd', '486');
INSERT INTO `pcd` VALUES ('496', '长海县', 'd', '486');
INSERT INTO `pcd` VALUES ('497', '其他', 'd', '486');
INSERT INTO `pcd` VALUES ('498', '鞍山', 'c', '470');
INSERT INTO `pcd` VALUES ('499', '铁东区', 'd', '498');
INSERT INTO `pcd` VALUES ('500', '铁西区', 'd', '498');
INSERT INTO `pcd` VALUES ('501', '立山区', 'd', '498');
INSERT INTO `pcd` VALUES ('502', '千山区', 'd', '498');
INSERT INTO `pcd` VALUES ('503', '海城市', 'd', '498');
INSERT INTO `pcd` VALUES ('504', '台安县', 'd', '498');
INSERT INTO `pcd` VALUES ('505', '岫岩满族自治县', 'd', '498');
INSERT INTO `pcd` VALUES ('506', '其他', 'd', '498');
INSERT INTO `pcd` VALUES ('507', '抚顺', 'c', '470');
INSERT INTO `pcd` VALUES ('508', '顺城区', 'd', '507');
INSERT INTO `pcd` VALUES ('509', '新抚区', 'd', '507');
INSERT INTO `pcd` VALUES ('510', '东洲区', 'd', '507');
INSERT INTO `pcd` VALUES ('511', '望花区', 'd', '507');
INSERT INTO `pcd` VALUES ('512', '抚顺县', 'd', '507');
INSERT INTO `pcd` VALUES ('513', '清原满族自治县', 'd', '507');
INSERT INTO `pcd` VALUES ('514', '新宾满族自治县', 'd', '507');
INSERT INTO `pcd` VALUES ('515', '其他', 'd', '507');
INSERT INTO `pcd` VALUES ('516', '本溪', 'c', '470');
INSERT INTO `pcd` VALUES ('517', '平山区', 'd', '516');
INSERT INTO `pcd` VALUES ('518', '明山区', 'd', '516');
INSERT INTO `pcd` VALUES ('519', '溪湖区', 'd', '516');
INSERT INTO `pcd` VALUES ('520', '南芬区', 'd', '516');
INSERT INTO `pcd` VALUES ('521', '本溪满族自治县', 'd', '516');
INSERT INTO `pcd` VALUES ('522', '桓仁满族自治县', 'd', '516');
INSERT INTO `pcd` VALUES ('523', '其他', 'd', '516');
INSERT INTO `pcd` VALUES ('524', '丹东', 'c', '470');
INSERT INTO `pcd` VALUES ('525', '振兴区', 'd', '524');
INSERT INTO `pcd` VALUES ('526', '元宝区', 'd', '524');
INSERT INTO `pcd` VALUES ('527', '振安区', 'd', '524');
INSERT INTO `pcd` VALUES ('528', '东港市', 'd', '524');
INSERT INTO `pcd` VALUES ('529', '凤城市', 'd', '524');
INSERT INTO `pcd` VALUES ('530', '宽甸满族自治县', 'd', '524');
INSERT INTO `pcd` VALUES ('531', '其他', 'd', '524');
INSERT INTO `pcd` VALUES ('532', '锦州', 'c', '470');
INSERT INTO `pcd` VALUES ('533', '太和区', 'd', '532');
INSERT INTO `pcd` VALUES ('534', '古塔区', 'd', '532');
INSERT INTO `pcd` VALUES ('535', '凌河区', 'd', '532');
INSERT INTO `pcd` VALUES ('536', '凌海市', 'd', '532');
INSERT INTO `pcd` VALUES ('537', '黑山县', 'd', '532');
INSERT INTO `pcd` VALUES ('538', '义县', 'd', '532');
INSERT INTO `pcd` VALUES ('539', '北宁市', 'd', '532');
INSERT INTO `pcd` VALUES ('540', '其他', 'd', '532');
INSERT INTO `pcd` VALUES ('541', '营口', 'c', '470');
INSERT INTO `pcd` VALUES ('542', '站前区', 'd', '541');
INSERT INTO `pcd` VALUES ('543', '西市区', 'd', '541');
INSERT INTO `pcd` VALUES ('544', '鲅鱼圈区', 'd', '541');
INSERT INTO `pcd` VALUES ('545', '老边区', 'd', '541');
INSERT INTO `pcd` VALUES ('546', '大石桥市', 'd', '541');
INSERT INTO `pcd` VALUES ('547', '盖州市', 'd', '541');
INSERT INTO `pcd` VALUES ('548', '其他', 'd', '541');
INSERT INTO `pcd` VALUES ('549', '阜新', 'c', '470');
INSERT INTO `pcd` VALUES ('550', '海州区', 'd', '549');
INSERT INTO `pcd` VALUES ('551', '新邱区', 'd', '549');
INSERT INTO `pcd` VALUES ('552', '太平区', 'd', '549');
INSERT INTO `pcd` VALUES ('553', '清河门区', 'd', '549');
INSERT INTO `pcd` VALUES ('554', '细河区', 'd', '549');
INSERT INTO `pcd` VALUES ('555', '彰武县', 'd', '549');
INSERT INTO `pcd` VALUES ('556', '阜新蒙古族自治县', 'd', '549');
INSERT INTO `pcd` VALUES ('557', '其他', 'd', '549');
INSERT INTO `pcd` VALUES ('558', '辽阳', 'c', '470');
INSERT INTO `pcd` VALUES ('559', '白塔区', 'd', '558');
INSERT INTO `pcd` VALUES ('560', '文圣区', 'd', '558');
INSERT INTO `pcd` VALUES ('561', '宏伟区', 'd', '558');
INSERT INTO `pcd` VALUES ('562', '太子河区', 'd', '558');
INSERT INTO `pcd` VALUES ('563', '弓长岭区', 'd', '558');
INSERT INTO `pcd` VALUES ('564', '灯塔市', 'd', '558');
INSERT INTO `pcd` VALUES ('565', '辽阳县', 'd', '558');
INSERT INTO `pcd` VALUES ('566', '其他', 'd', '558');
INSERT INTO `pcd` VALUES ('567', '盘锦', 'c', '470');
INSERT INTO `pcd` VALUES ('568', '双台子区', 'd', '567');
INSERT INTO `pcd` VALUES ('569', '兴隆台区', 'd', '567');
INSERT INTO `pcd` VALUES ('570', '盘山县', 'd', '567');
INSERT INTO `pcd` VALUES ('571', '大洼县', 'd', '567');
INSERT INTO `pcd` VALUES ('572', '其他', 'd', '567');
INSERT INTO `pcd` VALUES ('573', '铁岭', 'c', '470');
INSERT INTO `pcd` VALUES ('574', '银州区', 'd', '573');
INSERT INTO `pcd` VALUES ('575', '清河区', 'd', '573');
INSERT INTO `pcd` VALUES ('576', '调兵山市', 'd', '573');
INSERT INTO `pcd` VALUES ('577', '开原市', 'd', '573');
INSERT INTO `pcd` VALUES ('578', '铁岭县', 'd', '573');
INSERT INTO `pcd` VALUES ('579', '昌图县', 'd', '573');
INSERT INTO `pcd` VALUES ('580', '西丰县', 'd', '573');
INSERT INTO `pcd` VALUES ('581', '其他', 'd', '573');
INSERT INTO `pcd` VALUES ('582', '朝阳', 'c', '470');
INSERT INTO `pcd` VALUES ('583', '双塔区', 'd', '582');
INSERT INTO `pcd` VALUES ('584', '龙城区', 'd', '582');
INSERT INTO `pcd` VALUES ('585', '凌源市', 'd', '582');
INSERT INTO `pcd` VALUES ('586', '北票市', 'd', '582');
INSERT INTO `pcd` VALUES ('587', '朝阳县', 'd', '582');
INSERT INTO `pcd` VALUES ('588', '建平县', 'd', '582');
INSERT INTO `pcd` VALUES ('589', '喀喇沁左翼蒙古族自治县', 'd', '582');
INSERT INTO `pcd` VALUES ('590', '其他', 'd', '582');
INSERT INTO `pcd` VALUES ('591', '葫芦岛', 'c', '470');
INSERT INTO `pcd` VALUES ('592', '龙港区', 'd', '591');
INSERT INTO `pcd` VALUES ('593', '南票区', 'd', '591');
INSERT INTO `pcd` VALUES ('594', '连山区', 'd', '591');
INSERT INTO `pcd` VALUES ('595', '兴城市', 'd', '591');
INSERT INTO `pcd` VALUES ('596', '绥中县', 'd', '591');
INSERT INTO `pcd` VALUES ('597', '建昌县', 'd', '591');
INSERT INTO `pcd` VALUES ('598', '其他', 'd', '591');
INSERT INTO `pcd` VALUES ('599', '其他', 'c', '470');
INSERT INTO `pcd` VALUES ('600', '其他', 'd', '599');
INSERT INTO `pcd` VALUES ('601', '吉林', 'p', null);
INSERT INTO `pcd` VALUES ('602', '长春', 'c', '601');
INSERT INTO `pcd` VALUES ('603', '朝阳区', 'd', '602');
INSERT INTO `pcd` VALUES ('604', '宽城区', 'd', '602');
INSERT INTO `pcd` VALUES ('605', '二道区', 'd', '602');
INSERT INTO `pcd` VALUES ('606', '南关区', 'd', '602');
INSERT INTO `pcd` VALUES ('607', '绿园区', 'd', '602');
INSERT INTO `pcd` VALUES ('608', '双阳区', 'd', '602');
INSERT INTO `pcd` VALUES ('609', '九台市', 'd', '602');
INSERT INTO `pcd` VALUES ('610', '榆树市', 'd', '602');
INSERT INTO `pcd` VALUES ('611', '德惠市', 'd', '602');
INSERT INTO `pcd` VALUES ('612', '农安县', 'd', '602');
INSERT INTO `pcd` VALUES ('613', '其他', 'd', '602');
INSERT INTO `pcd` VALUES ('614', '吉林', 'c', '601');
INSERT INTO `pcd` VALUES ('615', '船营区', 'd', '614');
INSERT INTO `pcd` VALUES ('616', '昌邑区', 'd', '614');
INSERT INTO `pcd` VALUES ('617', '龙潭区', 'd', '614');
INSERT INTO `pcd` VALUES ('618', '丰满区', 'd', '614');
INSERT INTO `pcd` VALUES ('619', '舒兰市', 'd', '614');
INSERT INTO `pcd` VALUES ('620', '桦甸市', 'd', '614');
INSERT INTO `pcd` VALUES ('621', '蛟河市', 'd', '614');
INSERT INTO `pcd` VALUES ('622', '磐石市', 'd', '614');
INSERT INTO `pcd` VALUES ('623', '永吉县', 'd', '614');
INSERT INTO `pcd` VALUES ('624', '其他', 'd', '614');
INSERT INTO `pcd` VALUES ('625', '四平', 'c', '601');
INSERT INTO `pcd` VALUES ('626', '铁西区', 'd', '625');
INSERT INTO `pcd` VALUES ('627', '铁东区', 'd', '625');
INSERT INTO `pcd` VALUES ('628', '公主岭市', 'd', '625');
INSERT INTO `pcd` VALUES ('629', '双辽市', 'd', '625');
INSERT INTO `pcd` VALUES ('630', '梨树县', 'd', '625');
INSERT INTO `pcd` VALUES ('631', '伊通满族自治县', 'd', '625');
INSERT INTO `pcd` VALUES ('632', '其他', 'd', '625');
INSERT INTO `pcd` VALUES ('633', '辽源', 'c', '601');
INSERT INTO `pcd` VALUES ('634', '龙山区', 'd', '633');
INSERT INTO `pcd` VALUES ('635', '西安区', 'd', '633');
INSERT INTO `pcd` VALUES ('636', '东辽县', 'd', '633');
INSERT INTO `pcd` VALUES ('637', '东丰县', 'd', '633');
INSERT INTO `pcd` VALUES ('638', '其他', 'd', '633');
INSERT INTO `pcd` VALUES ('639', '通化', 'c', '601');
INSERT INTO `pcd` VALUES ('640', '东昌区', 'd', '639');
INSERT INTO `pcd` VALUES ('641', '二道江区', 'd', '639');
INSERT INTO `pcd` VALUES ('642', '梅河口市', 'd', '639');
INSERT INTO `pcd` VALUES ('643', '集安市', 'd', '639');
INSERT INTO `pcd` VALUES ('644', '通化县', 'd', '639');
INSERT INTO `pcd` VALUES ('645', '辉南县', 'd', '639');
INSERT INTO `pcd` VALUES ('646', '柳河县', 'd', '639');
INSERT INTO `pcd` VALUES ('647', '其他', 'd', '639');
INSERT INTO `pcd` VALUES ('648', '白山', 'c', '601');
INSERT INTO `pcd` VALUES ('649', '八道江区', 'd', '648');
INSERT INTO `pcd` VALUES ('650', '江源区', 'd', '648');
INSERT INTO `pcd` VALUES ('651', '临江市', 'd', '648');
INSERT INTO `pcd` VALUES ('652', '靖宇县', 'd', '648');
INSERT INTO `pcd` VALUES ('653', '抚松县', 'd', '648');
INSERT INTO `pcd` VALUES ('654', '长白朝鲜族自治县', 'd', '648');
INSERT INTO `pcd` VALUES ('655', '其他', 'd', '648');
INSERT INTO `pcd` VALUES ('656', '松原', 'c', '601');
INSERT INTO `pcd` VALUES ('657', '宁江区', 'd', '656');
INSERT INTO `pcd` VALUES ('658', '乾安县', 'd', '656');
INSERT INTO `pcd` VALUES ('659', '长岭县', 'd', '656');
INSERT INTO `pcd` VALUES ('660', '扶余县', 'd', '656');
INSERT INTO `pcd` VALUES ('661', '前郭尔罗斯蒙古族自治县', 'd', '656');
INSERT INTO `pcd` VALUES ('662', '其他', 'd', '656');
INSERT INTO `pcd` VALUES ('663', '白城', 'c', '601');
INSERT INTO `pcd` VALUES ('664', '洮北区', 'd', '663');
INSERT INTO `pcd` VALUES ('665', '大安市', 'd', '663');
INSERT INTO `pcd` VALUES ('666', '洮南市', 'd', '663');
INSERT INTO `pcd` VALUES ('667', '镇赉县', 'd', '663');
INSERT INTO `pcd` VALUES ('668', '通榆县', 'd', '663');
INSERT INTO `pcd` VALUES ('669', '其他', 'd', '663');
INSERT INTO `pcd` VALUES ('670', '延边朝鲜族自治州', 'c', '601');
INSERT INTO `pcd` VALUES ('671', '延吉市', 'd', '670');
INSERT INTO `pcd` VALUES ('672', '图们市', 'd', '670');
INSERT INTO `pcd` VALUES ('673', '敦化市', 'd', '670');
INSERT INTO `pcd` VALUES ('674', '龙井市', 'd', '670');
INSERT INTO `pcd` VALUES ('675', '珲春市', 'd', '670');
INSERT INTO `pcd` VALUES ('676', '和龙市', 'd', '670');
INSERT INTO `pcd` VALUES ('677', '安图县', 'd', '670');
INSERT INTO `pcd` VALUES ('678', '汪清县', 'd', '670');
INSERT INTO `pcd` VALUES ('679', '其他', 'd', '670');
INSERT INTO `pcd` VALUES ('680', '其他', 'c', '601');
INSERT INTO `pcd` VALUES ('681', '其他', 'd', '680');
INSERT INTO `pcd` VALUES ('682', '黑龙江', 'p', null);
INSERT INTO `pcd` VALUES ('683', '哈尔滨', 'c', '682');
INSERT INTO `pcd` VALUES ('684', '松北区', 'd', '683');
INSERT INTO `pcd` VALUES ('685', '道里区', 'd', '683');
INSERT INTO `pcd` VALUES ('686', '南岗区', 'd', '683');
INSERT INTO `pcd` VALUES ('687', '平房区', 'd', '683');
INSERT INTO `pcd` VALUES ('688', '香坊区', 'd', '683');
INSERT INTO `pcd` VALUES ('689', '道外区', 'd', '683');
INSERT INTO `pcd` VALUES ('690', '呼兰区', 'd', '683');
INSERT INTO `pcd` VALUES ('691', '阿城区', 'd', '683');
INSERT INTO `pcd` VALUES ('692', '双城市', 'd', '683');
INSERT INTO `pcd` VALUES ('693', '尚志市', 'd', '683');
INSERT INTO `pcd` VALUES ('694', '五常市', 'd', '683');
INSERT INTO `pcd` VALUES ('695', '宾县', 'd', '683');
INSERT INTO `pcd` VALUES ('696', '方正县', 'd', '683');
INSERT INTO `pcd` VALUES ('697', '通河县', 'd', '683');
INSERT INTO `pcd` VALUES ('698', '巴彦县', 'd', '683');
INSERT INTO `pcd` VALUES ('699', '延寿县', 'd', '683');
INSERT INTO `pcd` VALUES ('700', '木兰县', 'd', '683');
INSERT INTO `pcd` VALUES ('701', '依兰县', 'd', '683');
INSERT INTO `pcd` VALUES ('702', '其他', 'd', '683');
INSERT INTO `pcd` VALUES ('703', '齐齐哈尔', 'c', '682');
INSERT INTO `pcd` VALUES ('704', '龙沙区', 'd', '703');
INSERT INTO `pcd` VALUES ('705', '昂昂溪区', 'd', '703');
INSERT INTO `pcd` VALUES ('706', '铁锋区', 'd', '703');
INSERT INTO `pcd` VALUES ('707', '建华区', 'd', '703');
INSERT INTO `pcd` VALUES ('708', '富拉尔基区', 'd', '703');
INSERT INTO `pcd` VALUES ('709', '碾子山区', 'd', '703');
INSERT INTO `pcd` VALUES ('710', '梅里斯达斡尔族区', 'd', '703');
INSERT INTO `pcd` VALUES ('711', '讷河市', 'd', '703');
INSERT INTO `pcd` VALUES ('712', '富裕县', 'd', '703');
INSERT INTO `pcd` VALUES ('713', '拜泉县', 'd', '703');
INSERT INTO `pcd` VALUES ('714', '甘南县', 'd', '703');
INSERT INTO `pcd` VALUES ('715', '依安县', 'd', '703');
INSERT INTO `pcd` VALUES ('716', '克山县', 'd', '703');
INSERT INTO `pcd` VALUES ('717', '泰来县', 'd', '703');
INSERT INTO `pcd` VALUES ('718', '克东县', 'd', '703');
INSERT INTO `pcd` VALUES ('719', '龙江县', 'd', '703');
INSERT INTO `pcd` VALUES ('720', '其他', 'd', '703');
INSERT INTO `pcd` VALUES ('721', '鹤岗', 'c', '682');
INSERT INTO `pcd` VALUES ('722', '兴山区', 'd', '721');
INSERT INTO `pcd` VALUES ('723', '工农区', 'd', '721');
INSERT INTO `pcd` VALUES ('724', '南山区', 'd', '721');
INSERT INTO `pcd` VALUES ('725', '兴安区', 'd', '721');
INSERT INTO `pcd` VALUES ('726', '向阳区', 'd', '721');
INSERT INTO `pcd` VALUES ('727', '东山区', 'd', '721');
INSERT INTO `pcd` VALUES ('728', '萝北县', 'd', '721');
INSERT INTO `pcd` VALUES ('729', '绥滨县', 'd', '721');
INSERT INTO `pcd` VALUES ('730', '其他', 'd', '721');
INSERT INTO `pcd` VALUES ('731', '双鸭山', 'c', '682');
INSERT INTO `pcd` VALUES ('732', '尖山区', 'd', '731');
INSERT INTO `pcd` VALUES ('733', '岭东区', 'd', '731');
INSERT INTO `pcd` VALUES ('734', '四方台区', 'd', '731');
INSERT INTO `pcd` VALUES ('735', '宝山区', 'd', '731');
INSERT INTO `pcd` VALUES ('736', '集贤县', 'd', '731');
INSERT INTO `pcd` VALUES ('737', '宝清县', 'd', '731');
INSERT INTO `pcd` VALUES ('738', '友谊县', 'd', '731');
INSERT INTO `pcd` VALUES ('739', '饶河县', 'd', '731');
INSERT INTO `pcd` VALUES ('740', '其他', 'd', '731');
INSERT INTO `pcd` VALUES ('741', '鸡西', 'c', '682');
INSERT INTO `pcd` VALUES ('742', '鸡冠区', 'd', '741');
INSERT INTO `pcd` VALUES ('743', '恒山区', 'd', '741');
INSERT INTO `pcd` VALUES ('744', '城子河区', 'd', '741');
INSERT INTO `pcd` VALUES ('745', '滴道区', 'd', '741');
INSERT INTO `pcd` VALUES ('746', '梨树区', 'd', '741');
INSERT INTO `pcd` VALUES ('747', '麻山区', 'd', '741');
INSERT INTO `pcd` VALUES ('748', '密山市', 'd', '741');
INSERT INTO `pcd` VALUES ('749', '虎林市', 'd', '741');
INSERT INTO `pcd` VALUES ('750', '鸡东县', 'd', '741');
INSERT INTO `pcd` VALUES ('751', '其他', 'd', '741');
INSERT INTO `pcd` VALUES ('752', '大庆', 'c', '682');
INSERT INTO `pcd` VALUES ('753', '萨尔图区', 'd', '752');
INSERT INTO `pcd` VALUES ('754', '红岗区', 'd', '752');
INSERT INTO `pcd` VALUES ('755', '龙凤区', 'd', '752');
INSERT INTO `pcd` VALUES ('756', '让胡路区', 'd', '752');
INSERT INTO `pcd` VALUES ('757', '大同区', 'd', '752');
INSERT INTO `pcd` VALUES ('758', '林甸县', 'd', '752');
INSERT INTO `pcd` VALUES ('759', '肇州县', 'd', '752');
INSERT INTO `pcd` VALUES ('760', '肇源县', 'd', '752');
INSERT INTO `pcd` VALUES ('761', '杜尔伯特蒙古族自治县', 'd', '752');
INSERT INTO `pcd` VALUES ('762', '其他', 'd', '752');
INSERT INTO `pcd` VALUES ('763', '伊春', 'c', '682');
INSERT INTO `pcd` VALUES ('764', '伊春区', 'd', '763');
INSERT INTO `pcd` VALUES ('765', '带岭区', 'd', '763');
INSERT INTO `pcd` VALUES ('766', '南岔区', 'd', '763');
INSERT INTO `pcd` VALUES ('767', '金山屯区', 'd', '763');
INSERT INTO `pcd` VALUES ('768', '西林区', 'd', '763');
INSERT INTO `pcd` VALUES ('769', '美溪区', 'd', '763');
INSERT INTO `pcd` VALUES ('770', '乌马河区', 'd', '763');
INSERT INTO `pcd` VALUES ('771', '翠峦区', 'd', '763');
INSERT INTO `pcd` VALUES ('772', '友好区', 'd', '763');
INSERT INTO `pcd` VALUES ('773', '上甘岭区', 'd', '763');
INSERT INTO `pcd` VALUES ('774', '五营区', 'd', '763');
INSERT INTO `pcd` VALUES ('775', '红星区', 'd', '763');
INSERT INTO `pcd` VALUES ('776', '新青区', 'd', '763');
INSERT INTO `pcd` VALUES ('777', '汤旺河区', 'd', '763');
INSERT INTO `pcd` VALUES ('778', '乌伊岭区', 'd', '763');
INSERT INTO `pcd` VALUES ('779', '铁力市', 'd', '763');
INSERT INTO `pcd` VALUES ('780', '嘉荫县', 'd', '763');
INSERT INTO `pcd` VALUES ('781', '其他', 'd', '763');
INSERT INTO `pcd` VALUES ('782', '牡丹江', 'c', '682');
INSERT INTO `pcd` VALUES ('783', '爱民区', 'd', '782');
INSERT INTO `pcd` VALUES ('784', '东安区', 'd', '782');
INSERT INTO `pcd` VALUES ('785', '阳明区', 'd', '782');
INSERT INTO `pcd` VALUES ('786', '西安区', 'd', '782');
INSERT INTO `pcd` VALUES ('787', '绥芬河市', 'd', '782');
INSERT INTO `pcd` VALUES ('788', '宁安市', 'd', '782');
INSERT INTO `pcd` VALUES ('789', '海林市', 'd', '782');
INSERT INTO `pcd` VALUES ('790', '穆棱市', 'd', '782');
INSERT INTO `pcd` VALUES ('791', '林口县', 'd', '782');
INSERT INTO `pcd` VALUES ('792', '东宁县', 'd', '782');
INSERT INTO `pcd` VALUES ('793', '其他', 'd', '782');
INSERT INTO `pcd` VALUES ('794', '佳木斯', 'c', '682');
INSERT INTO `pcd` VALUES ('795', '向阳区', 'd', '794');
INSERT INTO `pcd` VALUES ('796', '前进区', 'd', '794');
INSERT INTO `pcd` VALUES ('797', '东风区', 'd', '794');
INSERT INTO `pcd` VALUES ('798', '郊区', 'd', '794');
INSERT INTO `pcd` VALUES ('799', '同江市', 'd', '794');
INSERT INTO `pcd` VALUES ('800', '富锦市', 'd', '794');
INSERT INTO `pcd` VALUES ('801', '桦川县', 'd', '794');
INSERT INTO `pcd` VALUES ('802', '抚远县', 'd', '794');
INSERT INTO `pcd` VALUES ('803', '桦南县', 'd', '794');
INSERT INTO `pcd` VALUES ('804', '汤原县', 'd', '794');
INSERT INTO `pcd` VALUES ('805', '其他', 'd', '794');
INSERT INTO `pcd` VALUES ('806', '七台河', 'c', '682');
INSERT INTO `pcd` VALUES ('807', '桃山区', 'd', '806');
INSERT INTO `pcd` VALUES ('808', '新兴区', 'd', '806');
INSERT INTO `pcd` VALUES ('809', '茄子河区', 'd', '806');
INSERT INTO `pcd` VALUES ('810', '勃利县', 'd', '806');
INSERT INTO `pcd` VALUES ('811', '其他', 'd', '806');
INSERT INTO `pcd` VALUES ('812', '黑河', 'c', '682');
INSERT INTO `pcd` VALUES ('813', '爱辉区', 'd', '812');
INSERT INTO `pcd` VALUES ('814', '北安市', 'd', '812');
INSERT INTO `pcd` VALUES ('815', '五大连池市', 'd', '812');
INSERT INTO `pcd` VALUES ('816', '逊克县', 'd', '812');
INSERT INTO `pcd` VALUES ('817', '嫩江县', 'd', '812');
INSERT INTO `pcd` VALUES ('818', '孙吴县', 'd', '812');
INSERT INTO `pcd` VALUES ('819', '其他', 'd', '812');
INSERT INTO `pcd` VALUES ('820', '绥化', 'c', '682');
INSERT INTO `pcd` VALUES ('821', '北林区', 'd', '820');
INSERT INTO `pcd` VALUES ('822', '安达市', 'd', '820');
INSERT INTO `pcd` VALUES ('823', '肇东市', 'd', '820');
INSERT INTO `pcd` VALUES ('824', '海伦市', 'd', '820');
INSERT INTO `pcd` VALUES ('825', '绥棱县', 'd', '820');
INSERT INTO `pcd` VALUES ('826', '兰西县', 'd', '820');
INSERT INTO `pcd` VALUES ('827', '明水县', 'd', '820');
INSERT INTO `pcd` VALUES ('828', '青冈县', 'd', '820');
INSERT INTO `pcd` VALUES ('829', '庆安县', 'd', '820');
INSERT INTO `pcd` VALUES ('830', '望奎县', 'd', '820');
INSERT INTO `pcd` VALUES ('831', '其他', 'd', '820');
INSERT INTO `pcd` VALUES ('832', '大兴安岭地区', 'c', '682');
INSERT INTO `pcd` VALUES ('833', '呼玛县', 'd', '832');
INSERT INTO `pcd` VALUES ('834', '塔河县', 'd', '832');
INSERT INTO `pcd` VALUES ('835', '漠河县', 'd', '832');
INSERT INTO `pcd` VALUES ('836', '大兴安岭辖区', 'd', '832');
INSERT INTO `pcd` VALUES ('837', '其他', 'd', '832');
INSERT INTO `pcd` VALUES ('838', '其他', 'c', '682');
INSERT INTO `pcd` VALUES ('839', '其他', 'd', '838');
INSERT INTO `pcd` VALUES ('840', '上海', 'p', null);
INSERT INTO `pcd` VALUES ('841', '上海', 'c', '840');
INSERT INTO `pcd` VALUES ('842', '黄浦区', 'd', '841');
INSERT INTO `pcd` VALUES ('843', '卢湾区', 'd', '841');
INSERT INTO `pcd` VALUES ('844', '徐汇区', 'd', '841');
INSERT INTO `pcd` VALUES ('845', '长宁区', 'd', '841');
INSERT INTO `pcd` VALUES ('846', '静安区', 'd', '841');
INSERT INTO `pcd` VALUES ('847', '普陀区', 'd', '841');
INSERT INTO `pcd` VALUES ('848', '闸北区', 'd', '841');
INSERT INTO `pcd` VALUES ('849', '虹口区', 'd', '841');
INSERT INTO `pcd` VALUES ('850', '杨浦区', 'd', '841');
INSERT INTO `pcd` VALUES ('851', '宝山区', 'd', '841');
INSERT INTO `pcd` VALUES ('852', '闵行区', 'd', '841');
INSERT INTO `pcd` VALUES ('853', '嘉定区', 'd', '841');
INSERT INTO `pcd` VALUES ('854', '松江区', 'd', '841');
INSERT INTO `pcd` VALUES ('855', '金山区', 'd', '841');
INSERT INTO `pcd` VALUES ('856', '青浦区', 'd', '841');
INSERT INTO `pcd` VALUES ('857', '南汇区', 'd', '841');
INSERT INTO `pcd` VALUES ('858', '奉贤区', 'd', '841');
INSERT INTO `pcd` VALUES ('859', '浦东新区', 'd', '841');
INSERT INTO `pcd` VALUES ('860', '崇明县', 'd', '841');
INSERT INTO `pcd` VALUES ('861', '其他', 'd', '841');
INSERT INTO `pcd` VALUES ('862', '江苏', 'p', null);
INSERT INTO `pcd` VALUES ('863', '南京', 'c', '862');
INSERT INTO `pcd` VALUES ('864', '玄武区', 'd', '863');
INSERT INTO `pcd` VALUES ('865', '白下区', 'd', '863');
INSERT INTO `pcd` VALUES ('866', '秦淮区', 'd', '863');
INSERT INTO `pcd` VALUES ('867', '建邺区', 'd', '863');
INSERT INTO `pcd` VALUES ('868', '鼓楼区', 'd', '863');
INSERT INTO `pcd` VALUES ('869', '下关区', 'd', '863');
INSERT INTO `pcd` VALUES ('870', '栖霞区', 'd', '863');
INSERT INTO `pcd` VALUES ('871', '雨花台区', 'd', '863');
INSERT INTO `pcd` VALUES ('872', '浦口区', 'd', '863');
INSERT INTO `pcd` VALUES ('873', '江宁区', 'd', '863');
INSERT INTO `pcd` VALUES ('874', '六合区', 'd', '863');
INSERT INTO `pcd` VALUES ('875', '溧水县', 'd', '863');
INSERT INTO `pcd` VALUES ('876', '高淳县', 'd', '863');
INSERT INTO `pcd` VALUES ('877', '其他', 'd', '863');
INSERT INTO `pcd` VALUES ('878', '苏州', 'c', '862');
INSERT INTO `pcd` VALUES ('879', '金阊区', 'd', '878');
INSERT INTO `pcd` VALUES ('880', '平江区', 'd', '878');
INSERT INTO `pcd` VALUES ('881', '沧浪区', 'd', '878');
INSERT INTO `pcd` VALUES ('882', '虎丘区', 'd', '878');
INSERT INTO `pcd` VALUES ('883', '吴中区', 'd', '878');
INSERT INTO `pcd` VALUES ('884', '相城区', 'd', '878');
INSERT INTO `pcd` VALUES ('885', '常熟市', 'd', '878');
INSERT INTO `pcd` VALUES ('886', '张家港市', 'd', '878');
INSERT INTO `pcd` VALUES ('887', '昆山市', 'd', '878');
INSERT INTO `pcd` VALUES ('888', '吴江市', 'd', '878');
INSERT INTO `pcd` VALUES ('889', '太仓市', 'd', '878');
INSERT INTO `pcd` VALUES ('890', '其他', 'd', '878');
INSERT INTO `pcd` VALUES ('891', '无锡', 'c', '862');
INSERT INTO `pcd` VALUES ('892', '崇安区', 'd', '891');
INSERT INTO `pcd` VALUES ('893', '南长区', 'd', '891');
INSERT INTO `pcd` VALUES ('894', '北塘区', 'd', '891');
INSERT INTO `pcd` VALUES ('895', '滨湖区', 'd', '891');
INSERT INTO `pcd` VALUES ('896', '锡山区', 'd', '891');
INSERT INTO `pcd` VALUES ('897', '惠山区', 'd', '891');
INSERT INTO `pcd` VALUES ('898', '江阴市', 'd', '891');
INSERT INTO `pcd` VALUES ('899', '宜兴市', 'd', '891');
INSERT INTO `pcd` VALUES ('900', '其他', 'd', '891');
INSERT INTO `pcd` VALUES ('901', '常州', 'c', '862');
INSERT INTO `pcd` VALUES ('902', '钟楼区', 'd', '901');
INSERT INTO `pcd` VALUES ('903', '天宁区', 'd', '901');
INSERT INTO `pcd` VALUES ('904', '戚墅堰区', 'd', '901');
INSERT INTO `pcd` VALUES ('905', '新北区', 'd', '901');
INSERT INTO `pcd` VALUES ('906', '武进区', 'd', '901');
INSERT INTO `pcd` VALUES ('907', '金坛市', 'd', '901');
INSERT INTO `pcd` VALUES ('908', '溧阳市', 'd', '901');
INSERT INTO `pcd` VALUES ('909', '其他', 'd', '901');
INSERT INTO `pcd` VALUES ('910', '镇江', 'c', '862');
INSERT INTO `pcd` VALUES ('911', '京口区', 'd', '910');
INSERT INTO `pcd` VALUES ('912', '润州区', 'd', '910');
INSERT INTO `pcd` VALUES ('913', '丹徒区', 'd', '910');
INSERT INTO `pcd` VALUES ('914', '丹阳市', 'd', '910');
INSERT INTO `pcd` VALUES ('915', '扬中市', 'd', '910');
INSERT INTO `pcd` VALUES ('916', '句容市', 'd', '910');
INSERT INTO `pcd` VALUES ('917', '其他', 'd', '910');
INSERT INTO `pcd` VALUES ('918', '南通', 'c', '862');
INSERT INTO `pcd` VALUES ('919', '崇川区', 'd', '918');
INSERT INTO `pcd` VALUES ('920', '港闸区', 'd', '918');
INSERT INTO `pcd` VALUES ('921', '通州市', 'd', '918');
INSERT INTO `pcd` VALUES ('922', '如皋市', 'd', '918');
INSERT INTO `pcd` VALUES ('923', '海门市', 'd', '918');
INSERT INTO `pcd` VALUES ('924', '启东市', 'd', '918');
INSERT INTO `pcd` VALUES ('925', '海安县', 'd', '918');
INSERT INTO `pcd` VALUES ('926', '如东县', 'd', '918');
INSERT INTO `pcd` VALUES ('927', '其他', 'd', '918');
INSERT INTO `pcd` VALUES ('928', '泰州', 'c', '862');
INSERT INTO `pcd` VALUES ('929', '海陵区', 'd', '928');
INSERT INTO `pcd` VALUES ('930', '高港区', 'd', '928');
INSERT INTO `pcd` VALUES ('931', '姜堰市', 'd', '928');
INSERT INTO `pcd` VALUES ('932', '泰兴市', 'd', '928');
INSERT INTO `pcd` VALUES ('933', '靖江市', 'd', '928');
INSERT INTO `pcd` VALUES ('934', '兴化市', 'd', '928');
INSERT INTO `pcd` VALUES ('935', '其他', 'd', '928');
INSERT INTO `pcd` VALUES ('936', '扬州', 'c', '862');
INSERT INTO `pcd` VALUES ('937', '广陵区', 'd', '936');
INSERT INTO `pcd` VALUES ('938', '维扬区', 'd', '936');
INSERT INTO `pcd` VALUES ('939', '邗江区', 'd', '936');
INSERT INTO `pcd` VALUES ('940', '江都市', 'd', '936');
INSERT INTO `pcd` VALUES ('941', '仪征市', 'd', '936');
INSERT INTO `pcd` VALUES ('942', '高邮市', 'd', '936');
INSERT INTO `pcd` VALUES ('943', '宝应县', 'd', '936');
INSERT INTO `pcd` VALUES ('944', '其他', 'd', '936');
INSERT INTO `pcd` VALUES ('945', '盐城', 'c', '862');
INSERT INTO `pcd` VALUES ('946', '亭湖区', 'd', '945');
INSERT INTO `pcd` VALUES ('947', '盐都区', 'd', '945');
INSERT INTO `pcd` VALUES ('948', '大丰市', 'd', '945');
INSERT INTO `pcd` VALUES ('949', '东台市', 'd', '945');
INSERT INTO `pcd` VALUES ('950', '建湖县', 'd', '945');
INSERT INTO `pcd` VALUES ('951', '射阳县', 'd', '945');
INSERT INTO `pcd` VALUES ('952', '阜宁县', 'd', '945');
INSERT INTO `pcd` VALUES ('953', '滨海县', 'd', '945');
INSERT INTO `pcd` VALUES ('954', '响水县', 'd', '945');
INSERT INTO `pcd` VALUES ('955', '其他', 'd', '945');
INSERT INTO `pcd` VALUES ('956', '连云港', 'c', '862');
INSERT INTO `pcd` VALUES ('957', '新浦区', 'd', '956');
INSERT INTO `pcd` VALUES ('958', '海州区', 'd', '956');
INSERT INTO `pcd` VALUES ('959', '连云区', 'd', '956');
INSERT INTO `pcd` VALUES ('960', '东海县', 'd', '956');
INSERT INTO `pcd` VALUES ('961', '灌云县', 'd', '956');
INSERT INTO `pcd` VALUES ('962', '赣榆县', 'd', '956');
INSERT INTO `pcd` VALUES ('963', '灌南县', 'd', '956');
INSERT INTO `pcd` VALUES ('964', '其他', 'd', '956');
INSERT INTO `pcd` VALUES ('965', '徐州', 'c', '862');
INSERT INTO `pcd` VALUES ('966', '云龙区', 'd', '965');
INSERT INTO `pcd` VALUES ('967', '鼓楼区', 'd', '965');
INSERT INTO `pcd` VALUES ('968', '九里区', 'd', '965');
INSERT INTO `pcd` VALUES ('969', '泉山区', 'd', '965');
INSERT INTO `pcd` VALUES ('970', '贾汪区', 'd', '965');
INSERT INTO `pcd` VALUES ('971', '邳州市', 'd', '965');
INSERT INTO `pcd` VALUES ('972', '新沂市', 'd', '965');
INSERT INTO `pcd` VALUES ('973', '铜山县', 'd', '965');
INSERT INTO `pcd` VALUES ('974', '睢宁县', 'd', '965');
INSERT INTO `pcd` VALUES ('975', '沛县', 'd', '965');
INSERT INTO `pcd` VALUES ('976', '丰县', 'd', '965');
INSERT INTO `pcd` VALUES ('977', '其他', 'd', '965');
INSERT INTO `pcd` VALUES ('978', '淮安', 'c', '862');
INSERT INTO `pcd` VALUES ('979', '清河区', 'd', '978');
INSERT INTO `pcd` VALUES ('980', '清浦区', 'd', '978');
INSERT INTO `pcd` VALUES ('981', '楚州区', 'd', '978');
INSERT INTO `pcd` VALUES ('982', '淮阴区', 'd', '978');
INSERT INTO `pcd` VALUES ('983', '涟水县', 'd', '978');
INSERT INTO `pcd` VALUES ('984', '洪泽县', 'd', '978');
INSERT INTO `pcd` VALUES ('985', '金湖县', 'd', '978');
INSERT INTO `pcd` VALUES ('986', '盱眙县', 'd', '978');
INSERT INTO `pcd` VALUES ('987', '其他', 'd', '978');
INSERT INTO `pcd` VALUES ('988', '宿迁', 'c', '862');
INSERT INTO `pcd` VALUES ('989', '宿城区', 'd', '988');
INSERT INTO `pcd` VALUES ('990', '宿豫区', 'd', '988');
INSERT INTO `pcd` VALUES ('991', '沭阳县', 'd', '988');
INSERT INTO `pcd` VALUES ('992', '泗阳县', 'd', '988');
INSERT INTO `pcd` VALUES ('993', '泗洪县', 'd', '988');
INSERT INTO `pcd` VALUES ('994', '其他', 'd', '988');
INSERT INTO `pcd` VALUES ('995', '其他', 'c', '862');
INSERT INTO `pcd` VALUES ('996', '其他', 'd', '995');
INSERT INTO `pcd` VALUES ('997', '浙江', 'p', null);
INSERT INTO `pcd` VALUES ('998', '杭州', 'c', '997');
INSERT INTO `pcd` VALUES ('999', '拱墅区', 'd', '998');
INSERT INTO `pcd` VALUES ('1000', '西湖区', 'd', '998');
INSERT INTO `pcd` VALUES ('1001', '上城区', 'd', '998');
INSERT INTO `pcd` VALUES ('1002', '下城区', 'd', '998');
INSERT INTO `pcd` VALUES ('1003', '江干区', 'd', '998');
INSERT INTO `pcd` VALUES ('1004', '滨江区', 'd', '998');
INSERT INTO `pcd` VALUES ('1005', '余杭区', 'd', '998');
INSERT INTO `pcd` VALUES ('1006', '萧山区', 'd', '998');
INSERT INTO `pcd` VALUES ('1007', '建德市', 'd', '998');
INSERT INTO `pcd` VALUES ('1008', '富阳市', 'd', '998');
INSERT INTO `pcd` VALUES ('1009', '临安市', 'd', '998');
INSERT INTO `pcd` VALUES ('1010', '桐庐县', 'd', '998');
INSERT INTO `pcd` VALUES ('1011', '淳安县', 'd', '998');
INSERT INTO `pcd` VALUES ('1012', '其他', 'd', '998');
INSERT INTO `pcd` VALUES ('1013', '宁波', 'c', '997');
INSERT INTO `pcd` VALUES ('1014', '海曙区', 'd', '1013');
INSERT INTO `pcd` VALUES ('1015', '江东区', 'd', '1013');
INSERT INTO `pcd` VALUES ('1016', '江北区', 'd', '1013');
INSERT INTO `pcd` VALUES ('1017', '镇海区', 'd', '1013');
INSERT INTO `pcd` VALUES ('1018', '北仑区', 'd', '1013');
INSERT INTO `pcd` VALUES ('1019', '鄞州区', 'd', '1013');
INSERT INTO `pcd` VALUES ('1020', '余姚市', 'd', '1013');
INSERT INTO `pcd` VALUES ('1021', '慈溪市', 'd', '1013');
INSERT INTO `pcd` VALUES ('1022', '奉化市', 'd', '1013');
INSERT INTO `pcd` VALUES ('1023', '宁海县', 'd', '1013');
INSERT INTO `pcd` VALUES ('1024', '象山县', 'd', '1013');
INSERT INTO `pcd` VALUES ('1025', '其他', 'd', '1013');
INSERT INTO `pcd` VALUES ('1026', '温州', 'c', '997');
INSERT INTO `pcd` VALUES ('1027', '鹿城区', 'd', '1026');
INSERT INTO `pcd` VALUES ('1028', '龙湾区', 'd', '1026');
INSERT INTO `pcd` VALUES ('1029', '瓯海区', 'd', '1026');
INSERT INTO `pcd` VALUES ('1030', '瑞安市', 'd', '1026');
INSERT INTO `pcd` VALUES ('1031', '乐清市', 'd', '1026');
INSERT INTO `pcd` VALUES ('1032', '永嘉县', 'd', '1026');
INSERT INTO `pcd` VALUES ('1033', '洞头县', 'd', '1026');
INSERT INTO `pcd` VALUES ('1034', '平阳县', 'd', '1026');
INSERT INTO `pcd` VALUES ('1035', '苍南县', 'd', '1026');
INSERT INTO `pcd` VALUES ('1036', '文成县', 'd', '1026');
INSERT INTO `pcd` VALUES ('1037', '泰顺县', 'd', '1026');
INSERT INTO `pcd` VALUES ('1038', '其他', 'd', '1026');
INSERT INTO `pcd` VALUES ('1039', '嘉兴', 'c', '997');
INSERT INTO `pcd` VALUES ('1040', '秀城区', 'd', '1039');
INSERT INTO `pcd` VALUES ('1041', '秀洲区', 'd', '1039');
INSERT INTO `pcd` VALUES ('1042', '海宁市', 'd', '1039');
INSERT INTO `pcd` VALUES ('1043', '平湖市', 'd', '1039');
INSERT INTO `pcd` VALUES ('1044', '桐乡市', 'd', '1039');
INSERT INTO `pcd` VALUES ('1045', '嘉善县', 'd', '1039');
INSERT INTO `pcd` VALUES ('1046', '海盐县', 'd', '1039');
INSERT INTO `pcd` VALUES ('1047', '其他', 'd', '1039');
INSERT INTO `pcd` VALUES ('1048', '湖州', 'c', '997');
INSERT INTO `pcd` VALUES ('1049', '吴兴区', 'd', '1048');
INSERT INTO `pcd` VALUES ('1050', '南浔区', 'd', '1048');
INSERT INTO `pcd` VALUES ('1051', '长兴县', 'd', '1048');
INSERT INTO `pcd` VALUES ('1052', '德清县', 'd', '1048');
INSERT INTO `pcd` VALUES ('1053', '安吉县', 'd', '1048');
INSERT INTO `pcd` VALUES ('1054', '其他', 'd', '1048');
INSERT INTO `pcd` VALUES ('1055', '绍兴', 'c', '997');
INSERT INTO `pcd` VALUES ('1056', '越城区', 'd', '1055');
INSERT INTO `pcd` VALUES ('1057', '诸暨市', 'd', '1055');
INSERT INTO `pcd` VALUES ('1058', '上虞市', 'd', '1055');
INSERT INTO `pcd` VALUES ('1059', '嵊州市', 'd', '1055');
INSERT INTO `pcd` VALUES ('1060', '绍兴县', 'd', '1055');
INSERT INTO `pcd` VALUES ('1061', '新昌县', 'd', '1055');
INSERT INTO `pcd` VALUES ('1062', '其他', 'd', '1055');
INSERT INTO `pcd` VALUES ('1063', '金华', 'c', '997');
INSERT INTO `pcd` VALUES ('1064', '婺城区', 'd', '1063');
INSERT INTO `pcd` VALUES ('1065', '金东区', 'd', '1063');
INSERT INTO `pcd` VALUES ('1066', '兰溪市', 'd', '1063');
INSERT INTO `pcd` VALUES ('1067', '义乌市', 'd', '1063');
INSERT INTO `pcd` VALUES ('1068', '东阳市', 'd', '1063');
INSERT INTO `pcd` VALUES ('1069', '永康市', 'd', '1063');
INSERT INTO `pcd` VALUES ('1070', '武义县', 'd', '1063');
INSERT INTO `pcd` VALUES ('1071', '浦江县', 'd', '1063');
INSERT INTO `pcd` VALUES ('1072', '磐安县', 'd', '1063');
INSERT INTO `pcd` VALUES ('1073', '其他', 'd', '1063');
INSERT INTO `pcd` VALUES ('1074', '衢州', 'c', '997');
INSERT INTO `pcd` VALUES ('1075', '柯城区', 'd', '1074');
INSERT INTO `pcd` VALUES ('1076', '衢江区', 'd', '1074');
INSERT INTO `pcd` VALUES ('1077', '江山市', 'd', '1074');
INSERT INTO `pcd` VALUES ('1078', '龙游县', 'd', '1074');
INSERT INTO `pcd` VALUES ('1079', '常山县', 'd', '1074');
INSERT INTO `pcd` VALUES ('1080', '开化县', 'd', '1074');
INSERT INTO `pcd` VALUES ('1081', '其他', 'd', '1074');
INSERT INTO `pcd` VALUES ('1082', '舟山', 'c', '997');
INSERT INTO `pcd` VALUES ('1083', '定海区', 'd', '1082');
INSERT INTO `pcd` VALUES ('1084', '普陀区', 'd', '1082');
INSERT INTO `pcd` VALUES ('1085', '岱山县', 'd', '1082');
INSERT INTO `pcd` VALUES ('1086', '嵊泗县', 'd', '1082');
INSERT INTO `pcd` VALUES ('1087', '其他', 'd', '1082');
INSERT INTO `pcd` VALUES ('1088', '台州', 'c', '997');
INSERT INTO `pcd` VALUES ('1089', '椒江区', 'd', '1088');
INSERT INTO `pcd` VALUES ('1090', '黄岩区', 'd', '1088');
INSERT INTO `pcd` VALUES ('1091', '路桥区', 'd', '1088');
INSERT INTO `pcd` VALUES ('1092', '临海市', 'd', '1088');
INSERT INTO `pcd` VALUES ('1093', '温岭市', 'd', '1088');
INSERT INTO `pcd` VALUES ('1094', '玉环县', 'd', '1088');
INSERT INTO `pcd` VALUES ('1095', '天台县', 'd', '1088');
INSERT INTO `pcd` VALUES ('1096', '仙居县', 'd', '1088');
INSERT INTO `pcd` VALUES ('1097', '三门县', 'd', '1088');
INSERT INTO `pcd` VALUES ('1098', '其他', 'd', '1088');
INSERT INTO `pcd` VALUES ('1099', '丽水', 'c', '997');
INSERT INTO `pcd` VALUES ('1100', '莲都区', 'd', '1099');
INSERT INTO `pcd` VALUES ('1101', '龙泉市', 'd', '1099');
INSERT INTO `pcd` VALUES ('1102', '缙云县', 'd', '1099');
INSERT INTO `pcd` VALUES ('1103', '青田县', 'd', '1099');
INSERT INTO `pcd` VALUES ('1104', '云和县', 'd', '1099');
INSERT INTO `pcd` VALUES ('1105', '遂昌县', 'd', '1099');
INSERT INTO `pcd` VALUES ('1106', '松阳县', 'd', '1099');
INSERT INTO `pcd` VALUES ('1107', '庆元县', 'd', '1099');
INSERT INTO `pcd` VALUES ('1108', '景宁畲族自治县', 'd', '1099');
INSERT INTO `pcd` VALUES ('1109', '其他', 'd', '1099');
INSERT INTO `pcd` VALUES ('1110', '其他', 'c', '997');
INSERT INTO `pcd` VALUES ('1111', '其他', 'd', '1110');
INSERT INTO `pcd` VALUES ('1112', '安徽', 'p', null);
INSERT INTO `pcd` VALUES ('1113', '合肥', 'c', '1112');
INSERT INTO `pcd` VALUES ('1114', '庐阳区', 'd', '1113');
INSERT INTO `pcd` VALUES ('1115', '瑶海区', 'd', '1113');
INSERT INTO `pcd` VALUES ('1116', '蜀山区', 'd', '1113');
INSERT INTO `pcd` VALUES ('1117', '包河区', 'd', '1113');
INSERT INTO `pcd` VALUES ('1118', '长丰县', 'd', '1113');
INSERT INTO `pcd` VALUES ('1119', '肥东县', 'd', '1113');
INSERT INTO `pcd` VALUES ('1120', '肥西县', 'd', '1113');
INSERT INTO `pcd` VALUES ('1121', '其他', 'd', '1113');
INSERT INTO `pcd` VALUES ('1122', '芜湖', 'c', '1112');
INSERT INTO `pcd` VALUES ('1123', '镜湖区', 'd', '1122');
INSERT INTO `pcd` VALUES ('1124', '弋江区', 'd', '1122');
INSERT INTO `pcd` VALUES ('1125', '鸠江区', 'd', '1122');
INSERT INTO `pcd` VALUES ('1126', '三山区', 'd', '1122');
INSERT INTO `pcd` VALUES ('1127', '芜湖县', 'd', '1122');
INSERT INTO `pcd` VALUES ('1128', '南陵县', 'd', '1122');
INSERT INTO `pcd` VALUES ('1129', '繁昌县', 'd', '1122');
INSERT INTO `pcd` VALUES ('1130', '其他', 'd', '1122');
INSERT INTO `pcd` VALUES ('1131', '蚌埠', 'c', '1112');
INSERT INTO `pcd` VALUES ('1132', '蚌山区', 'd', '1131');
INSERT INTO `pcd` VALUES ('1133', '龙子湖区', 'd', '1131');
INSERT INTO `pcd` VALUES ('1134', '禹会区', 'd', '1131');
INSERT INTO `pcd` VALUES ('1135', '淮上区', 'd', '1131');
INSERT INTO `pcd` VALUES ('1136', '怀远县', 'd', '1131');
INSERT INTO `pcd` VALUES ('1137', '固镇县', 'd', '1131');
INSERT INTO `pcd` VALUES ('1138', '五河县', 'd', '1131');
INSERT INTO `pcd` VALUES ('1139', '其他', 'd', '1131');
INSERT INTO `pcd` VALUES ('1140', '淮南', 'c', '1112');
INSERT INTO `pcd` VALUES ('1141', '田家庵区', 'd', '1140');
INSERT INTO `pcd` VALUES ('1142', '大通区', 'd', '1140');
INSERT INTO `pcd` VALUES ('1143', '谢家集区', 'd', '1140');
INSERT INTO `pcd` VALUES ('1144', '八公山区', 'd', '1140');
INSERT INTO `pcd` VALUES ('1145', '潘集区', 'd', '1140');
INSERT INTO `pcd` VALUES ('1146', '凤台县', 'd', '1140');
INSERT INTO `pcd` VALUES ('1147', '其他', 'd', '1140');
INSERT INTO `pcd` VALUES ('1148', '马鞍山', 'c', '1112');
INSERT INTO `pcd` VALUES ('1149', '雨山区', 'd', '1148');
INSERT INTO `pcd` VALUES ('1150', '花山区', 'd', '1148');
INSERT INTO `pcd` VALUES ('1151', '金家庄区', 'd', '1148');
INSERT INTO `pcd` VALUES ('1152', '当涂县', 'd', '1148');
INSERT INTO `pcd` VALUES ('1153', '其他', 'd', '1148');
INSERT INTO `pcd` VALUES ('1154', '淮北', 'c', '1112');
INSERT INTO `pcd` VALUES ('1155', '相山区', 'd', '1154');
INSERT INTO `pcd` VALUES ('1156', '杜集区', 'd', '1154');
INSERT INTO `pcd` VALUES ('1157', '烈山区', 'd', '1154');
INSERT INTO `pcd` VALUES ('1158', '濉溪县', 'd', '1154');
INSERT INTO `pcd` VALUES ('1159', '其他', 'd', '1154');
INSERT INTO `pcd` VALUES ('1160', '铜陵', 'c', '1112');
INSERT INTO `pcd` VALUES ('1161', '铜官山区', 'd', '1160');
INSERT INTO `pcd` VALUES ('1162', '狮子山区', 'd', '1160');
INSERT INTO `pcd` VALUES ('1163', '郊区', 'd', '1160');
INSERT INTO `pcd` VALUES ('1164', '铜陵县', 'd', '1160');
INSERT INTO `pcd` VALUES ('1165', '其他', 'd', '1160');
INSERT INTO `pcd` VALUES ('1166', '安庆', 'c', '1112');
INSERT INTO `pcd` VALUES ('1167', '迎江区', 'd', '1166');
INSERT INTO `pcd` VALUES ('1168', '大观区', 'd', '1166');
INSERT INTO `pcd` VALUES ('1169', '宜秀区', 'd', '1166');
INSERT INTO `pcd` VALUES ('1170', '桐城市', 'd', '1166');
INSERT INTO `pcd` VALUES ('1171', '宿松县', 'd', '1166');
INSERT INTO `pcd` VALUES ('1172', '枞阳县', 'd', '1166');
INSERT INTO `pcd` VALUES ('1173', '太湖县', 'd', '1166');
INSERT INTO `pcd` VALUES ('1174', '怀宁县', 'd', '1166');
INSERT INTO `pcd` VALUES ('1175', '岳西县', 'd', '1166');
INSERT INTO `pcd` VALUES ('1176', '望江县', 'd', '1166');
INSERT INTO `pcd` VALUES ('1177', '潜山县', 'd', '1166');
INSERT INTO `pcd` VALUES ('1178', '其他', 'd', '1166');
INSERT INTO `pcd` VALUES ('1179', '黄山', 'c', '1112');
INSERT INTO `pcd` VALUES ('1180', '屯溪区', 'd', '1179');
INSERT INTO `pcd` VALUES ('1181', '黄山区', 'd', '1179');
INSERT INTO `pcd` VALUES ('1182', '徽州区', 'd', '1179');
INSERT INTO `pcd` VALUES ('1183', '休宁县', 'd', '1179');
INSERT INTO `pcd` VALUES ('1184', '歙县', 'd', '1179');
INSERT INTO `pcd` VALUES ('1185', '祁门县', 'd', '1179');
INSERT INTO `pcd` VALUES ('1186', '黟县', 'd', '1179');
INSERT INTO `pcd` VALUES ('1187', '其他', 'd', '1179');
INSERT INTO `pcd` VALUES ('1188', '滁州', 'c', '1112');
INSERT INTO `pcd` VALUES ('1189', '琅琊区', 'd', '1188');
INSERT INTO `pcd` VALUES ('1190', '南谯区', 'd', '1188');
INSERT INTO `pcd` VALUES ('1191', '天长市', 'd', '1188');
INSERT INTO `pcd` VALUES ('1192', '明光市', 'd', '1188');
INSERT INTO `pcd` VALUES ('1193', '全椒县', 'd', '1188');
INSERT INTO `pcd` VALUES ('1194', '来安县', 'd', '1188');
INSERT INTO `pcd` VALUES ('1195', '定远县', 'd', '1188');
INSERT INTO `pcd` VALUES ('1196', '凤阳县', 'd', '1188');
INSERT INTO `pcd` VALUES ('1197', '其他', 'd', '1188');
INSERT INTO `pcd` VALUES ('1198', '阜阳', 'c', '1112');
INSERT INTO `pcd` VALUES ('1199', '颍州区', 'd', '1198');
INSERT INTO `pcd` VALUES ('1200', '颍东区', 'd', '1198');
INSERT INTO `pcd` VALUES ('1201', '颍泉区', 'd', '1198');
INSERT INTO `pcd` VALUES ('1202', '界首市', 'd', '1198');
INSERT INTO `pcd` VALUES ('1203', '临泉县', 'd', '1198');
INSERT INTO `pcd` VALUES ('1204', '颍上县', 'd', '1198');
INSERT INTO `pcd` VALUES ('1205', '阜南县', 'd', '1198');
INSERT INTO `pcd` VALUES ('1206', '太和县', 'd', '1198');
INSERT INTO `pcd` VALUES ('1207', '其他', 'd', '1198');
INSERT INTO `pcd` VALUES ('1208', '宿州', 'c', '1112');
INSERT INTO `pcd` VALUES ('1209', '埇桥区', 'd', '1208');
INSERT INTO `pcd` VALUES ('1210', '萧县', 'd', '1208');
INSERT INTO `pcd` VALUES ('1211', '泗县', 'd', '1208');
INSERT INTO `pcd` VALUES ('1212', '砀山县', 'd', '1208');
INSERT INTO `pcd` VALUES ('1213', '灵璧县', 'd', '1208');
INSERT INTO `pcd` VALUES ('1214', '其他', 'd', '1208');
INSERT INTO `pcd` VALUES ('1215', '巢湖', 'c', '1112');
INSERT INTO `pcd` VALUES ('1216', '居巢区', 'd', '1215');
INSERT INTO `pcd` VALUES ('1217', '含山县', 'd', '1215');
INSERT INTO `pcd` VALUES ('1218', '无为县', 'd', '1215');
INSERT INTO `pcd` VALUES ('1219', '庐江县', 'd', '1215');
INSERT INTO `pcd` VALUES ('1220', '和县', 'd', '1215');
INSERT INTO `pcd` VALUES ('1221', '其他', 'd', '1215');
INSERT INTO `pcd` VALUES ('1222', '六安', 'c', '1112');
INSERT INTO `pcd` VALUES ('1223', '金安区', 'd', '1222');
INSERT INTO `pcd` VALUES ('1224', '裕安区', 'd', '1222');
INSERT INTO `pcd` VALUES ('1225', '寿县', 'd', '1222');
INSERT INTO `pcd` VALUES ('1226', '霍山县', 'd', '1222');
INSERT INTO `pcd` VALUES ('1227', '霍邱县', 'd', '1222');
INSERT INTO `pcd` VALUES ('1228', '舒城县', 'd', '1222');
INSERT INTO `pcd` VALUES ('1229', '金寨县', 'd', '1222');
INSERT INTO `pcd` VALUES ('1230', '其他', 'd', '1222');
INSERT INTO `pcd` VALUES ('1231', '亳州', 'c', '1112');
INSERT INTO `pcd` VALUES ('1232', '谯城区', 'd', '1231');
INSERT INTO `pcd` VALUES ('1233', '利辛县', 'd', '1231');
INSERT INTO `pcd` VALUES ('1234', '涡阳县', 'd', '1231');
INSERT INTO `pcd` VALUES ('1235', '蒙城县', 'd', '1231');
INSERT INTO `pcd` VALUES ('1236', '其他', 'd', '1231');
INSERT INTO `pcd` VALUES ('1237', '池州', 'c', '1112');
INSERT INTO `pcd` VALUES ('1238', '贵池区', 'd', '1237');
INSERT INTO `pcd` VALUES ('1239', '东至县', 'd', '1237');
INSERT INTO `pcd` VALUES ('1240', '石台县', 'd', '1237');
INSERT INTO `pcd` VALUES ('1241', '青阳县', 'd', '1237');
INSERT INTO `pcd` VALUES ('1242', '其他', 'd', '1237');
INSERT INTO `pcd` VALUES ('1243', '宣城', 'c', '1112');
INSERT INTO `pcd` VALUES ('1244', '宣州区', 'd', '1243');
INSERT INTO `pcd` VALUES ('1245', '宁国市', 'd', '1243');
INSERT INTO `pcd` VALUES ('1246', '广德县', 'd', '1243');
INSERT INTO `pcd` VALUES ('1247', '郎溪县', 'd', '1243');
INSERT INTO `pcd` VALUES ('1248', '泾县', 'd', '1243');
INSERT INTO `pcd` VALUES ('1249', '旌德县', 'd', '1243');
INSERT INTO `pcd` VALUES ('1250', '绩溪县', 'd', '1243');
INSERT INTO `pcd` VALUES ('1251', '其他', 'd', '1243');
INSERT INTO `pcd` VALUES ('1252', '其他', 'c', '1112');
INSERT INTO `pcd` VALUES ('1253', '其他', 'd', '1252');
INSERT INTO `pcd` VALUES ('1254', '福建', 'p', null);
INSERT INTO `pcd` VALUES ('1255', '福州', 'c', '1254');
INSERT INTO `pcd` VALUES ('1256', '鼓楼区', 'd', '1255');
INSERT INTO `pcd` VALUES ('1257', '台江区', 'd', '1255');
INSERT INTO `pcd` VALUES ('1258', '仓山区', 'd', '1255');
INSERT INTO `pcd` VALUES ('1259', '马尾区', 'd', '1255');
INSERT INTO `pcd` VALUES ('1260', '晋安区', 'd', '1255');
INSERT INTO `pcd` VALUES ('1261', '福清市', 'd', '1255');
INSERT INTO `pcd` VALUES ('1262', '长乐市', 'd', '1255');
INSERT INTO `pcd` VALUES ('1263', '闽侯县', 'd', '1255');
INSERT INTO `pcd` VALUES ('1264', '闽清县', 'd', '1255');
INSERT INTO `pcd` VALUES ('1265', '永泰县', 'd', '1255');
INSERT INTO `pcd` VALUES ('1266', '连江县', 'd', '1255');
INSERT INTO `pcd` VALUES ('1267', '罗源县', 'd', '1255');
INSERT INTO `pcd` VALUES ('1268', '平潭县', 'd', '1255');
INSERT INTO `pcd` VALUES ('1269', '其他', 'd', '1255');
INSERT INTO `pcd` VALUES ('1270', '厦门', 'c', '1254');
INSERT INTO `pcd` VALUES ('1271', '思明区', 'd', '1270');
INSERT INTO `pcd` VALUES ('1272', '海沧区', 'd', '1270');
INSERT INTO `pcd` VALUES ('1273', '湖里区', 'd', '1270');
INSERT INTO `pcd` VALUES ('1274', '集美区', 'd', '1270');
INSERT INTO `pcd` VALUES ('1275', '同安区', 'd', '1270');
INSERT INTO `pcd` VALUES ('1276', '翔安区', 'd', '1270');
INSERT INTO `pcd` VALUES ('1277', '其他', 'd', '1270');
INSERT INTO `pcd` VALUES ('1278', '莆田', 'c', '1254');
INSERT INTO `pcd` VALUES ('1279', '城厢区', 'd', '1278');
INSERT INTO `pcd` VALUES ('1280', '涵江区', 'd', '1278');
INSERT INTO `pcd` VALUES ('1281', '荔城区', 'd', '1278');
INSERT INTO `pcd` VALUES ('1282', '秀屿区', 'd', '1278');
INSERT INTO `pcd` VALUES ('1283', '仙游县', 'd', '1278');
INSERT INTO `pcd` VALUES ('1284', '其他', 'd', '1278');
INSERT INTO `pcd` VALUES ('1285', '三明', 'c', '1254');
INSERT INTO `pcd` VALUES ('1286', '梅列区', 'd', '1285');
INSERT INTO `pcd` VALUES ('1287', '三元区', 'd', '1285');
INSERT INTO `pcd` VALUES ('1288', '永安市', 'd', '1285');
INSERT INTO `pcd` VALUES ('1289', '明溪县', 'd', '1285');
INSERT INTO `pcd` VALUES ('1290', '将乐县', 'd', '1285');
INSERT INTO `pcd` VALUES ('1291', '大田县', 'd', '1285');
INSERT INTO `pcd` VALUES ('1292', '宁化县', 'd', '1285');
INSERT INTO `pcd` VALUES ('1293', '建宁县', 'd', '1285');
INSERT INTO `pcd` VALUES ('1294', '沙县', 'd', '1285');
INSERT INTO `pcd` VALUES ('1295', '尤溪县', 'd', '1285');
INSERT INTO `pcd` VALUES ('1296', '清流县', 'd', '1285');
INSERT INTO `pcd` VALUES ('1297', '泰宁县', 'd', '1285');
INSERT INTO `pcd` VALUES ('1298', '其他', 'd', '1285');
INSERT INTO `pcd` VALUES ('1299', '泉州', 'c', '1254');
INSERT INTO `pcd` VALUES ('1300', '鲤城区', 'd', '1299');
INSERT INTO `pcd` VALUES ('1301', '丰泽区', 'd', '1299');
INSERT INTO `pcd` VALUES ('1302', '洛江区', 'd', '1299');
INSERT INTO `pcd` VALUES ('1303', '泉港区', 'd', '1299');
INSERT INTO `pcd` VALUES ('1304', '石狮市', 'd', '1299');
INSERT INTO `pcd` VALUES ('1305', '晋江市', 'd', '1299');
INSERT INTO `pcd` VALUES ('1306', '南安市', 'd', '1299');
INSERT INTO `pcd` VALUES ('1307', '惠安县', 'd', '1299');
INSERT INTO `pcd` VALUES ('1308', '永春县', 'd', '1299');
INSERT INTO `pcd` VALUES ('1309', '安溪县', 'd', '1299');
INSERT INTO `pcd` VALUES ('1310', '德化县', 'd', '1299');
INSERT INTO `pcd` VALUES ('1311', '金门县', 'd', '1299');
INSERT INTO `pcd` VALUES ('1312', '其他', 'd', '1299');
INSERT INTO `pcd` VALUES ('1313', '漳州', 'c', '1254');
INSERT INTO `pcd` VALUES ('1314', '芗城区', 'd', '1313');
INSERT INTO `pcd` VALUES ('1315', '龙文区', 'd', '1313');
INSERT INTO `pcd` VALUES ('1316', '龙海市', 'd', '1313');
INSERT INTO `pcd` VALUES ('1317', '平和县', 'd', '1313');
INSERT INTO `pcd` VALUES ('1318', '南靖县', 'd', '1313');
INSERT INTO `pcd` VALUES ('1319', '诏安县', 'd', '1313');
INSERT INTO `pcd` VALUES ('1320', '漳浦县', 'd', '1313');
INSERT INTO `pcd` VALUES ('1321', '华安县', 'd', '1313');
INSERT INTO `pcd` VALUES ('1322', '东山县', 'd', '1313');
INSERT INTO `pcd` VALUES ('1323', '长泰县', 'd', '1313');
INSERT INTO `pcd` VALUES ('1324', '云霄县', 'd', '1313');
INSERT INTO `pcd` VALUES ('1325', '其他', 'd', '1313');
INSERT INTO `pcd` VALUES ('1326', '南平', 'c', '1254');
INSERT INTO `pcd` VALUES ('1327', '延平区', 'd', '1326');
INSERT INTO `pcd` VALUES ('1328', '建瓯市', 'd', '1326');
INSERT INTO `pcd` VALUES ('1329', '邵武市', 'd', '1326');
INSERT INTO `pcd` VALUES ('1330', '武夷山市', 'd', '1326');
INSERT INTO `pcd` VALUES ('1331', '建阳市', 'd', '1326');
INSERT INTO `pcd` VALUES ('1332', '松溪县', 'd', '1326');
INSERT INTO `pcd` VALUES ('1333', '光泽县', 'd', '1326');
INSERT INTO `pcd` VALUES ('1334', '顺昌县', 'd', '1326');
INSERT INTO `pcd` VALUES ('1335', '浦城县', 'd', '1326');
INSERT INTO `pcd` VALUES ('1336', '政和县', 'd', '1326');
INSERT INTO `pcd` VALUES ('1337', '其他', 'd', '1326');
INSERT INTO `pcd` VALUES ('1338', '龙岩', 'c', '1254');
INSERT INTO `pcd` VALUES ('1339', '新罗区', 'd', '1338');
INSERT INTO `pcd` VALUES ('1340', '漳平市', 'd', '1338');
INSERT INTO `pcd` VALUES ('1341', '长汀县', 'd', '1338');
INSERT INTO `pcd` VALUES ('1342', '武平县', 'd', '1338');
INSERT INTO `pcd` VALUES ('1343', '上杭县', 'd', '1338');
INSERT INTO `pcd` VALUES ('1344', '永定县', 'd', '1338');
INSERT INTO `pcd` VALUES ('1345', '连城县', 'd', '1338');
INSERT INTO `pcd` VALUES ('1346', '其他', 'd', '1338');
INSERT INTO `pcd` VALUES ('1347', '宁德', 'c', '1254');
INSERT INTO `pcd` VALUES ('1348', '蕉城区', 'd', '1347');
INSERT INTO `pcd` VALUES ('1349', '福安市', 'd', '1347');
INSERT INTO `pcd` VALUES ('1350', '福鼎市', 'd', '1347');
INSERT INTO `pcd` VALUES ('1351', '寿宁县', 'd', '1347');
INSERT INTO `pcd` VALUES ('1352', '霞浦县', 'd', '1347');
INSERT INTO `pcd` VALUES ('1353', '柘荣县', 'd', '1347');
INSERT INTO `pcd` VALUES ('1354', '屏南县', 'd', '1347');
INSERT INTO `pcd` VALUES ('1355', '古田县', 'd', '1347');
INSERT INTO `pcd` VALUES ('1356', '周宁县', 'd', '1347');
INSERT INTO `pcd` VALUES ('1357', '其他', 'd', '1347');
INSERT INTO `pcd` VALUES ('1358', '其他', 'c', '1254');
INSERT INTO `pcd` VALUES ('1359', '其他', 'd', '1358');
INSERT INTO `pcd` VALUES ('1360', '江西', 'p', null);
INSERT INTO `pcd` VALUES ('1361', '南昌', 'c', '1360');
INSERT INTO `pcd` VALUES ('1362', '东湖区', 'd', '1361');
INSERT INTO `pcd` VALUES ('1363', '西湖区', 'd', '1361');
INSERT INTO `pcd` VALUES ('1364', '青云谱区', 'd', '1361');
INSERT INTO `pcd` VALUES ('1365', '湾里区', 'd', '1361');
INSERT INTO `pcd` VALUES ('1366', '青山湖区', 'd', '1361');
INSERT INTO `pcd` VALUES ('1367', '新建县', 'd', '1361');
INSERT INTO `pcd` VALUES ('1368', '南昌县', 'd', '1361');
INSERT INTO `pcd` VALUES ('1369', '进贤县', 'd', '1361');
INSERT INTO `pcd` VALUES ('1370', '安义县', 'd', '1361');
INSERT INTO `pcd` VALUES ('1371', '其他', 'd', '1361');
INSERT INTO `pcd` VALUES ('1372', '景德镇', 'c', '1360');
INSERT INTO `pcd` VALUES ('1373', '珠山区', 'd', '1372');
INSERT INTO `pcd` VALUES ('1374', '昌江区', 'd', '1372');
INSERT INTO `pcd` VALUES ('1375', '乐平市', 'd', '1372');
INSERT INTO `pcd` VALUES ('1376', '浮梁县', 'd', '1372');
INSERT INTO `pcd` VALUES ('1377', '其他', 'd', '1372');
INSERT INTO `pcd` VALUES ('1378', '萍乡', 'c', '1360');
INSERT INTO `pcd` VALUES ('1379', '安源区', 'd', '1378');
INSERT INTO `pcd` VALUES ('1380', '湘东区', 'd', '1378');
INSERT INTO `pcd` VALUES ('1381', '莲花县', 'd', '1378');
INSERT INTO `pcd` VALUES ('1382', '上栗县', 'd', '1378');
INSERT INTO `pcd` VALUES ('1383', '芦溪县', 'd', '1378');
INSERT INTO `pcd` VALUES ('1384', '其他', 'd', '1378');
INSERT INTO `pcd` VALUES ('1385', '九江', 'c', '1360');
INSERT INTO `pcd` VALUES ('1386', '浔阳区', 'd', '1385');
INSERT INTO `pcd` VALUES ('1387', '庐山区', 'd', '1385');
INSERT INTO `pcd` VALUES ('1388', '瑞昌市', 'd', '1385');
INSERT INTO `pcd` VALUES ('1389', '九江县', 'd', '1385');
INSERT INTO `pcd` VALUES ('1390', '星子县', 'd', '1385');
INSERT INTO `pcd` VALUES ('1391', '武宁县', 'd', '1385');
INSERT INTO `pcd` VALUES ('1392', '彭泽县', 'd', '1385');
INSERT INTO `pcd` VALUES ('1393', '永修县', 'd', '1385');
INSERT INTO `pcd` VALUES ('1394', '修水县', 'd', '1385');
INSERT INTO `pcd` VALUES ('1395', '湖口县', 'd', '1385');
INSERT INTO `pcd` VALUES ('1396', '德安县', 'd', '1385');
INSERT INTO `pcd` VALUES ('1397', '都昌县', 'd', '1385');
INSERT INTO `pcd` VALUES ('1398', '其他', 'd', '1385');
INSERT INTO `pcd` VALUES ('1399', '新余', 'c', '1360');
INSERT INTO `pcd` VALUES ('1400', '渝水区', 'd', '1399');
INSERT INTO `pcd` VALUES ('1401', '分宜县', 'd', '1399');
INSERT INTO `pcd` VALUES ('1402', '其他', 'd', '1399');
INSERT INTO `pcd` VALUES ('1403', '鹰潭', 'c', '1360');
INSERT INTO `pcd` VALUES ('1404', '月湖区', 'd', '1403');
INSERT INTO `pcd` VALUES ('1405', '贵溪市', 'd', '1403');
INSERT INTO `pcd` VALUES ('1406', '余江县', 'd', '1403');
INSERT INTO `pcd` VALUES ('1407', '其他', 'd', '1403');
INSERT INTO `pcd` VALUES ('1408', '赣州', 'c', '1360');
INSERT INTO `pcd` VALUES ('1409', '章贡区', 'd', '1408');
INSERT INTO `pcd` VALUES ('1410', '瑞金市', 'd', '1408');
INSERT INTO `pcd` VALUES ('1411', '南康市', 'd', '1408');
INSERT INTO `pcd` VALUES ('1412', '石城县', 'd', '1408');
INSERT INTO `pcd` VALUES ('1413', '安远县', 'd', '1408');
INSERT INTO `pcd` VALUES ('1414', '赣县', 'd', '1408');
INSERT INTO `pcd` VALUES ('1415', '宁都县', 'd', '1408');
INSERT INTO `pcd` VALUES ('1416', '寻乌县', 'd', '1408');
INSERT INTO `pcd` VALUES ('1417', '兴国县', 'd', '1408');
INSERT INTO `pcd` VALUES ('1418', '定南县', 'd', '1408');
INSERT INTO `pcd` VALUES ('1419', '上犹县', 'd', '1408');
INSERT INTO `pcd` VALUES ('1420', '于都县', 'd', '1408');
INSERT INTO `pcd` VALUES ('1421', '龙南县', 'd', '1408');
INSERT INTO `pcd` VALUES ('1422', '崇义县', 'd', '1408');
INSERT INTO `pcd` VALUES ('1423', '信丰县', 'd', '1408');
INSERT INTO `pcd` VALUES ('1424', '全南县', 'd', '1408');
INSERT INTO `pcd` VALUES ('1425', '大余县', 'd', '1408');
INSERT INTO `pcd` VALUES ('1426', '会昌县', 'd', '1408');
INSERT INTO `pcd` VALUES ('1427', '其他', 'd', '1408');
INSERT INTO `pcd` VALUES ('1428', '吉安', 'c', '1360');
INSERT INTO `pcd` VALUES ('1429', '吉州区', 'd', '1428');
INSERT INTO `pcd` VALUES ('1430', '青原区', 'd', '1428');
INSERT INTO `pcd` VALUES ('1431', '井冈山市', 'd', '1428');
INSERT INTO `pcd` VALUES ('1432', '吉安县', 'd', '1428');
INSERT INTO `pcd` VALUES ('1433', '永丰县', 'd', '1428');
INSERT INTO `pcd` VALUES ('1434', '永新县', 'd', '1428');
INSERT INTO `pcd` VALUES ('1435', '新干县', 'd', '1428');
INSERT INTO `pcd` VALUES ('1436', '泰和县', 'd', '1428');
INSERT INTO `pcd` VALUES ('1437', '峡江县', 'd', '1428');
INSERT INTO `pcd` VALUES ('1438', '遂川县', 'd', '1428');
INSERT INTO `pcd` VALUES ('1439', '安福县', 'd', '1428');
INSERT INTO `pcd` VALUES ('1440', '吉水县', 'd', '1428');
INSERT INTO `pcd` VALUES ('1441', '万安县', 'd', '1428');
INSERT INTO `pcd` VALUES ('1442', '其他', 'd', '1428');
INSERT INTO `pcd` VALUES ('1443', '宜春', 'c', '1360');
INSERT INTO `pcd` VALUES ('1444', '袁州区', 'd', '1443');
INSERT INTO `pcd` VALUES ('1445', '丰城市', 'd', '1443');
INSERT INTO `pcd` VALUES ('1446', '樟树市', 'd', '1443');
INSERT INTO `pcd` VALUES ('1447', '高安市', 'd', '1443');
INSERT INTO `pcd` VALUES ('1448', '铜鼓县', 'd', '1443');
INSERT INTO `pcd` VALUES ('1449', '靖安县', 'd', '1443');
INSERT INTO `pcd` VALUES ('1450', '宜丰县', 'd', '1443');
INSERT INTO `pcd` VALUES ('1451', '奉新县', 'd', '1443');
INSERT INTO `pcd` VALUES ('1452', '万载县', 'd', '1443');
INSERT INTO `pcd` VALUES ('1453', '上高县', 'd', '1443');
INSERT INTO `pcd` VALUES ('1454', '其他', 'd', '1443');
INSERT INTO `pcd` VALUES ('1455', '抚州', 'c', '1360');
INSERT INTO `pcd` VALUES ('1456', '临川区', 'd', '1455');
INSERT INTO `pcd` VALUES ('1457', '南丰县', 'd', '1455');
INSERT INTO `pcd` VALUES ('1458', '乐安县', 'd', '1455');
INSERT INTO `pcd` VALUES ('1459', '金溪县', 'd', '1455');
INSERT INTO `pcd` VALUES ('1460', '南城县', 'd', '1455');
INSERT INTO `pcd` VALUES ('1461', '东乡县', 'd', '1455');
INSERT INTO `pcd` VALUES ('1462', '资溪县', 'd', '1455');
INSERT INTO `pcd` VALUES ('1463', '宜黄县', 'd', '1455');
INSERT INTO `pcd` VALUES ('1464', '广昌县', 'd', '1455');
INSERT INTO `pcd` VALUES ('1465', '黎川县', 'd', '1455');
INSERT INTO `pcd` VALUES ('1466', '崇仁县', 'd', '1455');
INSERT INTO `pcd` VALUES ('1467', '其他', 'd', '1455');
INSERT INTO `pcd` VALUES ('1468', '上饶', 'c', '1360');
INSERT INTO `pcd` VALUES ('1469', '信州区', 'd', '1468');
INSERT INTO `pcd` VALUES ('1470', '德兴市', 'd', '1468');
INSERT INTO `pcd` VALUES ('1471', '上饶县', 'd', '1468');
INSERT INTO `pcd` VALUES ('1472', '广丰县', 'd', '1468');
INSERT INTO `pcd` VALUES ('1473', '鄱阳县', 'd', '1468');
INSERT INTO `pcd` VALUES ('1474', '婺源县', 'd', '1468');
INSERT INTO `pcd` VALUES ('1475', '铅山县', 'd', '1468');
INSERT INTO `pcd` VALUES ('1476', '余干县', 'd', '1468');
INSERT INTO `pcd` VALUES ('1477', '横峰县', 'd', '1468');
INSERT INTO `pcd` VALUES ('1478', '弋阳县', 'd', '1468');
INSERT INTO `pcd` VALUES ('1479', '玉山县', 'd', '1468');
INSERT INTO `pcd` VALUES ('1480', '万年县', 'd', '1468');
INSERT INTO `pcd` VALUES ('1481', '其他', 'd', '1468');
INSERT INTO `pcd` VALUES ('1482', '其他', 'c', '1360');
INSERT INTO `pcd` VALUES ('1483', '其他', 'd', '1482');
INSERT INTO `pcd` VALUES ('1484', '山东', 'p', null);
INSERT INTO `pcd` VALUES ('1485', '济南', 'c', '1484');
INSERT INTO `pcd` VALUES ('1486', '市中区', 'd', '1485');
INSERT INTO `pcd` VALUES ('1487', '历下区', 'd', '1485');
INSERT INTO `pcd` VALUES ('1488', '天桥区', 'd', '1485');
INSERT INTO `pcd` VALUES ('1489', '槐荫区', 'd', '1485');
INSERT INTO `pcd` VALUES ('1490', '历城区', 'd', '1485');
INSERT INTO `pcd` VALUES ('1491', '长清区', 'd', '1485');
INSERT INTO `pcd` VALUES ('1492', '章丘市', 'd', '1485');
INSERT INTO `pcd` VALUES ('1493', '平阴县', 'd', '1485');
INSERT INTO `pcd` VALUES ('1494', '济阳县', 'd', '1485');
INSERT INTO `pcd` VALUES ('1495', '商河县', 'd', '1485');
INSERT INTO `pcd` VALUES ('1496', '其他', 'd', '1485');
INSERT INTO `pcd` VALUES ('1497', '青岛', 'c', '1484');
INSERT INTO `pcd` VALUES ('1498', '市南区', 'd', '1497');
INSERT INTO `pcd` VALUES ('1499', '市北区', 'd', '1497');
INSERT INTO `pcd` VALUES ('1500', '城阳区', 'd', '1497');
INSERT INTO `pcd` VALUES ('1501', '四方区', 'd', '1497');
INSERT INTO `pcd` VALUES ('1502', '李沧区', 'd', '1497');
INSERT INTO `pcd` VALUES ('1503', '黄岛区', 'd', '1497');
INSERT INTO `pcd` VALUES ('1504', '崂山区', 'd', '1497');
INSERT INTO `pcd` VALUES ('1505', '胶南市', 'd', '1497');
INSERT INTO `pcd` VALUES ('1506', '胶州市', 'd', '1497');
INSERT INTO `pcd` VALUES ('1507', '平度市', 'd', '1497');
INSERT INTO `pcd` VALUES ('1508', '莱西市', 'd', '1497');
INSERT INTO `pcd` VALUES ('1509', '即墨市', 'd', '1497');
INSERT INTO `pcd` VALUES ('1510', '其他', 'd', '1497');
INSERT INTO `pcd` VALUES ('1511', '淄博', 'c', '1484');
INSERT INTO `pcd` VALUES ('1512', '张店区', 'd', '1511');
INSERT INTO `pcd` VALUES ('1513', '临淄区', 'd', '1511');
INSERT INTO `pcd` VALUES ('1514', '淄川区', 'd', '1511');
INSERT INTO `pcd` VALUES ('1515', '博山区', 'd', '1511');
INSERT INTO `pcd` VALUES ('1516', '周村区', 'd', '1511');
INSERT INTO `pcd` VALUES ('1517', '桓台县', 'd', '1511');
INSERT INTO `pcd` VALUES ('1518', '高青县', 'd', '1511');
INSERT INTO `pcd` VALUES ('1519', '沂源县', 'd', '1511');
INSERT INTO `pcd` VALUES ('1520', '其他', 'd', '1511');
INSERT INTO `pcd` VALUES ('1521', '枣庄', 'c', '1484');
INSERT INTO `pcd` VALUES ('1522', '市中区', 'd', '1521');
INSERT INTO `pcd` VALUES ('1523', '山亭区', 'd', '1521');
INSERT INTO `pcd` VALUES ('1524', '峄城区', 'd', '1521');
INSERT INTO `pcd` VALUES ('1525', '台儿庄区', 'd', '1521');
INSERT INTO `pcd` VALUES ('1526', '薛城区', 'd', '1521');
INSERT INTO `pcd` VALUES ('1527', '滕州市', 'd', '1521');
INSERT INTO `pcd` VALUES ('1528', '其他', 'd', '1521');
INSERT INTO `pcd` VALUES ('1529', '东营', 'c', '1484');
INSERT INTO `pcd` VALUES ('1530', '东营区', 'd', '1529');
INSERT INTO `pcd` VALUES ('1531', '河口区', 'd', '1529');
INSERT INTO `pcd` VALUES ('1532', '垦利县', 'd', '1529');
INSERT INTO `pcd` VALUES ('1533', '广饶县', 'd', '1529');
INSERT INTO `pcd` VALUES ('1534', '利津县', 'd', '1529');
INSERT INTO `pcd` VALUES ('1535', '其他', 'd', '1529');
INSERT INTO `pcd` VALUES ('1536', '烟台', 'c', '1484');
INSERT INTO `pcd` VALUES ('1537', '芝罘区', 'd', '1536');
INSERT INTO `pcd` VALUES ('1538', '福山区', 'd', '1536');
INSERT INTO `pcd` VALUES ('1539', '牟平区', 'd', '1536');
INSERT INTO `pcd` VALUES ('1540', '莱山区', 'd', '1536');
INSERT INTO `pcd` VALUES ('1541', '龙口市', 'd', '1536');
INSERT INTO `pcd` VALUES ('1542', '莱阳市', 'd', '1536');
INSERT INTO `pcd` VALUES ('1543', '莱州市', 'd', '1536');
INSERT INTO `pcd` VALUES ('1544', '招远市', 'd', '1536');
INSERT INTO `pcd` VALUES ('1545', '蓬莱市', 'd', '1536');
INSERT INTO `pcd` VALUES ('1546', '栖霞市', 'd', '1536');
INSERT INTO `pcd` VALUES ('1547', '海阳市', 'd', '1536');
INSERT INTO `pcd` VALUES ('1548', '长岛县', 'd', '1536');
INSERT INTO `pcd` VALUES ('1549', '其他', 'd', '1536');
INSERT INTO `pcd` VALUES ('1550', '潍坊', 'c', '1484');
INSERT INTO `pcd` VALUES ('1551', '潍城区', 'd', '1550');
INSERT INTO `pcd` VALUES ('1552', '寒亭区', 'd', '1550');
INSERT INTO `pcd` VALUES ('1553', '坊子区', 'd', '1550');
INSERT INTO `pcd` VALUES ('1554', '奎文区', 'd', '1550');
INSERT INTO `pcd` VALUES ('1555', '青州市', 'd', '1550');
INSERT INTO `pcd` VALUES ('1556', '诸城市', 'd', '1550');
INSERT INTO `pcd` VALUES ('1557', '寿光市', 'd', '1550');
INSERT INTO `pcd` VALUES ('1558', '安丘市', 'd', '1550');
INSERT INTO `pcd` VALUES ('1559', '高密市', 'd', '1550');
INSERT INTO `pcd` VALUES ('1560', '昌邑市', 'd', '1550');
INSERT INTO `pcd` VALUES ('1561', '昌乐县', 'd', '1550');
INSERT INTO `pcd` VALUES ('1562', '临朐县', 'd', '1550');
INSERT INTO `pcd` VALUES ('1563', '其他', 'd', '1550');
INSERT INTO `pcd` VALUES ('1564', '济宁', 'c', '1484');
INSERT INTO `pcd` VALUES ('1565', '市中区', 'd', '1564');
INSERT INTO `pcd` VALUES ('1566', '任城区', 'd', '1564');
INSERT INTO `pcd` VALUES ('1567', '曲阜市', 'd', '1564');
INSERT INTO `pcd` VALUES ('1568', '兖州市', 'd', '1564');
INSERT INTO `pcd` VALUES ('1569', '邹城市', 'd', '1564');
INSERT INTO `pcd` VALUES ('1570', '鱼台县', 'd', '1564');
INSERT INTO `pcd` VALUES ('1571', '金乡县', 'd', '1564');
INSERT INTO `pcd` VALUES ('1572', '嘉祥县', 'd', '1564');
INSERT INTO `pcd` VALUES ('1573', '微山县', 'd', '1564');
INSERT INTO `pcd` VALUES ('1574', '汶上县', 'd', '1564');
INSERT INTO `pcd` VALUES ('1575', '泗水县', 'd', '1564');
INSERT INTO `pcd` VALUES ('1576', '梁山县', 'd', '1564');
INSERT INTO `pcd` VALUES ('1577', '其他', 'd', '1564');
INSERT INTO `pcd` VALUES ('1578', '泰安', 'c', '1484');
INSERT INTO `pcd` VALUES ('1579', '泰山区', 'd', '1578');
INSERT INTO `pcd` VALUES ('1580', '岱岳区', 'd', '1578');
INSERT INTO `pcd` VALUES ('1581', '新泰市', 'd', '1578');
INSERT INTO `pcd` VALUES ('1582', '肥城市', 'd', '1578');
INSERT INTO `pcd` VALUES ('1583', '宁阳县', 'd', '1578');
INSERT INTO `pcd` VALUES ('1584', '东平县', 'd', '1578');
INSERT INTO `pcd` VALUES ('1585', '其他', 'd', '1578');
INSERT INTO `pcd` VALUES ('1586', '威海', 'c', '1484');
INSERT INTO `pcd` VALUES ('1587', '环翠区', 'd', '1586');
INSERT INTO `pcd` VALUES ('1588', '乳山市', 'd', '1586');
INSERT INTO `pcd` VALUES ('1589', '文登市', 'd', '1586');
INSERT INTO `pcd` VALUES ('1590', '荣成市', 'd', '1586');
INSERT INTO `pcd` VALUES ('1591', '其他', 'd', '1586');
INSERT INTO `pcd` VALUES ('1592', '日照', 'c', '1484');
INSERT INTO `pcd` VALUES ('1593', '东港区', 'd', '1592');
INSERT INTO `pcd` VALUES ('1594', '岚山区', 'd', '1592');
INSERT INTO `pcd` VALUES ('1595', '五莲县', 'd', '1592');
INSERT INTO `pcd` VALUES ('1596', '莒县', 'd', '1592');
INSERT INTO `pcd` VALUES ('1597', '其他', 'd', '1592');
INSERT INTO `pcd` VALUES ('1598', '莱芜', 'c', '1484');
INSERT INTO `pcd` VALUES ('1599', '莱城区', 'd', '1598');
INSERT INTO `pcd` VALUES ('1600', '钢城区', 'd', '1598');
INSERT INTO `pcd` VALUES ('1601', '其他', 'd', '1598');
INSERT INTO `pcd` VALUES ('1602', '临沂', 'c', '1484');
INSERT INTO `pcd` VALUES ('1603', '兰山区', 'd', '1602');
INSERT INTO `pcd` VALUES ('1604', '罗庄区', 'd', '1602');
INSERT INTO `pcd` VALUES ('1605', '河东区', 'd', '1602');
INSERT INTO `pcd` VALUES ('1606', '沂南县', 'd', '1602');
INSERT INTO `pcd` VALUES ('1607', '郯城县', 'd', '1602');
INSERT INTO `pcd` VALUES ('1608', '沂水县', 'd', '1602');
INSERT INTO `pcd` VALUES ('1609', '苍山县', 'd', '1602');
INSERT INTO `pcd` VALUES ('1610', '费县', 'd', '1602');
INSERT INTO `pcd` VALUES ('1611', '平邑县', 'd', '1602');
INSERT INTO `pcd` VALUES ('1612', '莒南县', 'd', '1602');
INSERT INTO `pcd` VALUES ('1613', '蒙阴县', 'd', '1602');
INSERT INTO `pcd` VALUES ('1614', '临沭县', 'd', '1602');
INSERT INTO `pcd` VALUES ('1615', '其他', 'd', '1602');
INSERT INTO `pcd` VALUES ('1616', '德州', 'c', '1484');
INSERT INTO `pcd` VALUES ('1617', '德城区', 'd', '1616');
INSERT INTO `pcd` VALUES ('1618', '乐陵市', 'd', '1616');
INSERT INTO `pcd` VALUES ('1619', '禹城市', 'd', '1616');
INSERT INTO `pcd` VALUES ('1620', '陵县', 'd', '1616');
INSERT INTO `pcd` VALUES ('1621', '宁津县', 'd', '1616');
INSERT INTO `pcd` VALUES ('1622', '齐河县', 'd', '1616');
INSERT INTO `pcd` VALUES ('1623', '武城县', 'd', '1616');
INSERT INTO `pcd` VALUES ('1624', '庆云县', 'd', '1616');
INSERT INTO `pcd` VALUES ('1625', '平原县', 'd', '1616');
INSERT INTO `pcd` VALUES ('1626', '夏津县', 'd', '1616');
INSERT INTO `pcd` VALUES ('1627', '临邑县', 'd', '1616');
INSERT INTO `pcd` VALUES ('1628', '其他', 'd', '1616');
INSERT INTO `pcd` VALUES ('1629', '聊城', 'c', '1484');
INSERT INTO `pcd` VALUES ('1630', '东昌府区', 'd', '1629');
INSERT INTO `pcd` VALUES ('1631', '临清市', 'd', '1629');
INSERT INTO `pcd` VALUES ('1632', '高唐县', 'd', '1629');
INSERT INTO `pcd` VALUES ('1633', '阳谷县', 'd', '1629');
INSERT INTO `pcd` VALUES ('1634', '茌平县', 'd', '1629');
INSERT INTO `pcd` VALUES ('1635', '莘县', 'd', '1629');
INSERT INTO `pcd` VALUES ('1636', '东阿县', 'd', '1629');
INSERT INTO `pcd` VALUES ('1637', '冠县', 'd', '1629');
INSERT INTO `pcd` VALUES ('1638', '其他', 'd', '1629');
INSERT INTO `pcd` VALUES ('1639', '滨州', 'c', '1484');
INSERT INTO `pcd` VALUES ('1640', '滨城区', 'd', '1639');
INSERT INTO `pcd` VALUES ('1641', '邹平县', 'd', '1639');
INSERT INTO `pcd` VALUES ('1642', '沾化县', 'd', '1639');
INSERT INTO `pcd` VALUES ('1643', '惠民县', 'd', '1639');
INSERT INTO `pcd` VALUES ('1644', '博兴县', 'd', '1639');
INSERT INTO `pcd` VALUES ('1645', '阳信县', 'd', '1639');
INSERT INTO `pcd` VALUES ('1646', '无棣县', 'd', '1639');
INSERT INTO `pcd` VALUES ('1647', '其他', 'd', '1639');
INSERT INTO `pcd` VALUES ('1648', '菏泽', 'c', '1484');
INSERT INTO `pcd` VALUES ('1649', '牡丹区', 'd', '1648');
INSERT INTO `pcd` VALUES ('1650', '鄄城县', 'd', '1648');
INSERT INTO `pcd` VALUES ('1651', '单县', 'd', '1648');
INSERT INTO `pcd` VALUES ('1652', '郓城县', 'd', '1648');
INSERT INTO `pcd` VALUES ('1653', '曹县', 'd', '1648');
INSERT INTO `pcd` VALUES ('1654', '定陶县', 'd', '1648');
INSERT INTO `pcd` VALUES ('1655', '巨野县', 'd', '1648');
INSERT INTO `pcd` VALUES ('1656', '东明县', 'd', '1648');
INSERT INTO `pcd` VALUES ('1657', '成武县', 'd', '1648');
INSERT INTO `pcd` VALUES ('1658', '其他', 'd', '1648');
INSERT INTO `pcd` VALUES ('1659', '其他', 'c', '1484');
INSERT INTO `pcd` VALUES ('1660', '其他', 'd', '1659');
INSERT INTO `pcd` VALUES ('1661', '河南', 'p', null);
INSERT INTO `pcd` VALUES ('1662', '郑州', 'c', '1661');
INSERT INTO `pcd` VALUES ('1663', '中原区', 'd', '1662');
INSERT INTO `pcd` VALUES ('1664', '金水区', 'd', '1662');
INSERT INTO `pcd` VALUES ('1665', '二七区', 'd', '1662');
INSERT INTO `pcd` VALUES ('1666', '管城回族区', 'd', '1662');
INSERT INTO `pcd` VALUES ('1667', '上街区', 'd', '1662');
INSERT INTO `pcd` VALUES ('1668', '惠济区', 'd', '1662');
INSERT INTO `pcd` VALUES ('1669', '巩义市', 'd', '1662');
INSERT INTO `pcd` VALUES ('1670', '新郑市', 'd', '1662');
INSERT INTO `pcd` VALUES ('1671', '新密市', 'd', '1662');
INSERT INTO `pcd` VALUES ('1672', '登封市', 'd', '1662');
INSERT INTO `pcd` VALUES ('1673', '荥阳市', 'd', '1662');
INSERT INTO `pcd` VALUES ('1674', '中牟县', 'd', '1662');
INSERT INTO `pcd` VALUES ('1675', '其他', 'd', '1662');
INSERT INTO `pcd` VALUES ('1676', '开封', 'c', '1661');
INSERT INTO `pcd` VALUES ('1677', '鼓楼区', 'd', '1676');
INSERT INTO `pcd` VALUES ('1678', '龙亭区', 'd', '1676');
INSERT INTO `pcd` VALUES ('1679', '顺河回族区', 'd', '1676');
INSERT INTO `pcd` VALUES ('1680', '禹王台区', 'd', '1676');
INSERT INTO `pcd` VALUES ('1681', '金明区', 'd', '1676');
INSERT INTO `pcd` VALUES ('1682', '开封县', 'd', '1676');
INSERT INTO `pcd` VALUES ('1683', '尉氏县', 'd', '1676');
INSERT INTO `pcd` VALUES ('1684', '兰考县', 'd', '1676');
INSERT INTO `pcd` VALUES ('1685', '杞县', 'd', '1676');
INSERT INTO `pcd` VALUES ('1686', '通许县', 'd', '1676');
INSERT INTO `pcd` VALUES ('1687', '其他', 'd', '1676');
INSERT INTO `pcd` VALUES ('1688', '洛阳', 'c', '1661');
INSERT INTO `pcd` VALUES ('1689', '西工区', 'd', '1688');
INSERT INTO `pcd` VALUES ('1690', '老城区', 'd', '1688');
INSERT INTO `pcd` VALUES ('1691', '涧西区', 'd', '1688');
INSERT INTO `pcd` VALUES ('1692', '瀍河回族区', 'd', '1688');
INSERT INTO `pcd` VALUES ('1693', '洛龙区', 'd', '1688');
INSERT INTO `pcd` VALUES ('1694', '吉利区', 'd', '1688');
INSERT INTO `pcd` VALUES ('1695', '偃师市', 'd', '1688');
INSERT INTO `pcd` VALUES ('1696', '孟津县', 'd', '1688');
INSERT INTO `pcd` VALUES ('1697', '汝阳县', 'd', '1688');
INSERT INTO `pcd` VALUES ('1698', '伊川县', 'd', '1688');
INSERT INTO `pcd` VALUES ('1699', '洛宁县', 'd', '1688');
INSERT INTO `pcd` VALUES ('1700', '嵩县', 'd', '1688');
INSERT INTO `pcd` VALUES ('1701', '宜阳县', 'd', '1688');
INSERT INTO `pcd` VALUES ('1702', '新安县', 'd', '1688');
INSERT INTO `pcd` VALUES ('1703', '栾川县', 'd', '1688');
INSERT INTO `pcd` VALUES ('1704', '其他', 'd', '1688');
INSERT INTO `pcd` VALUES ('1705', '平顶山', 'c', '1661');
INSERT INTO `pcd` VALUES ('1706', '新华区', 'd', '1705');
INSERT INTO `pcd` VALUES ('1707', '卫东区', 'd', '1705');
INSERT INTO `pcd` VALUES ('1708', '湛河区', 'd', '1705');
INSERT INTO `pcd` VALUES ('1709', '石龙区', 'd', '1705');
INSERT INTO `pcd` VALUES ('1710', '汝州市', 'd', '1705');
INSERT INTO `pcd` VALUES ('1711', '舞钢市', 'd', '1705');
INSERT INTO `pcd` VALUES ('1712', '宝丰县', 'd', '1705');
INSERT INTO `pcd` VALUES ('1713', '叶县', 'd', '1705');
INSERT INTO `pcd` VALUES ('1714', '郏县', 'd', '1705');
INSERT INTO `pcd` VALUES ('1715', '鲁山县', 'd', '1705');
INSERT INTO `pcd` VALUES ('1716', '其他', 'd', '1705');
INSERT INTO `pcd` VALUES ('1717', '安阳', 'c', '1661');
INSERT INTO `pcd` VALUES ('1718', '北关区', 'd', '1717');
INSERT INTO `pcd` VALUES ('1719', '文峰区', 'd', '1717');
INSERT INTO `pcd` VALUES ('1720', '殷都区', 'd', '1717');
INSERT INTO `pcd` VALUES ('1721', '龙安区', 'd', '1717');
INSERT INTO `pcd` VALUES ('1722', '林州市', 'd', '1717');
INSERT INTO `pcd` VALUES ('1723', '安阳县', 'd', '1717');
INSERT INTO `pcd` VALUES ('1724', '滑县', 'd', '1717');
INSERT INTO `pcd` VALUES ('1725', '内黄县', 'd', '1717');
INSERT INTO `pcd` VALUES ('1726', '汤阴县', 'd', '1717');
INSERT INTO `pcd` VALUES ('1727', '其他', 'd', '1717');
INSERT INTO `pcd` VALUES ('1728', '鹤壁', 'c', '1661');
INSERT INTO `pcd` VALUES ('1729', '淇滨区', 'd', '1728');
INSERT INTO `pcd` VALUES ('1730', '山城区', 'd', '1728');
INSERT INTO `pcd` VALUES ('1731', '鹤山区', 'd', '1728');
INSERT INTO `pcd` VALUES ('1732', '浚县', 'd', '1728');
INSERT INTO `pcd` VALUES ('1733', '淇县', 'd', '1728');
INSERT INTO `pcd` VALUES ('1734', '其他', 'd', '1728');
INSERT INTO `pcd` VALUES ('1735', '新乡', 'c', '1661');
INSERT INTO `pcd` VALUES ('1736', '卫滨区', 'd', '1735');
INSERT INTO `pcd` VALUES ('1737', '红旗区', 'd', '1735');
INSERT INTO `pcd` VALUES ('1738', '凤泉区', 'd', '1735');
INSERT INTO `pcd` VALUES ('1739', '牧野区', 'd', '1735');
INSERT INTO `pcd` VALUES ('1740', '卫辉市', 'd', '1735');
INSERT INTO `pcd` VALUES ('1741', '辉县市', 'd', '1735');
INSERT INTO `pcd` VALUES ('1742', '新乡县', 'd', '1735');
INSERT INTO `pcd` VALUES ('1743', '获嘉县', 'd', '1735');
INSERT INTO `pcd` VALUES ('1744', '原阳县', 'd', '1735');
INSERT INTO `pcd` VALUES ('1745', '长垣县', 'd', '1735');
INSERT INTO `pcd` VALUES ('1746', '封丘县', 'd', '1735');
INSERT INTO `pcd` VALUES ('1747', '延津县', 'd', '1735');
INSERT INTO `pcd` VALUES ('1748', '其他', 'd', '1735');
INSERT INTO `pcd` VALUES ('1749', '焦作', 'c', '1661');
INSERT INTO `pcd` VALUES ('1750', '解放区', 'd', '1749');
INSERT INTO `pcd` VALUES ('1751', '中站区', 'd', '1749');
INSERT INTO `pcd` VALUES ('1752', '马村区', 'd', '1749');
INSERT INTO `pcd` VALUES ('1753', '山阳区', 'd', '1749');
INSERT INTO `pcd` VALUES ('1754', '沁阳市', 'd', '1749');
INSERT INTO `pcd` VALUES ('1755', '孟州市', 'd', '1749');
INSERT INTO `pcd` VALUES ('1756', '修武县', 'd', '1749');
INSERT INTO `pcd` VALUES ('1757', '温县', 'd', '1749');
INSERT INTO `pcd` VALUES ('1758', '武陟县', 'd', '1749');
INSERT INTO `pcd` VALUES ('1759', '博爱县', 'd', '1749');
INSERT INTO `pcd` VALUES ('1760', '其他', 'd', '1749');
INSERT INTO `pcd` VALUES ('1761', '濮阳', 'c', '1661');
INSERT INTO `pcd` VALUES ('1762', '华龙区', 'd', '1761');
INSERT INTO `pcd` VALUES ('1763', '濮阳县', 'd', '1761');
INSERT INTO `pcd` VALUES ('1764', '南乐县', 'd', '1761');
INSERT INTO `pcd` VALUES ('1765', '台前县', 'd', '1761');
INSERT INTO `pcd` VALUES ('1766', '清丰县', 'd', '1761');
INSERT INTO `pcd` VALUES ('1767', '范县', 'd', '1761');
INSERT INTO `pcd` VALUES ('1768', '其他', 'd', '1761');
INSERT INTO `pcd` VALUES ('1769', '许昌', 'c', '1661');
INSERT INTO `pcd` VALUES ('1770', '魏都区', 'd', '1769');
INSERT INTO `pcd` VALUES ('1771', '禹州市', 'd', '1769');
INSERT INTO `pcd` VALUES ('1772', '长葛市', 'd', '1769');
INSERT INTO `pcd` VALUES ('1773', '许昌县', 'd', '1769');
INSERT INTO `pcd` VALUES ('1774', '鄢陵县', 'd', '1769');
INSERT INTO `pcd` VALUES ('1775', '襄城县', 'd', '1769');
INSERT INTO `pcd` VALUES ('1776', '其他', 'd', '1769');
INSERT INTO `pcd` VALUES ('1777', '漯河', 'c', '1661');
INSERT INTO `pcd` VALUES ('1778', '源汇区', 'd', '1777');
INSERT INTO `pcd` VALUES ('1779', '郾城区', 'd', '1777');
INSERT INTO `pcd` VALUES ('1780', '召陵区', 'd', '1777');
INSERT INTO `pcd` VALUES ('1781', '临颍县', 'd', '1777');
INSERT INTO `pcd` VALUES ('1782', '舞阳县', 'd', '1777');
INSERT INTO `pcd` VALUES ('1783', '其他', 'd', '1777');
INSERT INTO `pcd` VALUES ('1784', '三门峡', 'c', '1661');
INSERT INTO `pcd` VALUES ('1785', '湖滨区', 'd', '1784');
INSERT INTO `pcd` VALUES ('1786', '义马市', 'd', '1784');
INSERT INTO `pcd` VALUES ('1787', '灵宝市', 'd', '1784');
INSERT INTO `pcd` VALUES ('1788', '渑池县', 'd', '1784');
INSERT INTO `pcd` VALUES ('1789', '卢氏县', 'd', '1784');
INSERT INTO `pcd` VALUES ('1790', '陕县', 'd', '1784');
INSERT INTO `pcd` VALUES ('1791', '其他', 'd', '1784');
INSERT INTO `pcd` VALUES ('1792', '南阳', 'c', '1661');
INSERT INTO `pcd` VALUES ('1793', '卧龙区', 'd', '1792');
INSERT INTO `pcd` VALUES ('1794', '宛城区', 'd', '1792');
INSERT INTO `pcd` VALUES ('1795', '邓州市', 'd', '1792');
INSERT INTO `pcd` VALUES ('1796', '桐柏县', 'd', '1792');
INSERT INTO `pcd` VALUES ('1797', '方城县', 'd', '1792');
INSERT INTO `pcd` VALUES ('1798', '淅川县', 'd', '1792');
INSERT INTO `pcd` VALUES ('1799', '镇平县', 'd', '1792');
INSERT INTO `pcd` VALUES ('1800', '唐河县', 'd', '1792');
INSERT INTO `pcd` VALUES ('1801', '南召县', 'd', '1792');
INSERT INTO `pcd` VALUES ('1802', '内乡县', 'd', '1792');
INSERT INTO `pcd` VALUES ('1803', '新野县', 'd', '1792');
INSERT INTO `pcd` VALUES ('1804', '社旗县', 'd', '1792');
INSERT INTO `pcd` VALUES ('1805', '西峡县', 'd', '1792');
INSERT INTO `pcd` VALUES ('1806', '其他', 'd', '1792');
INSERT INTO `pcd` VALUES ('1807', '商丘', 'c', '1661');
INSERT INTO `pcd` VALUES ('1808', '梁园区', 'd', '1807');
INSERT INTO `pcd` VALUES ('1809', '睢阳区', 'd', '1807');
INSERT INTO `pcd` VALUES ('1810', '永城市', 'd', '1807');
INSERT INTO `pcd` VALUES ('1811', '宁陵县', 'd', '1807');
INSERT INTO `pcd` VALUES ('1812', '虞城县', 'd', '1807');
INSERT INTO `pcd` VALUES ('1813', '民权县', 'd', '1807');
INSERT INTO `pcd` VALUES ('1814', '夏邑县', 'd', '1807');
INSERT INTO `pcd` VALUES ('1815', '柘城县', 'd', '1807');
INSERT INTO `pcd` VALUES ('1816', '睢县', 'd', '1807');
INSERT INTO `pcd` VALUES ('1817', '其他', 'd', '1807');
INSERT INTO `pcd` VALUES ('1818', '信阳', 'c', '1661');
INSERT INTO `pcd` VALUES ('1819', '浉河区', 'd', '1818');
INSERT INTO `pcd` VALUES ('1820', '平桥区', 'd', '1818');
INSERT INTO `pcd` VALUES ('1821', '潢川县', 'd', '1818');
INSERT INTO `pcd` VALUES ('1822', '淮滨县', 'd', '1818');
INSERT INTO `pcd` VALUES ('1823', '息县', 'd', '1818');
INSERT INTO `pcd` VALUES ('1824', '新县', 'd', '1818');
INSERT INTO `pcd` VALUES ('1825', '商城县', 'd', '1818');
INSERT INTO `pcd` VALUES ('1826', '固始县', 'd', '1818');
INSERT INTO `pcd` VALUES ('1827', '罗山县', 'd', '1818');
INSERT INTO `pcd` VALUES ('1828', '光山县', 'd', '1818');
INSERT INTO `pcd` VALUES ('1829', '其他', 'd', '1818');
INSERT INTO `pcd` VALUES ('1830', '周口', 'c', '1661');
INSERT INTO `pcd` VALUES ('1831', '川汇区', 'd', '1830');
INSERT INTO `pcd` VALUES ('1832', '项城市', 'd', '1830');
INSERT INTO `pcd` VALUES ('1833', '商水县', 'd', '1830');
INSERT INTO `pcd` VALUES ('1834', '淮阳县', 'd', '1830');
INSERT INTO `pcd` VALUES ('1835', '太康县', 'd', '1830');
INSERT INTO `pcd` VALUES ('1836', '鹿邑县', 'd', '1830');
INSERT INTO `pcd` VALUES ('1837', '西华县', 'd', '1830');
INSERT INTO `pcd` VALUES ('1838', '扶沟县', 'd', '1830');
INSERT INTO `pcd` VALUES ('1839', '沈丘县', 'd', '1830');
INSERT INTO `pcd` VALUES ('1840', '郸城县', 'd', '1830');
INSERT INTO `pcd` VALUES ('1841', '其他', 'd', '1830');
INSERT INTO `pcd` VALUES ('1842', '驻马店', 'c', '1661');
INSERT INTO `pcd` VALUES ('1843', '驿城区', 'd', '1842');
INSERT INTO `pcd` VALUES ('1844', '确山县', 'd', '1842');
INSERT INTO `pcd` VALUES ('1845', '新蔡县', 'd', '1842');
INSERT INTO `pcd` VALUES ('1846', '上蔡县', 'd', '1842');
INSERT INTO `pcd` VALUES ('1847', '西平县', 'd', '1842');
INSERT INTO `pcd` VALUES ('1848', '泌阳县', 'd', '1842');
INSERT INTO `pcd` VALUES ('1849', '平舆县', 'd', '1842');
INSERT INTO `pcd` VALUES ('1850', '汝南县', 'd', '1842');
INSERT INTO `pcd` VALUES ('1851', '遂平县', 'd', '1842');
INSERT INTO `pcd` VALUES ('1852', '正阳县', 'd', '1842');
INSERT INTO `pcd` VALUES ('1853', '其他', 'd', '1842');
INSERT INTO `pcd` VALUES ('1855', '济源市', 'd', '1854');
INSERT INTO `pcd` VALUES ('1856', '其他', 'd', '1854');
INSERT INTO `pcd` VALUES ('1857', '其他', 'c', '1661');
INSERT INTO `pcd` VALUES ('1858', '其他', 'd', '1857');
INSERT INTO `pcd` VALUES ('1859', '湖北', 'p', null);
INSERT INTO `pcd` VALUES ('1860', '武汉', 'c', '1859');
INSERT INTO `pcd` VALUES ('1861', '江岸区', 'd', '1860');
INSERT INTO `pcd` VALUES ('1862', '武昌区', 'd', '1860');
INSERT INTO `pcd` VALUES ('1863', '江汉区', 'd', '1860');
INSERT INTO `pcd` VALUES ('1864', '硚口区', 'd', '1860');
INSERT INTO `pcd` VALUES ('1865', '汉阳区', 'd', '1860');
INSERT INTO `pcd` VALUES ('1866', '青山区', 'd', '1860');
INSERT INTO `pcd` VALUES ('1867', '洪山区', 'd', '1860');
INSERT INTO `pcd` VALUES ('1868', '东西湖区', 'd', '1860');
INSERT INTO `pcd` VALUES ('1869', '汉南区', 'd', '1860');
INSERT INTO `pcd` VALUES ('1870', '蔡甸区', 'd', '1860');
INSERT INTO `pcd` VALUES ('1871', '江夏区', 'd', '1860');
INSERT INTO `pcd` VALUES ('1872', '黄陂区', 'd', '1860');
INSERT INTO `pcd` VALUES ('1873', '新洲区', 'd', '1860');
INSERT INTO `pcd` VALUES ('1874', '其他', 'd', '1860');
INSERT INTO `pcd` VALUES ('1875', '黄石', 'c', '1859');
INSERT INTO `pcd` VALUES ('1876', '黄石港区', 'd', '1875');
INSERT INTO `pcd` VALUES ('1877', '西塞山区', 'd', '1875');
INSERT INTO `pcd` VALUES ('1878', '下陆区', 'd', '1875');
INSERT INTO `pcd` VALUES ('1879', '铁山区', 'd', '1875');
INSERT INTO `pcd` VALUES ('1880', '大冶市', 'd', '1875');
INSERT INTO `pcd` VALUES ('1881', '阳新县', 'd', '1875');
INSERT INTO `pcd` VALUES ('1882', '其他', 'd', '1875');
INSERT INTO `pcd` VALUES ('1883', '十堰', 'c', '1859');
INSERT INTO `pcd` VALUES ('1884', '张湾区', 'd', '1883');
INSERT INTO `pcd` VALUES ('1885', '茅箭区', 'd', '1883');
INSERT INTO `pcd` VALUES ('1886', '丹江口市', 'd', '1883');
INSERT INTO `pcd` VALUES ('1887', '郧县', 'd', '1883');
INSERT INTO `pcd` VALUES ('1888', '竹山县', 'd', '1883');
INSERT INTO `pcd` VALUES ('1889', '房县', 'd', '1883');
INSERT INTO `pcd` VALUES ('1890', '郧西县', 'd', '1883');
INSERT INTO `pcd` VALUES ('1891', '竹溪县', 'd', '1883');
INSERT INTO `pcd` VALUES ('1892', '其他', 'd', '1883');
INSERT INTO `pcd` VALUES ('1893', '荆州', 'c', '1859');
INSERT INTO `pcd` VALUES ('1894', '沙市区', 'd', '1893');
INSERT INTO `pcd` VALUES ('1895', '荆州区', 'd', '1893');
INSERT INTO `pcd` VALUES ('1896', '洪湖市', 'd', '1893');
INSERT INTO `pcd` VALUES ('1897', '石首市', 'd', '1893');
INSERT INTO `pcd` VALUES ('1898', '松滋市', 'd', '1893');
INSERT INTO `pcd` VALUES ('1899', '监利县', 'd', '1893');
INSERT INTO `pcd` VALUES ('1900', '公安县', 'd', '1893');
INSERT INTO `pcd` VALUES ('1901', '江陵县', 'd', '1893');
INSERT INTO `pcd` VALUES ('1902', '其他', 'd', '1893');
INSERT INTO `pcd` VALUES ('1903', '宜昌', 'c', '1859');
INSERT INTO `pcd` VALUES ('1904', '西陵区', 'd', '1903');
INSERT INTO `pcd` VALUES ('1905', '伍家岗区', 'd', '1903');
INSERT INTO `pcd` VALUES ('1906', '点军区', 'd', '1903');
INSERT INTO `pcd` VALUES ('1907', '猇亭区', 'd', '1903');
INSERT INTO `pcd` VALUES ('1908', '夷陵区', 'd', '1903');
INSERT INTO `pcd` VALUES ('1909', '宜都市', 'd', '1903');
INSERT INTO `pcd` VALUES ('1910', '当阳市', 'd', '1903');
INSERT INTO `pcd` VALUES ('1911', '枝江市', 'd', '1903');
INSERT INTO `pcd` VALUES ('1912', '秭归县', 'd', '1903');
INSERT INTO `pcd` VALUES ('1913', '远安县', 'd', '1903');
INSERT INTO `pcd` VALUES ('1914', '兴山县', 'd', '1903');
INSERT INTO `pcd` VALUES ('1915', '五峰土家族自治县', 'd', '1903');
INSERT INTO `pcd` VALUES ('1916', '长阳土家族自治县', 'd', '1903');
INSERT INTO `pcd` VALUES ('1917', '其他', 'd', '1903');
INSERT INTO `pcd` VALUES ('1918', '襄樊', 'c', '1859');
INSERT INTO `pcd` VALUES ('1919', '襄城区', 'd', '1918');
INSERT INTO `pcd` VALUES ('1920', '樊城区', 'd', '1918');
INSERT INTO `pcd` VALUES ('1921', '襄阳区', 'd', '1918');
INSERT INTO `pcd` VALUES ('1922', '老河口市', 'd', '1918');
INSERT INTO `pcd` VALUES ('1923', '枣阳市', 'd', '1918');
INSERT INTO `pcd` VALUES ('1924', '宜城市', 'd', '1918');
INSERT INTO `pcd` VALUES ('1925', '南漳县', 'd', '1918');
INSERT INTO `pcd` VALUES ('1926', '谷城县', 'd', '1918');
INSERT INTO `pcd` VALUES ('1927', '保康县', 'd', '1918');
INSERT INTO `pcd` VALUES ('1928', '其他', 'd', '1918');
INSERT INTO `pcd` VALUES ('1929', '鄂州', 'c', '1859');
INSERT INTO `pcd` VALUES ('1930', '鄂城区', 'd', '1929');
INSERT INTO `pcd` VALUES ('1931', '华容区', 'd', '1929');
INSERT INTO `pcd` VALUES ('1932', '梁子湖区', 'd', '1929');
INSERT INTO `pcd` VALUES ('1933', '其他', 'd', '1929');
INSERT INTO `pcd` VALUES ('1934', '荆门', 'c', '1859');
INSERT INTO `pcd` VALUES ('1935', '东宝区', 'd', '1934');
INSERT INTO `pcd` VALUES ('1936', '掇刀区', 'd', '1934');
INSERT INTO `pcd` VALUES ('1937', '钟祥市', 'd', '1934');
INSERT INTO `pcd` VALUES ('1938', '京山县', 'd', '1934');
INSERT INTO `pcd` VALUES ('1939', '沙洋县', 'd', '1934');
INSERT INTO `pcd` VALUES ('1940', '其他', 'd', '1934');
INSERT INTO `pcd` VALUES ('1941', '孝感', 'c', '1859');
INSERT INTO `pcd` VALUES ('1942', '孝南区', 'd', '1941');
INSERT INTO `pcd` VALUES ('1943', '应城市', 'd', '1941');
INSERT INTO `pcd` VALUES ('1944', '安陆市', 'd', '1941');
INSERT INTO `pcd` VALUES ('1945', '汉川市', 'd', '1941');
INSERT INTO `pcd` VALUES ('1946', '云梦县', 'd', '1941');
INSERT INTO `pcd` VALUES ('1947', '大悟县', 'd', '1941');
INSERT INTO `pcd` VALUES ('1948', '孝昌县', 'd', '1941');
INSERT INTO `pcd` VALUES ('1949', '其他', 'd', '1941');
INSERT INTO `pcd` VALUES ('1950', '黄冈', 'c', '1859');
INSERT INTO `pcd` VALUES ('1951', '黄州区', 'd', '1950');
INSERT INTO `pcd` VALUES ('1952', '麻城市', 'd', '1950');
INSERT INTO `pcd` VALUES ('1953', '武穴市', 'd', '1950');
INSERT INTO `pcd` VALUES ('1954', '红安县', 'd', '1950');
INSERT INTO `pcd` VALUES ('1955', '罗田县', 'd', '1950');
INSERT INTO `pcd` VALUES ('1956', '浠水县', 'd', '1950');
INSERT INTO `pcd` VALUES ('1957', '蕲春县', 'd', '1950');
INSERT INTO `pcd` VALUES ('1958', '黄梅县', 'd', '1950');
INSERT INTO `pcd` VALUES ('1959', '英山县', 'd', '1950');
INSERT INTO `pcd` VALUES ('1960', '团风县', 'd', '1950');
INSERT INTO `pcd` VALUES ('1961', '其他', 'd', '1950');
INSERT INTO `pcd` VALUES ('1962', '咸宁', 'c', '1859');
INSERT INTO `pcd` VALUES ('1963', '咸安区', 'd', '1962');
INSERT INTO `pcd` VALUES ('1964', '赤壁市', 'd', '1962');
INSERT INTO `pcd` VALUES ('1965', '嘉鱼县', 'd', '1962');
INSERT INTO `pcd` VALUES ('1966', '通山县', 'd', '1962');
INSERT INTO `pcd` VALUES ('1967', '崇阳县', 'd', '1962');
INSERT INTO `pcd` VALUES ('1968', '通城县', 'd', '1962');
INSERT INTO `pcd` VALUES ('1969', '其他', 'd', '1962');
INSERT INTO `pcd` VALUES ('1970', '随州', 'c', '1859');
INSERT INTO `pcd` VALUES ('1971', '曾都区', 'd', '1970');
INSERT INTO `pcd` VALUES ('1972', '广水市', 'd', '1970');
INSERT INTO `pcd` VALUES ('1973', '其他', 'd', '1970');
INSERT INTO `pcd` VALUES ('1974', '恩施土家族苗族自治州', 'c', '1859');
INSERT INTO `pcd` VALUES ('1975', '恩施市', 'd', '1974');
INSERT INTO `pcd` VALUES ('1976', '利川市', 'd', '1974');
INSERT INTO `pcd` VALUES ('1977', '建始县', 'd', '1974');
INSERT INTO `pcd` VALUES ('1978', '来凤县', 'd', '1974');
INSERT INTO `pcd` VALUES ('1979', '巴东县', 'd', '1974');
INSERT INTO `pcd` VALUES ('1980', '鹤峰县', 'd', '1974');
INSERT INTO `pcd` VALUES ('1981', '宣恩县', 'd', '1974');
INSERT INTO `pcd` VALUES ('1982', '咸丰县', 'd', '1974');
INSERT INTO `pcd` VALUES ('1983', '其他', 'd', '1974');
INSERT INTO `pcd` VALUES ('1984', '仙桃', 'c', '1859');
INSERT INTO `pcd` VALUES ('1985', '仙桃', 'd', '1984');
INSERT INTO `pcd` VALUES ('1986', '天门', 'c', '1859');
INSERT INTO `pcd` VALUES ('1987', '天门', 'd', '1986');
INSERT INTO `pcd` VALUES ('1988', '潜江', 'c', '1859');
INSERT INTO `pcd` VALUES ('1989', '潜江', 'd', '1988');
INSERT INTO `pcd` VALUES ('1990', '神农架林区', 'c', '1859');
INSERT INTO `pcd` VALUES ('1991', '神农架林区', 'd', '1990');
INSERT INTO `pcd` VALUES ('1992', '其他', 'c', '1859');
INSERT INTO `pcd` VALUES ('1993', '其他', 'd', '1992');
INSERT INTO `pcd` VALUES ('1994', '湖南', 'p', null);
INSERT INTO `pcd` VALUES ('1995', '长沙', 'c', '1994');
INSERT INTO `pcd` VALUES ('1996', '岳麓区', 'd', '1995');
INSERT INTO `pcd` VALUES ('1997', '芙蓉区', 'd', '1995');
INSERT INTO `pcd` VALUES ('1998', '天心区', 'd', '1995');
INSERT INTO `pcd` VALUES ('1999', '开福区', 'd', '1995');
INSERT INTO `pcd` VALUES ('2000', '雨花区', 'd', '1995');
INSERT INTO `pcd` VALUES ('2001', '浏阳市', 'd', '1995');
INSERT INTO `pcd` VALUES ('2002', '长沙县', 'd', '1995');
INSERT INTO `pcd` VALUES ('2003', '望城县', 'd', '1995');
INSERT INTO `pcd` VALUES ('2004', '宁乡县', 'd', '1995');
INSERT INTO `pcd` VALUES ('2005', '其他', 'd', '1995');
INSERT INTO `pcd` VALUES ('2006', '株洲', 'c', '1994');
INSERT INTO `pcd` VALUES ('2007', '天元区', 'd', '2006');
INSERT INTO `pcd` VALUES ('2008', '荷塘区', 'd', '2006');
INSERT INTO `pcd` VALUES ('2009', '芦淞区', 'd', '2006');
INSERT INTO `pcd` VALUES ('2010', '石峰区', 'd', '2006');
INSERT INTO `pcd` VALUES ('2011', '醴陵市', 'd', '2006');
INSERT INTO `pcd` VALUES ('2012', '株洲县', 'd', '2006');
INSERT INTO `pcd` VALUES ('2013', '炎陵县', 'd', '2006');
INSERT INTO `pcd` VALUES ('2014', '茶陵县', 'd', '2006');
INSERT INTO `pcd` VALUES ('2015', '攸县', 'd', '2006');
INSERT INTO `pcd` VALUES ('2016', '其他', 'd', '2006');
INSERT INTO `pcd` VALUES ('2017', '湘潭', 'c', '1994');
INSERT INTO `pcd` VALUES ('2018', '岳塘区', 'd', '2017');
INSERT INTO `pcd` VALUES ('2019', '雨湖区', 'd', '2017');
INSERT INTO `pcd` VALUES ('2020', '湘乡市', 'd', '2017');
INSERT INTO `pcd` VALUES ('2021', '韶山市', 'd', '2017');
INSERT INTO `pcd` VALUES ('2022', '湘潭县', 'd', '2017');
INSERT INTO `pcd` VALUES ('2023', '其他', 'd', '2017');
INSERT INTO `pcd` VALUES ('2024', '衡阳', 'c', '1994');
INSERT INTO `pcd` VALUES ('2025', '雁峰区', 'd', '2024');
INSERT INTO `pcd` VALUES ('2026', '珠晖区', 'd', '2024');
INSERT INTO `pcd` VALUES ('2027', '石鼓区', 'd', '2024');
INSERT INTO `pcd` VALUES ('2028', '蒸湘区', 'd', '2024');
INSERT INTO `pcd` VALUES ('2029', '南岳区', 'd', '2024');
INSERT INTO `pcd` VALUES ('2030', '耒阳市', 'd', '2024');
INSERT INTO `pcd` VALUES ('2031', '常宁市', 'd', '2024');
INSERT INTO `pcd` VALUES ('2032', '衡阳县', 'd', '2024');
INSERT INTO `pcd` VALUES ('2033', '衡东县', 'd', '2024');
INSERT INTO `pcd` VALUES ('2034', '衡山县', 'd', '2024');
INSERT INTO `pcd` VALUES ('2035', '衡南县', 'd', '2024');
INSERT INTO `pcd` VALUES ('2036', '祁东县', 'd', '2024');
INSERT INTO `pcd` VALUES ('2037', '其他', 'd', '2024');
INSERT INTO `pcd` VALUES ('2038', '邵阳', 'c', '1994');
INSERT INTO `pcd` VALUES ('2039', '双清区', 'd', '2038');
INSERT INTO `pcd` VALUES ('2040', '大祥区', 'd', '2038');
INSERT INTO `pcd` VALUES ('2041', '北塔区', 'd', '2038');
INSERT INTO `pcd` VALUES ('2042', '武冈市', 'd', '2038');
INSERT INTO `pcd` VALUES ('2043', '邵东县', 'd', '2038');
INSERT INTO `pcd` VALUES ('2044', '洞口县', 'd', '2038');
INSERT INTO `pcd` VALUES ('2045', '新邵县', 'd', '2038');
INSERT INTO `pcd` VALUES ('2046', '绥宁县', 'd', '2038');
INSERT INTO `pcd` VALUES ('2047', '新宁县', 'd', '2038');
INSERT INTO `pcd` VALUES ('2048', '邵阳县', 'd', '2038');
INSERT INTO `pcd` VALUES ('2049', '隆回县', 'd', '2038');
INSERT INTO `pcd` VALUES ('2050', '城步苗族自治县', 'd', '2038');
INSERT INTO `pcd` VALUES ('2051', '其他', 'd', '2038');
INSERT INTO `pcd` VALUES ('2052', '岳阳', 'c', '1994');
INSERT INTO `pcd` VALUES ('2053', '岳阳楼区', 'd', '2052');
INSERT INTO `pcd` VALUES ('2054', '云溪区', 'd', '2052');
INSERT INTO `pcd` VALUES ('2055', '君山区', 'd', '2052');
INSERT INTO `pcd` VALUES ('2056', '临湘市', 'd', '2052');
INSERT INTO `pcd` VALUES ('2057', '汨罗市', 'd', '2052');
INSERT INTO `pcd` VALUES ('2058', '岳阳县', 'd', '2052');
INSERT INTO `pcd` VALUES ('2059', '湘阴县', 'd', '2052');
INSERT INTO `pcd` VALUES ('2060', '平江县', 'd', '2052');
INSERT INTO `pcd` VALUES ('2061', '华容县', 'd', '2052');
INSERT INTO `pcd` VALUES ('2062', '其他', 'd', '2052');
INSERT INTO `pcd` VALUES ('2063', '常德', 'c', '1994');
INSERT INTO `pcd` VALUES ('2064', '武陵区', 'd', '2063');
INSERT INTO `pcd` VALUES ('2065', '鼎城区', 'd', '2063');
INSERT INTO `pcd` VALUES ('2066', '津市市', 'd', '2063');
INSERT INTO `pcd` VALUES ('2067', '澧县', 'd', '2063');
INSERT INTO `pcd` VALUES ('2068', '临澧县', 'd', '2063');
INSERT INTO `pcd` VALUES ('2069', '桃源县', 'd', '2063');
INSERT INTO `pcd` VALUES ('2070', '汉寿县', 'd', '2063');
INSERT INTO `pcd` VALUES ('2071', '安乡县', 'd', '2063');
INSERT INTO `pcd` VALUES ('2072', '石门县', 'd', '2063');
INSERT INTO `pcd` VALUES ('2073', '其他', 'd', '2063');
INSERT INTO `pcd` VALUES ('2074', '张家界', 'c', '1994');
INSERT INTO `pcd` VALUES ('2075', '永定区', 'd', '2074');
INSERT INTO `pcd` VALUES ('2076', '武陵源区', 'd', '2074');
INSERT INTO `pcd` VALUES ('2077', '慈利县', 'd', '2074');
INSERT INTO `pcd` VALUES ('2078', '桑植县', 'd', '2074');
INSERT INTO `pcd` VALUES ('2079', '其他', 'd', '2074');
INSERT INTO `pcd` VALUES ('2080', '益阳', 'c', '1994');
INSERT INTO `pcd` VALUES ('2081', '赫山区', 'd', '2080');
INSERT INTO `pcd` VALUES ('2082', '资阳区', 'd', '2080');
INSERT INTO `pcd` VALUES ('2083', '沅江市', 'd', '2080');
INSERT INTO `pcd` VALUES ('2084', '桃江县', 'd', '2080');
INSERT INTO `pcd` VALUES ('2085', '南县', 'd', '2080');
INSERT INTO `pcd` VALUES ('2086', '安化县', 'd', '2080');
INSERT INTO `pcd` VALUES ('2087', '其他', 'd', '2080');
INSERT INTO `pcd` VALUES ('2088', '郴州', 'c', '1994');
INSERT INTO `pcd` VALUES ('2089', '北湖区', 'd', '2088');
INSERT INTO `pcd` VALUES ('2090', '苏仙区', 'd', '2088');
INSERT INTO `pcd` VALUES ('2091', '资兴市', 'd', '2088');
INSERT INTO `pcd` VALUES ('2092', '宜章县', 'd', '2088');
INSERT INTO `pcd` VALUES ('2093', '汝城县', 'd', '2088');
INSERT INTO `pcd` VALUES ('2094', '安仁县', 'd', '2088');
INSERT INTO `pcd` VALUES ('2095', '嘉禾县', 'd', '2088');
INSERT INTO `pcd` VALUES ('2096', '临武县', 'd', '2088');
INSERT INTO `pcd` VALUES ('2097', '桂东县', 'd', '2088');
INSERT INTO `pcd` VALUES ('2098', '永兴县', 'd', '2088');
INSERT INTO `pcd` VALUES ('2099', '桂阳县', 'd', '2088');
INSERT INTO `pcd` VALUES ('2100', '其他', 'd', '2088');
INSERT INTO `pcd` VALUES ('2101', '永州', 'c', '1994');
INSERT INTO `pcd` VALUES ('2102', '冷水滩区', 'd', '2101');
INSERT INTO `pcd` VALUES ('2103', '零陵区', 'd', '2101');
INSERT INTO `pcd` VALUES ('2104', '祁阳县', 'd', '2101');
INSERT INTO `pcd` VALUES ('2105', '蓝山县', 'd', '2101');
INSERT INTO `pcd` VALUES ('2106', '宁远县', 'd', '2101');
INSERT INTO `pcd` VALUES ('2107', '新田县', 'd', '2101');
INSERT INTO `pcd` VALUES ('2108', '东安县', 'd', '2101');
INSERT INTO `pcd` VALUES ('2109', '江永县', 'd', '2101');
INSERT INTO `pcd` VALUES ('2110', '道县', 'd', '2101');
INSERT INTO `pcd` VALUES ('2111', '双牌县', 'd', '2101');
INSERT INTO `pcd` VALUES ('2112', '江华瑶族自治县', 'd', '2101');
INSERT INTO `pcd` VALUES ('2113', '其他', 'd', '2101');
INSERT INTO `pcd` VALUES ('2114', '怀化', 'c', '1994');
INSERT INTO `pcd` VALUES ('2115', '鹤城区', 'd', '2114');
INSERT INTO `pcd` VALUES ('2116', '洪江市', 'd', '2114');
INSERT INTO `pcd` VALUES ('2117', '会同县', 'd', '2114');
INSERT INTO `pcd` VALUES ('2118', '沅陵县', 'd', '2114');
INSERT INTO `pcd` VALUES ('2119', '辰溪县', 'd', '2114');
INSERT INTO `pcd` VALUES ('2120', '溆浦县', 'd', '2114');
INSERT INTO `pcd` VALUES ('2121', '中方县', 'd', '2114');
INSERT INTO `pcd` VALUES ('2122', '新晃侗族自治县', 'd', '2114');
INSERT INTO `pcd` VALUES ('2123', '芷江侗族自治县', 'd', '2114');
INSERT INTO `pcd` VALUES ('2124', '通道侗族自治县', 'd', '2114');
INSERT INTO `pcd` VALUES ('2125', '靖州苗族侗族自治县', 'd', '2114');
INSERT INTO `pcd` VALUES ('2126', '麻阳苗族自治县', 'd', '2114');
INSERT INTO `pcd` VALUES ('2127', '其他', 'd', '2114');
INSERT INTO `pcd` VALUES ('2128', '娄底', 'c', '1994');
INSERT INTO `pcd` VALUES ('2129', '娄星区', 'd', '2128');
INSERT INTO `pcd` VALUES ('2130', '冷水江市', 'd', '2128');
INSERT INTO `pcd` VALUES ('2131', '涟源市', 'd', '2128');
INSERT INTO `pcd` VALUES ('2132', '新化县', 'd', '2128');
INSERT INTO `pcd` VALUES ('2133', '双峰县', 'd', '2128');
INSERT INTO `pcd` VALUES ('2134', '其他', 'd', '2128');
INSERT INTO `pcd` VALUES ('2135', '湘西土家族苗族自治州', 'c', '1994');
INSERT INTO `pcd` VALUES ('2136', '吉首市', 'd', '2135');
INSERT INTO `pcd` VALUES ('2137', '古丈县', 'd', '2135');
INSERT INTO `pcd` VALUES ('2138', '龙山县', 'd', '2135');
INSERT INTO `pcd` VALUES ('2139', '永顺县', 'd', '2135');
INSERT INTO `pcd` VALUES ('2140', '凤凰县', 'd', '2135');
INSERT INTO `pcd` VALUES ('2141', '泸溪县', 'd', '2135');
INSERT INTO `pcd` VALUES ('2142', '保靖县', 'd', '2135');
INSERT INTO `pcd` VALUES ('2143', '花垣县', 'd', '2135');
INSERT INTO `pcd` VALUES ('2144', '其他', 'd', '2135');
INSERT INTO `pcd` VALUES ('2145', '其他', 'c', '1994');
INSERT INTO `pcd` VALUES ('2146', '其他', 'd', '2145');
INSERT INTO `pcd` VALUES ('2147', '广东', 'p', null);
INSERT INTO `pcd` VALUES ('2148', '广州', 'c', '2147');
INSERT INTO `pcd` VALUES ('2149', '越秀区', 'd', '2148');
INSERT INTO `pcd` VALUES ('2150', '荔湾区', 'd', '2148');
INSERT INTO `pcd` VALUES ('2151', '海珠区', 'd', '2148');
INSERT INTO `pcd` VALUES ('2152', '天河区', 'd', '2148');
INSERT INTO `pcd` VALUES ('2153', '白云区', 'd', '2148');
INSERT INTO `pcd` VALUES ('2154', '黄埔区', 'd', '2148');
INSERT INTO `pcd` VALUES ('2155', '番禺区', 'd', '2148');
INSERT INTO `pcd` VALUES ('2156', '花都区', 'd', '2148');
INSERT INTO `pcd` VALUES ('2157', '南沙区', 'd', '2148');
INSERT INTO `pcd` VALUES ('2158', '萝岗区', 'd', '2148');
INSERT INTO `pcd` VALUES ('2159', '增城市', 'd', '2148');
INSERT INTO `pcd` VALUES ('2160', '从化市', 'd', '2148');
INSERT INTO `pcd` VALUES ('2161', '其他', 'd', '2148');
INSERT INTO `pcd` VALUES ('2162', '深圳', 'c', '2147');
INSERT INTO `pcd` VALUES ('2163', '福田区', 'd', '2162');
INSERT INTO `pcd` VALUES ('2164', '罗湖区', 'd', '2162');
INSERT INTO `pcd` VALUES ('2165', '南山区', 'd', '2162');
INSERT INTO `pcd` VALUES ('2166', '宝安区', 'd', '2162');
INSERT INTO `pcd` VALUES ('2167', '龙岗区', 'd', '2162');
INSERT INTO `pcd` VALUES ('2168', '盐田区', 'd', '2162');
INSERT INTO `pcd` VALUES ('2169', '其他', 'd', '2162');
INSERT INTO `pcd` VALUES ('2170', '东莞', 'c', '2147');
INSERT INTO `pcd` VALUES ('2171', '莞城', 'd', '2170');
INSERT INTO `pcd` VALUES ('2172', '常平', 'd', '2170');
INSERT INTO `pcd` VALUES ('2173', '塘厦', 'd', '2170');
INSERT INTO `pcd` VALUES ('2176', '其他', 'd', '2170');
INSERT INTO `pcd` VALUES ('2177', '中山', 'c', '2147');
INSERT INTO `pcd` VALUES ('2178', '中山', 'd', '2177');
INSERT INTO `pcd` VALUES ('2179', '潮州', 'c', '2147');
INSERT INTO `pcd` VALUES ('2180', '湘桥区', 'd', '2179');
INSERT INTO `pcd` VALUES ('2181', '潮安县', 'd', '2179');
INSERT INTO `pcd` VALUES ('2182', '饶平县', 'd', '2179');
INSERT INTO `pcd` VALUES ('2183', '其他', 'd', '2179');
INSERT INTO `pcd` VALUES ('2184', '揭阳', 'c', '2147');
INSERT INTO `pcd` VALUES ('2185', '榕城区', 'd', '2184');
INSERT INTO `pcd` VALUES ('2186', '揭东县', 'd', '2184');
INSERT INTO `pcd` VALUES ('2187', '揭西县', 'd', '2184');
INSERT INTO `pcd` VALUES ('2188', '惠来县', 'd', '2184');
INSERT INTO `pcd` VALUES ('2189', '普宁市', 'd', '2184');
INSERT INTO `pcd` VALUES ('2190', '其他', 'd', '2184');
INSERT INTO `pcd` VALUES ('2191', '云浮', 'c', '2147');
INSERT INTO `pcd` VALUES ('2192', '云城区', 'd', '2191');
INSERT INTO `pcd` VALUES ('2193', '新兴县', 'd', '2191');
INSERT INTO `pcd` VALUES ('2194', '郁南县', 'd', '2191');
INSERT INTO `pcd` VALUES ('2195', '云安县', 'd', '2191');
INSERT INTO `pcd` VALUES ('2196', '罗定市', 'd', '2191');
INSERT INTO `pcd` VALUES ('2197', '其他', 'd', '2191');
INSERT INTO `pcd` VALUES ('2198', '珠海', 'c', '2147');
INSERT INTO `pcd` VALUES ('2199', '香洲区', 'd', '2198');
INSERT INTO `pcd` VALUES ('2200', '斗门区', 'd', '2198');
INSERT INTO `pcd` VALUES ('2201', '金湾区', 'd', '2198');
INSERT INTO `pcd` VALUES ('2202', '其他', 'd', '2198');
INSERT INTO `pcd` VALUES ('2203', '汕头', 'c', '2147');
INSERT INTO `pcd` VALUES ('2204', '金平区', 'd', '2203');
INSERT INTO `pcd` VALUES ('2205', '濠江区', 'd', '2203');
INSERT INTO `pcd` VALUES ('2206', '龙湖区', 'd', '2203');
INSERT INTO `pcd` VALUES ('2207', '潮阳区', 'd', '2203');
INSERT INTO `pcd` VALUES ('2208', '潮南区', 'd', '2203');
INSERT INTO `pcd` VALUES ('2209', '澄海区', 'd', '2203');
INSERT INTO `pcd` VALUES ('2210', '南澳县', 'd', '2203');
INSERT INTO `pcd` VALUES ('2211', '其他', 'd', '2203');
INSERT INTO `pcd` VALUES ('2212', '韶关', 'c', '2147');
INSERT INTO `pcd` VALUES ('2213', '浈江区', 'd', '2212');
INSERT INTO `pcd` VALUES ('2214', '武江区', 'd', '2212');
INSERT INTO `pcd` VALUES ('2215', '曲江区', 'd', '2212');
INSERT INTO `pcd` VALUES ('2216', '乐昌市', 'd', '2212');
INSERT INTO `pcd` VALUES ('2217', '南雄市', 'd', '2212');
INSERT INTO `pcd` VALUES ('2218', '始兴县', 'd', '2212');
INSERT INTO `pcd` VALUES ('2219', '仁化县', 'd', '2212');
INSERT INTO `pcd` VALUES ('2220', '翁源县', 'd', '2212');
INSERT INTO `pcd` VALUES ('2221', '新丰县', 'd', '2212');
INSERT INTO `pcd` VALUES ('2222', '乳源瑶族自治县', 'd', '2212');
INSERT INTO `pcd` VALUES ('2223', '其他', 'd', '2212');
INSERT INTO `pcd` VALUES ('2224', '佛山', 'c', '2147');
INSERT INTO `pcd` VALUES ('2225', '禅城区', 'd', '2224');
INSERT INTO `pcd` VALUES ('2226', '南海区', 'd', '2224');
INSERT INTO `pcd` VALUES ('2227', '顺德区', 'd', '2224');
INSERT INTO `pcd` VALUES ('2228', '三水区', 'd', '2224');
INSERT INTO `pcd` VALUES ('2229', '高明区', 'd', '2224');
INSERT INTO `pcd` VALUES ('2230', '其他', 'd', '2224');
INSERT INTO `pcd` VALUES ('2231', '江门', 'c', '2147');
INSERT INTO `pcd` VALUES ('2232', '蓬江区', 'd', '2231');
INSERT INTO `pcd` VALUES ('2233', '江海区', 'd', '2231');
INSERT INTO `pcd` VALUES ('2234', '新会区', 'd', '2231');
INSERT INTO `pcd` VALUES ('2235', '恩平市', 'd', '2231');
INSERT INTO `pcd` VALUES ('2236', '台山市', 'd', '2231');
INSERT INTO `pcd` VALUES ('2237', '开平市', 'd', '2231');
INSERT INTO `pcd` VALUES ('2238', '鹤山市', 'd', '2231');
INSERT INTO `pcd` VALUES ('2239', '其他', 'd', '2231');
INSERT INTO `pcd` VALUES ('2240', '湛江', 'c', '2147');
INSERT INTO `pcd` VALUES ('2241', '赤坎区', 'd', '2240');
INSERT INTO `pcd` VALUES ('2242', '霞山区', 'd', '2240');
INSERT INTO `pcd` VALUES ('2243', '坡头区', 'd', '2240');
INSERT INTO `pcd` VALUES ('2244', '麻章区', 'd', '2240');
INSERT INTO `pcd` VALUES ('2245', '吴川市', 'd', '2240');
INSERT INTO `pcd` VALUES ('2246', '廉江市', 'd', '2240');
INSERT INTO `pcd` VALUES ('2247', '雷州市', 'd', '2240');
INSERT INTO `pcd` VALUES ('2248', '遂溪县', 'd', '2240');
INSERT INTO `pcd` VALUES ('2249', '徐闻县', 'd', '2240');
INSERT INTO `pcd` VALUES ('2250', '其他', 'd', '2240');
INSERT INTO `pcd` VALUES ('2251', '茂名', 'c', '2147');
INSERT INTO `pcd` VALUES ('2252', '茂南区', 'd', '2251');
INSERT INTO `pcd` VALUES ('2253', '茂港区', 'd', '2251');
INSERT INTO `pcd` VALUES ('2254', '化州市', 'd', '2251');
INSERT INTO `pcd` VALUES ('2255', '信宜市', 'd', '2251');
INSERT INTO `pcd` VALUES ('2256', '高州市', 'd', '2251');
INSERT INTO `pcd` VALUES ('2257', '电白县', 'd', '2251');
INSERT INTO `pcd` VALUES ('2258', '其他', 'd', '2251');
INSERT INTO `pcd` VALUES ('2259', '肇庆', 'c', '2147');
INSERT INTO `pcd` VALUES ('2260', '端州区', 'd', '2259');
INSERT INTO `pcd` VALUES ('2261', '鼎湖区', 'd', '2259');
INSERT INTO `pcd` VALUES ('2262', '高要市', 'd', '2259');
INSERT INTO `pcd` VALUES ('2263', '四会市', 'd', '2259');
INSERT INTO `pcd` VALUES ('2264', '广宁县', 'd', '2259');
INSERT INTO `pcd` VALUES ('2265', '怀集县', 'd', '2259');
INSERT INTO `pcd` VALUES ('2266', '封开县', 'd', '2259');
INSERT INTO `pcd` VALUES ('2267', '德庆县', 'd', '2259');
INSERT INTO `pcd` VALUES ('2268', '其他', 'd', '2259');
INSERT INTO `pcd` VALUES ('2269', '惠州', 'c', '2147');
INSERT INTO `pcd` VALUES ('2270', '惠城区', 'd', '2269');
INSERT INTO `pcd` VALUES ('2271', '惠阳区', 'd', '2269');
INSERT INTO `pcd` VALUES ('2272', '博罗县', 'd', '2269');
INSERT INTO `pcd` VALUES ('2273', '惠东县', 'd', '2269');
INSERT INTO `pcd` VALUES ('2274', '龙门县', 'd', '2269');
INSERT INTO `pcd` VALUES ('2275', '其他', 'd', '2269');
INSERT INTO `pcd` VALUES ('2276', '梅州', 'c', '2147');
INSERT INTO `pcd` VALUES ('2277', '梅江区', 'd', '2276');
INSERT INTO `pcd` VALUES ('2278', '兴宁市', 'd', '2276');
INSERT INTO `pcd` VALUES ('2279', '梅县', 'd', '2276');
INSERT INTO `pcd` VALUES ('2280', '大埔县', 'd', '2276');
INSERT INTO `pcd` VALUES ('2281', '丰顺县', 'd', '2276');
INSERT INTO `pcd` VALUES ('2282', '五华县', 'd', '2276');
INSERT INTO `pcd` VALUES ('2283', '平远县', 'd', '2276');
INSERT INTO `pcd` VALUES ('2284', '蕉岭县', 'd', '2276');
INSERT INTO `pcd` VALUES ('2285', '其他', 'd', '2276');
INSERT INTO `pcd` VALUES ('2286', '汕尾', 'c', '2147');
INSERT INTO `pcd` VALUES ('2287', '城区', 'd', '2286');
INSERT INTO `pcd` VALUES ('2288', '陆丰市', 'd', '2286');
INSERT INTO `pcd` VALUES ('2289', '海丰县', 'd', '2286');
INSERT INTO `pcd` VALUES ('2290', '陆河县', 'd', '2286');
INSERT INTO `pcd` VALUES ('2291', '其他', 'd', '2286');
INSERT INTO `pcd` VALUES ('2292', '河源', 'c', '2147');
INSERT INTO `pcd` VALUES ('2293', '源城区', 'd', '2292');
INSERT INTO `pcd` VALUES ('2294', '紫金县', 'd', '2292');
INSERT INTO `pcd` VALUES ('2295', '龙川县', 'd', '2292');
INSERT INTO `pcd` VALUES ('2296', '连平县', 'd', '2292');
INSERT INTO `pcd` VALUES ('2297', '和平县', 'd', '2292');
INSERT INTO `pcd` VALUES ('2298', '东源县', 'd', '2292');
INSERT INTO `pcd` VALUES ('2299', '其他', 'd', '2292');
INSERT INTO `pcd` VALUES ('2300', '阳江', 'c', '2147');
INSERT INTO `pcd` VALUES ('2301', '江城区', 'd', '2300');
INSERT INTO `pcd` VALUES ('2302', '阳春市', 'd', '2300');
INSERT INTO `pcd` VALUES ('2303', '阳西县', 'd', '2300');
INSERT INTO `pcd` VALUES ('2304', '阳东县', 'd', '2300');
INSERT INTO `pcd` VALUES ('2305', '其他', 'd', '2300');
INSERT INTO `pcd` VALUES ('2306', '清远', 'c', '2147');
INSERT INTO `pcd` VALUES ('2307', '清城区', 'd', '2306');
INSERT INTO `pcd` VALUES ('2308', '英德市', 'd', '2306');
INSERT INTO `pcd` VALUES ('2309', '连州市', 'd', '2306');
INSERT INTO `pcd` VALUES ('2310', '佛冈县', 'd', '2306');
INSERT INTO `pcd` VALUES ('2311', '阳山县', 'd', '2306');
INSERT INTO `pcd` VALUES ('2312', '清新县', 'd', '2306');
INSERT INTO `pcd` VALUES ('2313', '连山壮族瑶族自治县', 'd', '2306');
INSERT INTO `pcd` VALUES ('2314', '连南瑶族自治县', 'd', '2306');
INSERT INTO `pcd` VALUES ('2315', '其他', 'd', '2306');
INSERT INTO `pcd` VALUES ('2316', '广西', 'p', null);
INSERT INTO `pcd` VALUES ('2317', '南宁', 'c', '2316');
INSERT INTO `pcd` VALUES ('2318', '青秀区', 'd', '2317');
INSERT INTO `pcd` VALUES ('2319', '兴宁区', 'd', '2317');
INSERT INTO `pcd` VALUES ('2320', '西乡塘区', 'd', '2317');
INSERT INTO `pcd` VALUES ('2321', '良庆区', 'd', '2317');
INSERT INTO `pcd` VALUES ('2322', '江南区', 'd', '2317');
INSERT INTO `pcd` VALUES ('2323', '邕宁区', 'd', '2317');
INSERT INTO `pcd` VALUES ('2324', '武鸣县', 'd', '2317');
INSERT INTO `pcd` VALUES ('2325', '隆安县', 'd', '2317');
INSERT INTO `pcd` VALUES ('2326', '马山县', 'd', '2317');
INSERT INTO `pcd` VALUES ('2327', '上林县', 'd', '2317');
INSERT INTO `pcd` VALUES ('2328', '宾阳县', 'd', '2317');
INSERT INTO `pcd` VALUES ('2329', '横县', 'd', '2317');
INSERT INTO `pcd` VALUES ('2330', '其他', 'd', '2317');
INSERT INTO `pcd` VALUES ('2331', '柳州', 'c', '2316');
INSERT INTO `pcd` VALUES ('2332', '城中区', 'd', '2331');
INSERT INTO `pcd` VALUES ('2333', '鱼峰区', 'd', '2331');
INSERT INTO `pcd` VALUES ('2334', '柳北区', 'd', '2331');
INSERT INTO `pcd` VALUES ('2335', '柳南区', 'd', '2331');
INSERT INTO `pcd` VALUES ('2336', '柳江县', 'd', '2331');
INSERT INTO `pcd` VALUES ('2337', '柳城县', 'd', '2331');
INSERT INTO `pcd` VALUES ('2338', '鹿寨县', 'd', '2331');
INSERT INTO `pcd` VALUES ('2339', '融安县', 'd', '2331');
INSERT INTO `pcd` VALUES ('2340', '融水苗族自治县', 'd', '2331');
INSERT INTO `pcd` VALUES ('2341', '三江侗族自治县', 'd', '2331');
INSERT INTO `pcd` VALUES ('2342', '其他', 'd', '2331');
INSERT INTO `pcd` VALUES ('2343', '桂林', 'c', '2316');
INSERT INTO `pcd` VALUES ('2344', '象山区', 'd', '2343');
INSERT INTO `pcd` VALUES ('2345', '秀峰区', 'd', '2343');
INSERT INTO `pcd` VALUES ('2346', '叠彩区', 'd', '2343');
INSERT INTO `pcd` VALUES ('2347', '七星区', 'd', '2343');
INSERT INTO `pcd` VALUES ('2348', '雁山区', 'd', '2343');
INSERT INTO `pcd` VALUES ('2349', '阳朔县', 'd', '2343');
INSERT INTO `pcd` VALUES ('2350', '临桂县', 'd', '2343');
INSERT INTO `pcd` VALUES ('2351', '灵川县', 'd', '2343');
INSERT INTO `pcd` VALUES ('2352', '全州县', 'd', '2343');
INSERT INTO `pcd` VALUES ('2353', '平乐县', 'd', '2343');
INSERT INTO `pcd` VALUES ('2354', '兴安县', 'd', '2343');
INSERT INTO `pcd` VALUES ('2355', '灌阳县', 'd', '2343');
INSERT INTO `pcd` VALUES ('2356', '荔浦县', 'd', '2343');
INSERT INTO `pcd` VALUES ('2357', '资源县', 'd', '2343');
INSERT INTO `pcd` VALUES ('2358', '永福县', 'd', '2343');
INSERT INTO `pcd` VALUES ('2359', '龙胜各族自治县', 'd', '2343');
INSERT INTO `pcd` VALUES ('2360', '恭城瑶族自治县', 'd', '2343');
INSERT INTO `pcd` VALUES ('2361', '其他', 'd', '2343');
INSERT INTO `pcd` VALUES ('2362', '梧州', 'c', '2316');
INSERT INTO `pcd` VALUES ('2363', '万秀区', 'd', '2362');
INSERT INTO `pcd` VALUES ('2364', '蝶山区', 'd', '2362');
INSERT INTO `pcd` VALUES ('2365', '长洲区', 'd', '2362');
INSERT INTO `pcd` VALUES ('2366', '岑溪市', 'd', '2362');
INSERT INTO `pcd` VALUES ('2367', '苍梧县', 'd', '2362');
INSERT INTO `pcd` VALUES ('2368', '藤县', 'd', '2362');
INSERT INTO `pcd` VALUES ('2369', '蒙山县', 'd', '2362');
INSERT INTO `pcd` VALUES ('2370', '其他', 'd', '2362');
INSERT INTO `pcd` VALUES ('2371', '北海', 'c', '2316');
INSERT INTO `pcd` VALUES ('2372', '海城区', 'd', '2371');
INSERT INTO `pcd` VALUES ('2373', '银海区', 'd', '2371');
INSERT INTO `pcd` VALUES ('2374', '铁山港区', 'd', '2371');
INSERT INTO `pcd` VALUES ('2375', '合浦县', 'd', '2371');
INSERT INTO `pcd` VALUES ('2376', '其他', 'd', '2371');
INSERT INTO `pcd` VALUES ('2377', '防城港', 'c', '2316');
INSERT INTO `pcd` VALUES ('2378', '港口区', 'd', '2377');
INSERT INTO `pcd` VALUES ('2379', '防城区', 'd', '2377');
INSERT INTO `pcd` VALUES ('2380', '东兴市', 'd', '2377');
INSERT INTO `pcd` VALUES ('2381', '上思县', 'd', '2377');
INSERT INTO `pcd` VALUES ('2382', '其他', 'd', '2377');
INSERT INTO `pcd` VALUES ('2383', '钦州', 'c', '2316');
INSERT INTO `pcd` VALUES ('2384', '钦南区', 'd', '2383');
INSERT INTO `pcd` VALUES ('2385', '钦北区', 'd', '2383');
INSERT INTO `pcd` VALUES ('2386', '灵山县', 'd', '2383');
INSERT INTO `pcd` VALUES ('2387', '浦北县', 'd', '2383');
INSERT INTO `pcd` VALUES ('2388', '其他', 'd', '2383');
INSERT INTO `pcd` VALUES ('2389', '贵港', 'c', '2316');
INSERT INTO `pcd` VALUES ('2390', '港北区', 'd', '2389');
INSERT INTO `pcd` VALUES ('2391', '港南区', 'd', '2389');
INSERT INTO `pcd` VALUES ('2392', '覃塘区', 'd', '2389');
INSERT INTO `pcd` VALUES ('2393', '桂平市', 'd', '2389');
INSERT INTO `pcd` VALUES ('2394', '平南县', 'd', '2389');
INSERT INTO `pcd` VALUES ('2395', '其他', 'd', '2389');
INSERT INTO `pcd` VALUES ('2396', '玉林', 'c', '2316');
INSERT INTO `pcd` VALUES ('2397', '玉州区', 'd', '2396');
INSERT INTO `pcd` VALUES ('2398', '北流市', 'd', '2396');
INSERT INTO `pcd` VALUES ('2399', '容县', 'd', '2396');
INSERT INTO `pcd` VALUES ('2400', '陆川县', 'd', '2396');
INSERT INTO `pcd` VALUES ('2401', '博白县', 'd', '2396');
INSERT INTO `pcd` VALUES ('2402', '兴业县', 'd', '2396');
INSERT INTO `pcd` VALUES ('2403', '其他', 'd', '2396');
INSERT INTO `pcd` VALUES ('2404', '百色', 'c', '2316');
INSERT INTO `pcd` VALUES ('2405', '右江区', 'd', '2404');
INSERT INTO `pcd` VALUES ('2406', '凌云县', 'd', '2404');
INSERT INTO `pcd` VALUES ('2407', '平果县', 'd', '2404');
INSERT INTO `pcd` VALUES ('2408', '西林县', 'd', '2404');
INSERT INTO `pcd` VALUES ('2409', '乐业县', 'd', '2404');
INSERT INTO `pcd` VALUES ('2410', '德保县', 'd', '2404');
INSERT INTO `pcd` VALUES ('2411', '田林县', 'd', '2404');
INSERT INTO `pcd` VALUES ('2412', '田阳县', 'd', '2404');
INSERT INTO `pcd` VALUES ('2413', '靖西县', 'd', '2404');
INSERT INTO `pcd` VALUES ('2414', '田东县', 'd', '2404');
INSERT INTO `pcd` VALUES ('2415', '那坡县', 'd', '2404');
INSERT INTO `pcd` VALUES ('2416', '隆林各族自治县', 'd', '2404');
INSERT INTO `pcd` VALUES ('2417', '其他', 'd', '2404');
INSERT INTO `pcd` VALUES ('2418', '贺州', 'c', '2316');
INSERT INTO `pcd` VALUES ('2419', '八步区', 'd', '2418');
INSERT INTO `pcd` VALUES ('2420', '钟山县', 'd', '2418');
INSERT INTO `pcd` VALUES ('2421', '昭平县', 'd', '2418');
INSERT INTO `pcd` VALUES ('2422', '富川瑶族自治县', 'd', '2418');
INSERT INTO `pcd` VALUES ('2423', '其他', 'd', '2418');
INSERT INTO `pcd` VALUES ('2424', '河池', 'c', '2316');
INSERT INTO `pcd` VALUES ('2425', '金城江区', 'd', '2424');
INSERT INTO `pcd` VALUES ('2426', '宜州市', 'd', '2424');
INSERT INTO `pcd` VALUES ('2427', '天峨县', 'd', '2424');
INSERT INTO `pcd` VALUES ('2428', '凤山县', 'd', '2424');
INSERT INTO `pcd` VALUES ('2429', '南丹县', 'd', '2424');
INSERT INTO `pcd` VALUES ('2430', '东兰县', 'd', '2424');
INSERT INTO `pcd` VALUES ('2431', '都安瑶族自治县', 'd', '2424');
INSERT INTO `pcd` VALUES ('2432', '罗城仫佬族自治县', 'd', '2424');
INSERT INTO `pcd` VALUES ('2433', '巴马瑶族自治县', 'd', '2424');
INSERT INTO `pcd` VALUES ('2434', '环江毛南族自治县', 'd', '2424');
INSERT INTO `pcd` VALUES ('2435', '大化瑶族自治县', 'd', '2424');
INSERT INTO `pcd` VALUES ('2436', '其他', 'd', '2424');
INSERT INTO `pcd` VALUES ('2437', '来宾', 'c', '2316');
INSERT INTO `pcd` VALUES ('2438', '兴宾区', 'd', '2437');
INSERT INTO `pcd` VALUES ('2439', '合山市', 'd', '2437');
INSERT INTO `pcd` VALUES ('2440', '象州县', 'd', '2437');
INSERT INTO `pcd` VALUES ('2441', '武宣县', 'd', '2437');
INSERT INTO `pcd` VALUES ('2442', '忻城县', 'd', '2437');
INSERT INTO `pcd` VALUES ('2443', '金秀瑶族自治县', 'd', '2437');
INSERT INTO `pcd` VALUES ('2444', '其他', 'd', '2437');
INSERT INTO `pcd` VALUES ('2445', '崇左', 'c', '2316');
INSERT INTO `pcd` VALUES ('2446', '江州区', 'd', '2445');
INSERT INTO `pcd` VALUES ('2447', '凭祥市', 'd', '2445');
INSERT INTO `pcd` VALUES ('2448', '宁明县', 'd', '2445');
INSERT INTO `pcd` VALUES ('2449', '扶绥县', 'd', '2445');
INSERT INTO `pcd` VALUES ('2450', '龙州县', 'd', '2445');
INSERT INTO `pcd` VALUES ('2451', '大新县', 'd', '2445');
INSERT INTO `pcd` VALUES ('2452', '天等县', 'd', '2445');
INSERT INTO `pcd` VALUES ('2453', '其他', 'd', '2445');
INSERT INTO `pcd` VALUES ('2454', '其他', 'c', '2316');
INSERT INTO `pcd` VALUES ('2455', '其他', 'd', '2454');
INSERT INTO `pcd` VALUES ('2456', '海南', 'p', null);
INSERT INTO `pcd` VALUES ('2457', '海口', 'c', '2456');
INSERT INTO `pcd` VALUES ('2458', '龙华区', 'd', '2457');
INSERT INTO `pcd` VALUES ('2459', '秀英区', 'd', '2457');
INSERT INTO `pcd` VALUES ('2460', '琼山区', 'd', '2457');
INSERT INTO `pcd` VALUES ('2461', '美兰区', 'd', '2457');
INSERT INTO `pcd` VALUES ('2462', '其他', 'd', '2457');
INSERT INTO `pcd` VALUES ('2463', '三亚', 'c', '2456');
INSERT INTO `pcd` VALUES ('2464', '三亚市', 'd', '2463');
INSERT INTO `pcd` VALUES ('2465', '其他', 'd', '2463');
INSERT INTO `pcd` VALUES ('2466', '五指山', 'c', '2456');
INSERT INTO `pcd` VALUES ('2467', '五指山', 'd', '2466');
INSERT INTO `pcd` VALUES ('2468', '琼海', 'c', '2456');
INSERT INTO `pcd` VALUES ('2469', '琼海', 'd', '2468');
INSERT INTO `pcd` VALUES ('2470', '儋州', 'c', '2456');
INSERT INTO `pcd` VALUES ('2471', '儋州', 'd', '2470');
INSERT INTO `pcd` VALUES ('2472', '文昌', 'c', '2456');
INSERT INTO `pcd` VALUES ('2473', '文昌', 'd', '2472');
INSERT INTO `pcd` VALUES ('2474', '万宁', 'c', '2456');
INSERT INTO `pcd` VALUES ('2475', '万宁', 'd', '2474');
INSERT INTO `pcd` VALUES ('2476', '东方', 'c', '2456');
INSERT INTO `pcd` VALUES ('2477', '东方', 'd', '2476');
INSERT INTO `pcd` VALUES ('2478', '澄迈县', 'c', '2456');
INSERT INTO `pcd` VALUES ('2479', '澄迈县', 'd', '2478');
INSERT INTO `pcd` VALUES ('2480', '定安县', 'c', '2456');
INSERT INTO `pcd` VALUES ('2481', '定安县', 'd', '2480');
INSERT INTO `pcd` VALUES ('2482', '屯昌县', 'c', '2456');
INSERT INTO `pcd` VALUES ('2483', '屯昌县', 'd', '2482');
INSERT INTO `pcd` VALUES ('2484', '临高县', 'c', '2456');
INSERT INTO `pcd` VALUES ('2485', '临高县', 'd', '2484');
INSERT INTO `pcd` VALUES ('2486', '白沙黎族自治县', 'c', '2456');
INSERT INTO `pcd` VALUES ('2487', '白沙黎族自治县', 'd', '2486');
INSERT INTO `pcd` VALUES ('2488', '昌江黎族自治县', 'c', '2456');
INSERT INTO `pcd` VALUES ('2489', '昌江黎族自治县', 'd', '2488');
INSERT INTO `pcd` VALUES ('2490', '乐东黎族自治县', 'c', '2456');
INSERT INTO `pcd` VALUES ('2491', '乐东黎族自治县', 'd', '2490');
INSERT INTO `pcd` VALUES ('2492', '陵水黎族自治县', 'c', '2456');
INSERT INTO `pcd` VALUES ('2493', '陵水黎族自治县', 'd', '2492');
INSERT INTO `pcd` VALUES ('2494', '保亭黎族苗族自治县', 'c', '2456');
INSERT INTO `pcd` VALUES ('2495', '保亭黎族苗族自治县', 'd', '2494');
INSERT INTO `pcd` VALUES ('2496', '琼中黎族苗族自治县', 'c', '2456');
INSERT INTO `pcd` VALUES ('2497', '琼中黎族苗族自治县', 'd', '2496');
INSERT INTO `pcd` VALUES ('2498', '其他', 'c', '2456');
INSERT INTO `pcd` VALUES ('2499', '其他', 'd', '2498');
INSERT INTO `pcd` VALUES ('2500', '重庆', 'p', null);
INSERT INTO `pcd` VALUES ('2501', '重庆', 'c', '2500');
INSERT INTO `pcd` VALUES ('2502', '渝中区', 'd', '2501');
INSERT INTO `pcd` VALUES ('2503', '大渡口区', 'd', '2501');
INSERT INTO `pcd` VALUES ('2504', '江北区', 'd', '2501');
INSERT INTO `pcd` VALUES ('2505', '南岸区', 'd', '2501');
INSERT INTO `pcd` VALUES ('2506', '北碚区', 'd', '2501');
INSERT INTO `pcd` VALUES ('2507', '渝北区', 'd', '2501');
INSERT INTO `pcd` VALUES ('2508', '巴南区', 'd', '2501');
INSERT INTO `pcd` VALUES ('2509', '长寿区', 'd', '2501');
INSERT INTO `pcd` VALUES ('2510', '双桥区', 'd', '2501');
INSERT INTO `pcd` VALUES ('2511', '沙坪坝区', 'd', '2501');
INSERT INTO `pcd` VALUES ('2512', '万盛区', 'd', '2501');
INSERT INTO `pcd` VALUES ('2513', '万州区', 'd', '2501');
INSERT INTO `pcd` VALUES ('2514', '涪陵区', 'd', '2501');
INSERT INTO `pcd` VALUES ('2515', '黔江区', 'd', '2501');
INSERT INTO `pcd` VALUES ('2516', '永川区', 'd', '2501');
INSERT INTO `pcd` VALUES ('2517', '合川区', 'd', '2501');
INSERT INTO `pcd` VALUES ('2518', '江津区', 'd', '2501');
INSERT INTO `pcd` VALUES ('2519', '九龙坡区', 'd', '2501');
INSERT INTO `pcd` VALUES ('2520', '南川区', 'd', '2501');
INSERT INTO `pcd` VALUES ('2521', '綦江县', 'd', '2501');
INSERT INTO `pcd` VALUES ('2522', '潼南县', 'd', '2501');
INSERT INTO `pcd` VALUES ('2523', '荣昌县', 'd', '2501');
INSERT INTO `pcd` VALUES ('2524', '璧山县', 'd', '2501');
INSERT INTO `pcd` VALUES ('2525', '大足县', 'd', '2501');
INSERT INTO `pcd` VALUES ('2526', '铜梁县', 'd', '2501');
INSERT INTO `pcd` VALUES ('2527', '梁平县', 'd', '2501');
INSERT INTO `pcd` VALUES ('2528', '开县', 'd', '2501');
INSERT INTO `pcd` VALUES ('2529', '忠县', 'd', '2501');
INSERT INTO `pcd` VALUES ('2530', '城口县', 'd', '2501');
INSERT INTO `pcd` VALUES ('2531', '垫江县', 'd', '2501');
INSERT INTO `pcd` VALUES ('2532', '武隆县', 'd', '2501');
INSERT INTO `pcd` VALUES ('2533', '丰都县', 'd', '2501');
INSERT INTO `pcd` VALUES ('2534', '奉节县', 'd', '2501');
INSERT INTO `pcd` VALUES ('2535', '云阳县', 'd', '2501');
INSERT INTO `pcd` VALUES ('2536', '巫溪县', 'd', '2501');
INSERT INTO `pcd` VALUES ('2537', '巫山县', 'd', '2501');
INSERT INTO `pcd` VALUES ('2538', '石柱土家族自治县', 'd', '2501');
INSERT INTO `pcd` VALUES ('2539', '秀山土家族苗族自治县', 'd', '2501');
INSERT INTO `pcd` VALUES ('2540', '酉阳土家族苗族自治县', 'd', '2501');
INSERT INTO `pcd` VALUES ('2541', '彭水苗族土家族自治县', 'd', '2501');
INSERT INTO `pcd` VALUES ('2542', '其他', 'd', '2501');
INSERT INTO `pcd` VALUES ('2543', '四川', 'p', null);
INSERT INTO `pcd` VALUES ('2544', '成都', 'c', '2543');
INSERT INTO `pcd` VALUES ('2545', '青羊区', 'd', '2544');
INSERT INTO `pcd` VALUES ('2546', '锦江区', 'd', '2544');
INSERT INTO `pcd` VALUES ('2547', '金牛区', 'd', '2544');
INSERT INTO `pcd` VALUES ('2548', '武侯区', 'd', '2544');
INSERT INTO `pcd` VALUES ('2549', '成华区', 'd', '2544');
INSERT INTO `pcd` VALUES ('2550', '龙泉驿区', 'd', '2544');
INSERT INTO `pcd` VALUES ('2551', '青白江区', 'd', '2544');
INSERT INTO `pcd` VALUES ('2552', '新都区', 'd', '2544');
INSERT INTO `pcd` VALUES ('2553', '温江区', 'd', '2544');
INSERT INTO `pcd` VALUES ('2554', '都江堰市', 'd', '2544');
INSERT INTO `pcd` VALUES ('2555', '彭州市', 'd', '2544');
INSERT INTO `pcd` VALUES ('2556', '邛崃市', 'd', '2544');
INSERT INTO `pcd` VALUES ('2557', '崇州市', 'd', '2544');
INSERT INTO `pcd` VALUES ('2558', '金堂县', 'd', '2544');
INSERT INTO `pcd` VALUES ('2559', '郫县', 'd', '2544');
INSERT INTO `pcd` VALUES ('2560', '新津县', 'd', '2544');
INSERT INTO `pcd` VALUES ('2561', '双流县', 'd', '2544');
INSERT INTO `pcd` VALUES ('2562', '蒲江县', 'd', '2544');
INSERT INTO `pcd` VALUES ('2563', '大邑县', 'd', '2544');
INSERT INTO `pcd` VALUES ('2564', '其他', 'd', '2544');
INSERT INTO `pcd` VALUES ('2565', '自贡', 'c', '2543');
INSERT INTO `pcd` VALUES ('2566', '大安区', 'd', '2565');
INSERT INTO `pcd` VALUES ('2567', '自流井区', 'd', '2565');
INSERT INTO `pcd` VALUES ('2568', '贡井区', 'd', '2565');
INSERT INTO `pcd` VALUES ('2569', '沿滩区', 'd', '2565');
INSERT INTO `pcd` VALUES ('2570', '荣县', 'd', '2565');
INSERT INTO `pcd` VALUES ('2571', '富顺县', 'd', '2565');
INSERT INTO `pcd` VALUES ('2572', '其他', 'd', '2565');
INSERT INTO `pcd` VALUES ('2573', '攀枝花', 'c', '2543');
INSERT INTO `pcd` VALUES ('2574', '仁和区', 'd', '2573');
INSERT INTO `pcd` VALUES ('2575', '米易县', 'd', '2573');
INSERT INTO `pcd` VALUES ('2576', '盐边县', 'd', '2573');
INSERT INTO `pcd` VALUES ('2577', '东区', 'd', '2573');
INSERT INTO `pcd` VALUES ('2578', '西区', 'd', '2573');
INSERT INTO `pcd` VALUES ('2579', '其他', 'd', '2573');
INSERT INTO `pcd` VALUES ('2580', '泸州', 'c', '2543');
INSERT INTO `pcd` VALUES ('2581', '江阳区', 'd', '2580');
INSERT INTO `pcd` VALUES ('2582', '纳溪区', 'd', '2580');
INSERT INTO `pcd` VALUES ('2583', '龙马潭区', 'd', '2580');
INSERT INTO `pcd` VALUES ('2584', '泸县', 'd', '2580');
INSERT INTO `pcd` VALUES ('2585', '合江县', 'd', '2580');
INSERT INTO `pcd` VALUES ('2586', '叙永县', 'd', '2580');
INSERT INTO `pcd` VALUES ('2587', '古蔺县', 'd', '2580');
INSERT INTO `pcd` VALUES ('2588', '其他', 'd', '2580');
INSERT INTO `pcd` VALUES ('2589', '德阳', 'c', '2543');
INSERT INTO `pcd` VALUES ('2590', '旌阳区', 'd', '2589');
INSERT INTO `pcd` VALUES ('2591', '广汉市', 'd', '2589');
INSERT INTO `pcd` VALUES ('2592', '什邡市', 'd', '2589');
INSERT INTO `pcd` VALUES ('2593', '绵竹市', 'd', '2589');
INSERT INTO `pcd` VALUES ('2594', '罗江县', 'd', '2589');
INSERT INTO `pcd` VALUES ('2595', '中江县', 'd', '2589');
INSERT INTO `pcd` VALUES ('2596', '其他', 'd', '2589');
INSERT INTO `pcd` VALUES ('2597', '绵阳', 'c', '2543');
INSERT INTO `pcd` VALUES ('2598', '涪城区', 'd', '2597');
INSERT INTO `pcd` VALUES ('2599', '游仙区', 'd', '2597');
INSERT INTO `pcd` VALUES ('2600', '江油市', 'd', '2597');
INSERT INTO `pcd` VALUES ('2601', '盐亭县', 'd', '2597');
INSERT INTO `pcd` VALUES ('2602', '三台县', 'd', '2597');
INSERT INTO `pcd` VALUES ('2603', '平武县', 'd', '2597');
INSERT INTO `pcd` VALUES ('2604', '安县', 'd', '2597');
INSERT INTO `pcd` VALUES ('2605', '梓潼县', 'd', '2597');
INSERT INTO `pcd` VALUES ('2606', '北川羌族自治县', 'd', '2597');
INSERT INTO `pcd` VALUES ('2607', '其他', 'd', '2597');
INSERT INTO `pcd` VALUES ('2608', '广元', 'c', '2543');
INSERT INTO `pcd` VALUES ('2609', '元坝区', 'd', '2608');
INSERT INTO `pcd` VALUES ('2610', '朝天区', 'd', '2608');
INSERT INTO `pcd` VALUES ('2611', '青川县', 'd', '2608');
INSERT INTO `pcd` VALUES ('2612', '旺苍县', 'd', '2608');
INSERT INTO `pcd` VALUES ('2613', '剑阁县', 'd', '2608');
INSERT INTO `pcd` VALUES ('2614', '苍溪县', 'd', '2608');
INSERT INTO `pcd` VALUES ('2615', '市中区', 'd', '2608');
INSERT INTO `pcd` VALUES ('2616', '其他', 'd', '2608');
INSERT INTO `pcd` VALUES ('2617', '遂宁', 'c', '2543');
INSERT INTO `pcd` VALUES ('2618', '船山区', 'd', '2617');
INSERT INTO `pcd` VALUES ('2619', '安居区', 'd', '2617');
INSERT INTO `pcd` VALUES ('2620', '射洪县', 'd', '2617');
INSERT INTO `pcd` VALUES ('2621', '蓬溪县', 'd', '2617');
INSERT INTO `pcd` VALUES ('2622', '大英县', 'd', '2617');
INSERT INTO `pcd` VALUES ('2623', '其他', 'd', '2617');
INSERT INTO `pcd` VALUES ('2624', '内江', 'c', '2543');
INSERT INTO `pcd` VALUES ('2625', '市中区', 'd', '2624');
INSERT INTO `pcd` VALUES ('2626', '东兴区', 'd', '2624');
INSERT INTO `pcd` VALUES ('2627', '资中县', 'd', '2624');
INSERT INTO `pcd` VALUES ('2628', '隆昌县', 'd', '2624');
INSERT INTO `pcd` VALUES ('2629', '威远县', 'd', '2624');
INSERT INTO `pcd` VALUES ('2630', '其他', 'd', '2624');
INSERT INTO `pcd` VALUES ('2631', '乐山', 'c', '2543');
INSERT INTO `pcd` VALUES ('2632', '市中区', 'd', '2631');
INSERT INTO `pcd` VALUES ('2633', '五通桥区', 'd', '2631');
INSERT INTO `pcd` VALUES ('2634', '沙湾区', 'd', '2631');
INSERT INTO `pcd` VALUES ('2635', '金口河区', 'd', '2631');
INSERT INTO `pcd` VALUES ('2636', '峨眉山市', 'd', '2631');
INSERT INTO `pcd` VALUES ('2637', '夹江县', 'd', '2631');
INSERT INTO `pcd` VALUES ('2638', '井研县', 'd', '2631');
INSERT INTO `pcd` VALUES ('2639', '犍为县', 'd', '2631');
INSERT INTO `pcd` VALUES ('2640', '沐川县', 'd', '2631');
INSERT INTO `pcd` VALUES ('2641', '马边彝族自治县', 'd', '2631');
INSERT INTO `pcd` VALUES ('2642', '峨边彝族自治县', 'd', '2631');
INSERT INTO `pcd` VALUES ('2643', '其他', 'd', '2631');
INSERT INTO `pcd` VALUES ('2644', '南充', 'c', '2543');
INSERT INTO `pcd` VALUES ('2645', '顺庆区', 'd', '2644');
INSERT INTO `pcd` VALUES ('2646', '高坪区', 'd', '2644');
INSERT INTO `pcd` VALUES ('2647', '嘉陵区', 'd', '2644');
INSERT INTO `pcd` VALUES ('2648', '阆中市', 'd', '2644');
INSERT INTO `pcd` VALUES ('2649', '营山县', 'd', '2644');
INSERT INTO `pcd` VALUES ('2650', '蓬安县', 'd', '2644');
INSERT INTO `pcd` VALUES ('2651', '仪陇县', 'd', '2644');
INSERT INTO `pcd` VALUES ('2652', '南部县', 'd', '2644');
INSERT INTO `pcd` VALUES ('2653', '西充县', 'd', '2644');
INSERT INTO `pcd` VALUES ('2654', '其他', 'd', '2644');
INSERT INTO `pcd` VALUES ('2655', '眉山', 'c', '2543');
INSERT INTO `pcd` VALUES ('2656', '东坡区', 'd', '2655');
INSERT INTO `pcd` VALUES ('2657', '仁寿县', 'd', '2655');
INSERT INTO `pcd` VALUES ('2658', '彭山县', 'd', '2655');
INSERT INTO `pcd` VALUES ('2659', '洪雅县', 'd', '2655');
INSERT INTO `pcd` VALUES ('2660', '丹棱县', 'd', '2655');
INSERT INTO `pcd` VALUES ('2661', '青神县', 'd', '2655');
INSERT INTO `pcd` VALUES ('2662', '其他', 'd', '2655');
INSERT INTO `pcd` VALUES ('2663', '宜宾', 'c', '2543');
INSERT INTO `pcd` VALUES ('2664', '翠屏区', 'd', '2663');
INSERT INTO `pcd` VALUES ('2665', '宜宾县', 'd', '2663');
INSERT INTO `pcd` VALUES ('2666', '兴文县', 'd', '2663');
INSERT INTO `pcd` VALUES ('2667', '南溪县', 'd', '2663');
INSERT INTO `pcd` VALUES ('2668', '珙县', 'd', '2663');
INSERT INTO `pcd` VALUES ('2669', '长宁县', 'd', '2663');
INSERT INTO `pcd` VALUES ('2670', '高县', 'd', '2663');
INSERT INTO `pcd` VALUES ('2671', '江安县', 'd', '2663');
INSERT INTO `pcd` VALUES ('2672', '筠连县', 'd', '2663');
INSERT INTO `pcd` VALUES ('2673', '屏山县', 'd', '2663');
INSERT INTO `pcd` VALUES ('2674', '其他', 'd', '2663');
INSERT INTO `pcd` VALUES ('2675', '广安', 'c', '2543');
INSERT INTO `pcd` VALUES ('2676', '广安区', 'd', '2675');
INSERT INTO `pcd` VALUES ('2677', '华蓥市', 'd', '2675');
INSERT INTO `pcd` VALUES ('2678', '岳池县', 'd', '2675');
INSERT INTO `pcd` VALUES ('2679', '邻水县', 'd', '2675');
INSERT INTO `pcd` VALUES ('2680', '武胜县', 'd', '2675');
INSERT INTO `pcd` VALUES ('2681', '其他', 'd', '2675');
INSERT INTO `pcd` VALUES ('2682', '达州', 'c', '2543');
INSERT INTO `pcd` VALUES ('2683', '通川区', 'd', '2682');
INSERT INTO `pcd` VALUES ('2684', '万源市', 'd', '2682');
INSERT INTO `pcd` VALUES ('2685', '达县', 'd', '2682');
INSERT INTO `pcd` VALUES ('2686', '渠县', 'd', '2682');
INSERT INTO `pcd` VALUES ('2687', '宣汉县', 'd', '2682');
INSERT INTO `pcd` VALUES ('2688', '开江县', 'd', '2682');
INSERT INTO `pcd` VALUES ('2689', '大竹县', 'd', '2682');
INSERT INTO `pcd` VALUES ('2690', '其他', 'd', '2682');
INSERT INTO `pcd` VALUES ('2691', '雅安', 'c', '2543');
INSERT INTO `pcd` VALUES ('2692', '雨城区', 'd', '2691');
INSERT INTO `pcd` VALUES ('2693', '芦山县', 'd', '2691');
INSERT INTO `pcd` VALUES ('2694', '石棉县', 'd', '2691');
INSERT INTO `pcd` VALUES ('2695', '名山县', 'd', '2691');
INSERT INTO `pcd` VALUES ('2696', '天全县', 'd', '2691');
INSERT INTO `pcd` VALUES ('2697', '荥经县', 'd', '2691');
INSERT INTO `pcd` VALUES ('2698', '宝兴县', 'd', '2691');
INSERT INTO `pcd` VALUES ('2699', '汉源县', 'd', '2691');
INSERT INTO `pcd` VALUES ('2700', '其他', 'd', '2691');
INSERT INTO `pcd` VALUES ('2701', '巴中', 'c', '2543');
INSERT INTO `pcd` VALUES ('2702', '巴州区', 'd', '2701');
INSERT INTO `pcd` VALUES ('2703', '南江县', 'd', '2701');
INSERT INTO `pcd` VALUES ('2704', '平昌县', 'd', '2701');
INSERT INTO `pcd` VALUES ('2705', '通江县', 'd', '2701');
INSERT INTO `pcd` VALUES ('2706', '其他', 'd', '2701');
INSERT INTO `pcd` VALUES ('2707', '资阳', 'c', '2543');
INSERT INTO `pcd` VALUES ('2708', '雁江区', 'd', '2707');
INSERT INTO `pcd` VALUES ('2709', '简阳市', 'd', '2707');
INSERT INTO `pcd` VALUES ('2710', '安岳县', 'd', '2707');
INSERT INTO `pcd` VALUES ('2711', '乐至县', 'd', '2707');
INSERT INTO `pcd` VALUES ('2712', '其他', 'd', '2707');
INSERT INTO `pcd` VALUES ('2713', '阿坝藏族羌族自治州', 'c', '2543');
INSERT INTO `pcd` VALUES ('2714', '马尔康县', 'd', '2713');
INSERT INTO `pcd` VALUES ('2715', '九寨沟县', 'd', '2713');
INSERT INTO `pcd` VALUES ('2716', '红原县', 'd', '2713');
INSERT INTO `pcd` VALUES ('2717', '汶川县', 'd', '2713');
INSERT INTO `pcd` VALUES ('2718', '阿坝县', 'd', '2713');
INSERT INTO `pcd` VALUES ('2719', '理县', 'd', '2713');
INSERT INTO `pcd` VALUES ('2720', '若尔盖县', 'd', '2713');
INSERT INTO `pcd` VALUES ('2721', '小金县', 'd', '2713');
INSERT INTO `pcd` VALUES ('2722', '黑水县', 'd', '2713');
INSERT INTO `pcd` VALUES ('2723', '金川县', 'd', '2713');
INSERT INTO `pcd` VALUES ('2724', '松潘县', 'd', '2713');
INSERT INTO `pcd` VALUES ('2725', '壤塘县', 'd', '2713');
INSERT INTO `pcd` VALUES ('2726', '茂县', 'd', '2713');
INSERT INTO `pcd` VALUES ('2727', '其他', 'd', '2713');
INSERT INTO `pcd` VALUES ('2728', '甘孜藏族自治州', 'c', '2543');
INSERT INTO `pcd` VALUES ('2729', '康定县', 'd', '2728');
INSERT INTO `pcd` VALUES ('2730', '丹巴县', 'd', '2728');
INSERT INTO `pcd` VALUES ('2731', '炉霍县', 'd', '2728');
INSERT INTO `pcd` VALUES ('2732', '九龙县', 'd', '2728');
INSERT INTO `pcd` VALUES ('2733', '甘孜县', 'd', '2728');
INSERT INTO `pcd` VALUES ('2734', '雅江县', 'd', '2728');
INSERT INTO `pcd` VALUES ('2735', '新龙县', 'd', '2728');
INSERT INTO `pcd` VALUES ('2736', '道孚县', 'd', '2728');
INSERT INTO `pcd` VALUES ('2737', '白玉县', 'd', '2728');
INSERT INTO `pcd` VALUES ('2738', '理塘县', 'd', '2728');
INSERT INTO `pcd` VALUES ('2739', '德格县', 'd', '2728');
INSERT INTO `pcd` VALUES ('2740', '乡城县', 'd', '2728');
INSERT INTO `pcd` VALUES ('2741', '石渠县', 'd', '2728');
INSERT INTO `pcd` VALUES ('2742', '稻城县', 'd', '2728');
INSERT INTO `pcd` VALUES ('2743', '色达县', 'd', '2728');
INSERT INTO `pcd` VALUES ('2744', '巴塘县', 'd', '2728');
INSERT INTO `pcd` VALUES ('2745', '泸定县', 'd', '2728');
INSERT INTO `pcd` VALUES ('2746', '得荣县', 'd', '2728');
INSERT INTO `pcd` VALUES ('2747', '其他', 'd', '2728');
INSERT INTO `pcd` VALUES ('2748', '凉山彝族自治州', 'c', '2543');
INSERT INTO `pcd` VALUES ('2749', '西昌市', 'd', '2748');
INSERT INTO `pcd` VALUES ('2750', '美姑县', 'd', '2748');
INSERT INTO `pcd` VALUES ('2751', '昭觉县', 'd', '2748');
INSERT INTO `pcd` VALUES ('2752', '金阳县', 'd', '2748');
INSERT INTO `pcd` VALUES ('2753', '甘洛县', 'd', '2748');
INSERT INTO `pcd` VALUES ('2754', '布拖县', 'd', '2748');
INSERT INTO `pcd` VALUES ('2755', '雷波县', 'd', '2748');
INSERT INTO `pcd` VALUES ('2756', '普格县', 'd', '2748');
INSERT INTO `pcd` VALUES ('2757', '宁南县', 'd', '2748');
INSERT INTO `pcd` VALUES ('2758', '喜德县', 'd', '2748');
INSERT INTO `pcd` VALUES ('2759', '会东县', 'd', '2748');
INSERT INTO `pcd` VALUES ('2760', '越西县', 'd', '2748');
INSERT INTO `pcd` VALUES ('2761', '会理县', 'd', '2748');
INSERT INTO `pcd` VALUES ('2762', '盐源县', 'd', '2748');
INSERT INTO `pcd` VALUES ('2763', '德昌县', 'd', '2748');
INSERT INTO `pcd` VALUES ('2764', '冕宁县', 'd', '2748');
INSERT INTO `pcd` VALUES ('2765', '木里藏族自治县', 'd', '2748');
INSERT INTO `pcd` VALUES ('2766', '其他', 'd', '2748');
INSERT INTO `pcd` VALUES ('2767', '其他', 'c', '2543');
INSERT INTO `pcd` VALUES ('2768', '其他', 'd', '2767');
INSERT INTO `pcd` VALUES ('2769', '贵州', 'p', null);
INSERT INTO `pcd` VALUES ('2770', '贵阳', 'c', '2769');
INSERT INTO `pcd` VALUES ('2771', '南明区', 'd', '2770');
INSERT INTO `pcd` VALUES ('2772', '云岩区', 'd', '2770');
INSERT INTO `pcd` VALUES ('2773', '花溪区', 'd', '2770');
INSERT INTO `pcd` VALUES ('2774', '乌当区', 'd', '2770');
INSERT INTO `pcd` VALUES ('2775', '白云区', 'd', '2770');
INSERT INTO `pcd` VALUES ('2776', '小河区', 'd', '2770');
INSERT INTO `pcd` VALUES ('2777', '清镇市', 'd', '2770');
INSERT INTO `pcd` VALUES ('2778', '开阳县', 'd', '2770');
INSERT INTO `pcd` VALUES ('2779', '修文县', 'd', '2770');
INSERT INTO `pcd` VALUES ('2780', '息烽县', 'd', '2770');
INSERT INTO `pcd` VALUES ('2781', '其他', 'd', '2770');
INSERT INTO `pcd` VALUES ('2782', '六盘水', 'c', '2769');
INSERT INTO `pcd` VALUES ('2783', '钟山区', 'd', '2782');
INSERT INTO `pcd` VALUES ('2784', '水城县', 'd', '2782');
INSERT INTO `pcd` VALUES ('2785', '盘县', 'd', '2782');
INSERT INTO `pcd` VALUES ('2786', '六枝特区', 'd', '2782');
INSERT INTO `pcd` VALUES ('2787', '其他', 'd', '2782');
INSERT INTO `pcd` VALUES ('2788', '遵义', 'c', '2769');
INSERT INTO `pcd` VALUES ('2789', '红花岗区', 'd', '2788');
INSERT INTO `pcd` VALUES ('2790', '汇川区', 'd', '2788');
INSERT INTO `pcd` VALUES ('2791', '赤水市', 'd', '2788');
INSERT INTO `pcd` VALUES ('2792', '仁怀市', 'd', '2788');
INSERT INTO `pcd` VALUES ('2793', '遵义县', 'd', '2788');
INSERT INTO `pcd` VALUES ('2794', '绥阳县', 'd', '2788');
INSERT INTO `pcd` VALUES ('2795', '桐梓县', 'd', '2788');
INSERT INTO `pcd` VALUES ('2796', '习水县', 'd', '2788');
INSERT INTO `pcd` VALUES ('2797', '凤冈县', 'd', '2788');
INSERT INTO `pcd` VALUES ('2798', '正安县', 'd', '2788');
INSERT INTO `pcd` VALUES ('2799', '余庆县', 'd', '2788');
INSERT INTO `pcd` VALUES ('2800', '湄潭县', 'd', '2788');
INSERT INTO `pcd` VALUES ('2801', '道真仡佬族苗族自治县', 'd', '2788');
INSERT INTO `pcd` VALUES ('2802', '务川仡佬族苗族自治县', 'd', '2788');
INSERT INTO `pcd` VALUES ('2803', '其他', 'd', '2788');
INSERT INTO `pcd` VALUES ('2804', '安顺', 'c', '2769');
INSERT INTO `pcd` VALUES ('2805', '西秀区', 'd', '2804');
INSERT INTO `pcd` VALUES ('2806', '普定县', 'd', '2804');
INSERT INTO `pcd` VALUES ('2807', '平坝县', 'd', '2804');
INSERT INTO `pcd` VALUES ('2808', '镇宁布依族苗族自治县', 'd', '2804');
INSERT INTO `pcd` VALUES ('2809', '紫云苗族布依族自治县', 'd', '2804');
INSERT INTO `pcd` VALUES ('2810', '关岭布依族苗族自治县', 'd', '2804');
INSERT INTO `pcd` VALUES ('2811', '其他', 'd', '2804');
INSERT INTO `pcd` VALUES ('2812', '铜仁地区', 'c', '2769');
INSERT INTO `pcd` VALUES ('2813', '铜仁市', 'd', '2812');
INSERT INTO `pcd` VALUES ('2814', '德江县', 'd', '2812');
INSERT INTO `pcd` VALUES ('2815', '江口县', 'd', '2812');
INSERT INTO `pcd` VALUES ('2816', '思南县', 'd', '2812');
INSERT INTO `pcd` VALUES ('2817', '石阡县', 'd', '2812');
INSERT INTO `pcd` VALUES ('2818', '玉屏侗族自治县', 'd', '2812');
INSERT INTO `pcd` VALUES ('2819', '松桃苗族自治县', 'd', '2812');
INSERT INTO `pcd` VALUES ('2820', '印江土家族苗族自治县', 'd', '2812');
INSERT INTO `pcd` VALUES ('2821', '沿河土家族自治县', 'd', '2812');
INSERT INTO `pcd` VALUES ('2822', '万山特区', 'd', '2812');
INSERT INTO `pcd` VALUES ('2823', '其他', 'd', '2812');
INSERT INTO `pcd` VALUES ('2824', '毕节地区', 'c', '2769');
INSERT INTO `pcd` VALUES ('2825', '毕节市', 'd', '2824');
INSERT INTO `pcd` VALUES ('2826', '黔西县', 'd', '2824');
INSERT INTO `pcd` VALUES ('2827', '大方县', 'd', '2824');
INSERT INTO `pcd` VALUES ('2828', '织金县', 'd', '2824');
INSERT INTO `pcd` VALUES ('2829', '金沙县', 'd', '2824');
INSERT INTO `pcd` VALUES ('2830', '赫章县', 'd', '2824');
INSERT INTO `pcd` VALUES ('2831', '纳雍县', 'd', '2824');
INSERT INTO `pcd` VALUES ('2832', '威宁彝族回族苗族自治县', 'd', '2824');
INSERT INTO `pcd` VALUES ('2833', '其他', 'd', '2824');
INSERT INTO `pcd` VALUES ('2834', '黔西南布依族苗族自治州', 'c', '2769');
INSERT INTO `pcd` VALUES ('2835', '兴义市', 'd', '2834');
INSERT INTO `pcd` VALUES ('2836', '望谟县', 'd', '2834');
INSERT INTO `pcd` VALUES ('2837', '兴仁县', 'd', '2834');
INSERT INTO `pcd` VALUES ('2838', '普安县', 'd', '2834');
INSERT INTO `pcd` VALUES ('2839', '册亨县', 'd', '2834');
INSERT INTO `pcd` VALUES ('2840', '晴隆县', 'd', '2834');
INSERT INTO `pcd` VALUES ('2841', '贞丰县', 'd', '2834');
INSERT INTO `pcd` VALUES ('2842', '安龙县', 'd', '2834');
INSERT INTO `pcd` VALUES ('2843', '其他', 'd', '2834');
INSERT INTO `pcd` VALUES ('2844', '黔东南苗族侗族自治州', 'c', '2769');
INSERT INTO `pcd` VALUES ('2845', '凯里市', 'd', '2844');
INSERT INTO `pcd` VALUES ('2846', '施秉县', 'd', '2844');
INSERT INTO `pcd` VALUES ('2847', '从江县', 'd', '2844');
INSERT INTO `pcd` VALUES ('2848', '锦屏县', 'd', '2844');
INSERT INTO `pcd` VALUES ('2849', '镇远县', 'd', '2844');
INSERT INTO `pcd` VALUES ('2850', '麻江县', 'd', '2844');
INSERT INTO `pcd` VALUES ('2851', '台江县', 'd', '2844');
INSERT INTO `pcd` VALUES ('2852', '天柱县', 'd', '2844');
INSERT INTO `pcd` VALUES ('2853', '黄平县', 'd', '2844');
INSERT INTO `pcd` VALUES ('2854', '榕江县', 'd', '2844');
INSERT INTO `pcd` VALUES ('2855', '剑河县', 'd', '2844');
INSERT INTO `pcd` VALUES ('2856', '三穗县', 'd', '2844');
INSERT INTO `pcd` VALUES ('2857', '雷山县', 'd', '2844');
INSERT INTO `pcd` VALUES ('2858', '黎平县', 'd', '2844');
INSERT INTO `pcd` VALUES ('2859', '岑巩县', 'd', '2844');
INSERT INTO `pcd` VALUES ('2860', '丹寨县', 'd', '2844');
INSERT INTO `pcd` VALUES ('2861', '其他', 'd', '2844');
INSERT INTO `pcd` VALUES ('2862', '黔南布依族苗族自治州', 'c', '2769');
INSERT INTO `pcd` VALUES ('2863', '都匀市', 'd', '2862');
INSERT INTO `pcd` VALUES ('2864', '福泉市', 'd', '2862');
INSERT INTO `pcd` VALUES ('2865', '贵定县', 'd', '2862');
INSERT INTO `pcd` VALUES ('2866', '惠水县', 'd', '2862');
INSERT INTO `pcd` VALUES ('2867', '罗甸县', 'd', '2862');
INSERT INTO `pcd` VALUES ('2868', '瓮安县', 'd', '2862');
INSERT INTO `pcd` VALUES ('2869', '荔波县', 'd', '2862');
INSERT INTO `pcd` VALUES ('2870', '龙里县', 'd', '2862');
INSERT INTO `pcd` VALUES ('2871', '平塘县', 'd', '2862');
INSERT INTO `pcd` VALUES ('2872', '长顺县', 'd', '2862');
INSERT INTO `pcd` VALUES ('2873', '独山县', 'd', '2862');
INSERT INTO `pcd` VALUES ('2874', '三都水族自治县', 'd', '2862');
INSERT INTO `pcd` VALUES ('2875', '其他', 'd', '2862');
INSERT INTO `pcd` VALUES ('2876', '其他', 'c', '2769');
INSERT INTO `pcd` VALUES ('2877', '其他', 'd', '2876');
INSERT INTO `pcd` VALUES ('2878', '云南', 'p', null);
INSERT INTO `pcd` VALUES ('2879', '昆明', 'c', '2878');
INSERT INTO `pcd` VALUES ('2880', '盘龙区', 'd', '2879');
INSERT INTO `pcd` VALUES ('2881', '五华区', 'd', '2879');
INSERT INTO `pcd` VALUES ('2882', '官渡区', 'd', '2879');
INSERT INTO `pcd` VALUES ('2883', '西山区', 'd', '2879');
INSERT INTO `pcd` VALUES ('2884', '东川区', 'd', '2879');
INSERT INTO `pcd` VALUES ('2885', '安宁市', 'd', '2879');
INSERT INTO `pcd` VALUES ('2886', '呈贡县', 'd', '2879');
INSERT INTO `pcd` VALUES ('2887', '晋宁县', 'd', '2879');
INSERT INTO `pcd` VALUES ('2888', '富民县', 'd', '2879');
INSERT INTO `pcd` VALUES ('2889', '宜良县', 'd', '2879');
INSERT INTO `pcd` VALUES ('2890', '嵩明县', 'd', '2879');
INSERT INTO `pcd` VALUES ('2891', '石林彝族自治县', 'd', '2879');
INSERT INTO `pcd` VALUES ('2892', '禄劝彝族苗族自治县', 'd', '2879');
INSERT INTO `pcd` VALUES ('2893', '寻甸回族彝族自治县', 'd', '2879');
INSERT INTO `pcd` VALUES ('2894', '其他', 'd', '2879');
INSERT INTO `pcd` VALUES ('2895', '曲靖', 'c', '2878');
INSERT INTO `pcd` VALUES ('2896', '麒麟区', 'd', '2895');
INSERT INTO `pcd` VALUES ('2897', '宣威市', 'd', '2895');
INSERT INTO `pcd` VALUES ('2898', '马龙县', 'd', '2895');
INSERT INTO `pcd` VALUES ('2899', '沾益县', 'd', '2895');
INSERT INTO `pcd` VALUES ('2900', '富源县', 'd', '2895');
INSERT INTO `pcd` VALUES ('2901', '罗平县', 'd', '2895');
INSERT INTO `pcd` VALUES ('2902', '师宗县', 'd', '2895');
INSERT INTO `pcd` VALUES ('2903', '陆良县', 'd', '2895');
INSERT INTO `pcd` VALUES ('2904', '会泽县', 'd', '2895');
INSERT INTO `pcd` VALUES ('2905', '其他', 'd', '2895');
INSERT INTO `pcd` VALUES ('2906', '玉溪', 'c', '2878');
INSERT INTO `pcd` VALUES ('2907', '红塔区', 'd', '2906');
INSERT INTO `pcd` VALUES ('2908', '江川县', 'd', '2906');
INSERT INTO `pcd` VALUES ('2909', '澄江县', 'd', '2906');
INSERT INTO `pcd` VALUES ('2910', '通海县', 'd', '2906');
INSERT INTO `pcd` VALUES ('2911', '华宁县', 'd', '2906');
INSERT INTO `pcd` VALUES ('2912', '易门县', 'd', '2906');
INSERT INTO `pcd` VALUES ('2913', '峨山彝族自治县', 'd', '2906');
INSERT INTO `pcd` VALUES ('2914', '新平彝族傣族自治县', 'd', '2906');
INSERT INTO `pcd` VALUES ('2915', '元江哈尼族彝族傣族自治县', 'd', '2906');
INSERT INTO `pcd` VALUES ('2916', '其他', 'd', '2906');
INSERT INTO `pcd` VALUES ('2917', '保山', 'c', '2878');
INSERT INTO `pcd` VALUES ('2918', '隆阳区', 'd', '2917');
INSERT INTO `pcd` VALUES ('2919', '施甸县', 'd', '2917');
INSERT INTO `pcd` VALUES ('2920', '腾冲县', 'd', '2917');
INSERT INTO `pcd` VALUES ('2921', '龙陵县', 'd', '2917');
INSERT INTO `pcd` VALUES ('2922', '昌宁县', 'd', '2917');
INSERT INTO `pcd` VALUES ('2923', '其他', 'd', '2917');
INSERT INTO `pcd` VALUES ('2924', '昭通', 'c', '2878');
INSERT INTO `pcd` VALUES ('2925', '昭阳区', 'd', '2924');
INSERT INTO `pcd` VALUES ('2926', '鲁甸县', 'd', '2924');
INSERT INTO `pcd` VALUES ('2927', '巧家县', 'd', '2924');
INSERT INTO `pcd` VALUES ('2928', '盐津县', 'd', '2924');
INSERT INTO `pcd` VALUES ('2929', '大关县', 'd', '2924');
INSERT INTO `pcd` VALUES ('2930', '永善县', 'd', '2924');
INSERT INTO `pcd` VALUES ('2931', '绥江县', 'd', '2924');
INSERT INTO `pcd` VALUES ('2932', '镇雄县', 'd', '2924');
INSERT INTO `pcd` VALUES ('2933', '彝良县', 'd', '2924');
INSERT INTO `pcd` VALUES ('2934', '威信县', 'd', '2924');
INSERT INTO `pcd` VALUES ('2935', '水富县', 'd', '2924');
INSERT INTO `pcd` VALUES ('2936', '其他', 'd', '2924');
INSERT INTO `pcd` VALUES ('2937', '丽江', 'c', '2878');
INSERT INTO `pcd` VALUES ('2938', '古城区', 'd', '2937');
INSERT INTO `pcd` VALUES ('2939', '永胜县', 'd', '2937');
INSERT INTO `pcd` VALUES ('2940', '华坪县', 'd', '2937');
INSERT INTO `pcd` VALUES ('2941', '玉龙纳西族自治县', 'd', '2937');
INSERT INTO `pcd` VALUES ('2942', '宁蒗彝族自治县', 'd', '2937');
INSERT INTO `pcd` VALUES ('2943', '其他', 'd', '2937');
INSERT INTO `pcd` VALUES ('2944', '普洱', 'c', '2878');
INSERT INTO `pcd` VALUES ('2945', '思茅区', 'd', '2944');
INSERT INTO `pcd` VALUES ('2946', '普洱哈尼族彝族自治县', 'd', '2944');
INSERT INTO `pcd` VALUES ('2947', '墨江哈尼族自治县', 'd', '2944');
INSERT INTO `pcd` VALUES ('2948', '景东彝族自治县', 'd', '2944');
INSERT INTO `pcd` VALUES ('2949', '景谷傣族彝族自治县', 'd', '2944');
INSERT INTO `pcd` VALUES ('2950', '镇沅彝族哈尼族拉祜族自治县', 'd', '2944');
INSERT INTO `pcd` VALUES ('2951', '江城哈尼族彝族自治县', 'd', '2944');
INSERT INTO `pcd` VALUES ('2952', '孟连傣族拉祜族佤族自治县', 'd', '2944');
INSERT INTO `pcd` VALUES ('2953', '澜沧拉祜族自治县', 'd', '2944');
INSERT INTO `pcd` VALUES ('2954', '西盟佤族自治县', 'd', '2944');
INSERT INTO `pcd` VALUES ('2955', '其他', 'd', '2944');
INSERT INTO `pcd` VALUES ('2956', '临沧', 'c', '2878');
INSERT INTO `pcd` VALUES ('2957', '临翔区', 'd', '2956');
INSERT INTO `pcd` VALUES ('2958', '凤庆县', 'd', '2956');
INSERT INTO `pcd` VALUES ('2959', '云县', 'd', '2956');
INSERT INTO `pcd` VALUES ('2960', '永德县', 'd', '2956');
INSERT INTO `pcd` VALUES ('2961', '镇康县', 'd', '2956');
INSERT INTO `pcd` VALUES ('2962', '双江拉祜族佤族布朗族傣族自治县', 'd', '2956');
INSERT INTO `pcd` VALUES ('2963', '耿马傣族佤族自治县', 'd', '2956');
INSERT INTO `pcd` VALUES ('2964', '沧源佤族自治县', 'd', '2956');
INSERT INTO `pcd` VALUES ('2965', '其他', 'd', '2956');
INSERT INTO `pcd` VALUES ('2966', '德宏傣族景颇族自治州', 'c', '2878');
INSERT INTO `pcd` VALUES ('2967', '潞西市', 'd', '2966');
INSERT INTO `pcd` VALUES ('2968', '瑞丽市', 'd', '2966');
INSERT INTO `pcd` VALUES ('2969', '梁河县', 'd', '2966');
INSERT INTO `pcd` VALUES ('2970', '盈江县', 'd', '2966');
INSERT INTO `pcd` VALUES ('2971', '陇川县', 'd', '2966');
INSERT INTO `pcd` VALUES ('2972', '其他', 'd', '2966');
INSERT INTO `pcd` VALUES ('2973', '怒江傈僳族自治州', 'c', '2878');
INSERT INTO `pcd` VALUES ('2974', '泸水县', 'd', '2973');
INSERT INTO `pcd` VALUES ('2975', '福贡县', 'd', '2973');
INSERT INTO `pcd` VALUES ('2976', '贡山独龙族怒族自治县', 'd', '2973');
INSERT INTO `pcd` VALUES ('2977', '兰坪白族普米族自治县', 'd', '2973');
INSERT INTO `pcd` VALUES ('2978', '其他', 'd', '2973');
INSERT INTO `pcd` VALUES ('2979', '迪庆藏族自治州', 'c', '2878');
INSERT INTO `pcd` VALUES ('2980', '香格里拉县', 'd', '2979');
INSERT INTO `pcd` VALUES ('2981', '德钦县', 'd', '2979');
INSERT INTO `pcd` VALUES ('2982', '维西傈僳族自治县', 'd', '2979');
INSERT INTO `pcd` VALUES ('2983', '其他', 'd', '2979');
INSERT INTO `pcd` VALUES ('2984', '大理白族自治州', 'c', '2878');
INSERT INTO `pcd` VALUES ('2985', '大理市', 'd', '2984');
INSERT INTO `pcd` VALUES ('2986', '祥云县', 'd', '2984');
INSERT INTO `pcd` VALUES ('2987', '宾川县', 'd', '2984');
INSERT INTO `pcd` VALUES ('2988', '弥渡县', 'd', '2984');
INSERT INTO `pcd` VALUES ('2989', '永平县', 'd', '2984');
INSERT INTO `pcd` VALUES ('2990', '云龙县', 'd', '2984');
INSERT INTO `pcd` VALUES ('2991', '洱源县', 'd', '2984');
INSERT INTO `pcd` VALUES ('2992', '剑川县', 'd', '2984');
INSERT INTO `pcd` VALUES ('2993', '鹤庆县', 'd', '2984');
INSERT INTO `pcd` VALUES ('2994', '漾濞彝族自治县', 'd', '2984');
INSERT INTO `pcd` VALUES ('2995', '南涧彝族自治县', 'd', '2984');
INSERT INTO `pcd` VALUES ('2996', '巍山彝族回族自治县', 'd', '2984');
INSERT INTO `pcd` VALUES ('2997', '其他', 'd', '2984');
INSERT INTO `pcd` VALUES ('2998', '楚雄彝族自治州', 'c', '2878');
INSERT INTO `pcd` VALUES ('2999', '楚雄市', 'd', '2998');
INSERT INTO `pcd` VALUES ('3000', '双柏县', 'd', '2998');
INSERT INTO `pcd` VALUES ('3001', '牟定县', 'd', '2998');
INSERT INTO `pcd` VALUES ('3002', '南华县', 'd', '2998');
INSERT INTO `pcd` VALUES ('3003', '姚安县', 'd', '2998');
INSERT INTO `pcd` VALUES ('3004', '大姚县', 'd', '2998');
INSERT INTO `pcd` VALUES ('3005', '永仁县', 'd', '2998');
INSERT INTO `pcd` VALUES ('3006', '元谋县', 'd', '2998');
INSERT INTO `pcd` VALUES ('3007', '武定县', 'd', '2998');
INSERT INTO `pcd` VALUES ('3008', '禄丰县', 'd', '2998');
INSERT INTO `pcd` VALUES ('3009', '其他', 'd', '2998');
INSERT INTO `pcd` VALUES ('3010', '红河哈尼族彝族自治州', 'c', '2878');
INSERT INTO `pcd` VALUES ('3011', '蒙自县', 'd', '3010');
INSERT INTO `pcd` VALUES ('3012', '个旧市', 'd', '3010');
INSERT INTO `pcd` VALUES ('3013', '开远市', 'd', '3010');
INSERT INTO `pcd` VALUES ('3014', '绿春县', 'd', '3010');
INSERT INTO `pcd` VALUES ('3015', '建水县', 'd', '3010');
INSERT INTO `pcd` VALUES ('3016', '石屏县', 'd', '3010');
INSERT INTO `pcd` VALUES ('3017', '弥勒县', 'd', '3010');
INSERT INTO `pcd` VALUES ('3018', '泸西县', 'd', '3010');
INSERT INTO `pcd` VALUES ('3019', '元阳县', 'd', '3010');
INSERT INTO `pcd` VALUES ('3020', '红河县', 'd', '3010');
INSERT INTO `pcd` VALUES ('3021', '金平苗族瑶族傣族自治县', 'd', '3010');
INSERT INTO `pcd` VALUES ('3022', '河口瑶族自治县', 'd', '3010');
INSERT INTO `pcd` VALUES ('3023', '屏边苗族自治县', 'd', '3010');
INSERT INTO `pcd` VALUES ('3024', '其他', 'd', '3010');
INSERT INTO `pcd` VALUES ('3025', '文山壮族苗族自治州', 'c', '2878');
INSERT INTO `pcd` VALUES ('3026', '文山县', 'd', '3025');
INSERT INTO `pcd` VALUES ('3027', '砚山县', 'd', '3025');
INSERT INTO `pcd` VALUES ('3028', '西畴县', 'd', '3025');
INSERT INTO `pcd` VALUES ('3029', '麻栗坡县', 'd', '3025');
INSERT INTO `pcd` VALUES ('3030', '马关县', 'd', '3025');
INSERT INTO `pcd` VALUES ('3031', '丘北县', 'd', '3025');
INSERT INTO `pcd` VALUES ('3032', '广南县', 'd', '3025');
INSERT INTO `pcd` VALUES ('3033', '富宁县', 'd', '3025');
INSERT INTO `pcd` VALUES ('3034', '其他', 'd', '3025');
INSERT INTO `pcd` VALUES ('3035', '西双版纳傣族自治州', 'c', '2878');
INSERT INTO `pcd` VALUES ('3036', '景洪市', 'd', '3035');
INSERT INTO `pcd` VALUES ('3037', '勐海县', 'd', '3035');
INSERT INTO `pcd` VALUES ('3038', '勐腊县', 'd', '3035');
INSERT INTO `pcd` VALUES ('3039', '其他', 'd', '3035');
INSERT INTO `pcd` VALUES ('3040', '其他', 'c', '2878');
INSERT INTO `pcd` VALUES ('3041', '其他', 'd', '3040');
INSERT INTO `pcd` VALUES ('3042', '西藏', 'p', null);
INSERT INTO `pcd` VALUES ('3043', '拉萨', 'c', '3042');
INSERT INTO `pcd` VALUES ('3044', '城关区', 'd', '3043');
INSERT INTO `pcd` VALUES ('3045', '林周县', 'd', '3043');
INSERT INTO `pcd` VALUES ('3046', '当雄县', 'd', '3043');
INSERT INTO `pcd` VALUES ('3047', '尼木县', 'd', '3043');
INSERT INTO `pcd` VALUES ('3048', '曲水县', 'd', '3043');
INSERT INTO `pcd` VALUES ('3049', '堆龙德庆县', 'd', '3043');
INSERT INTO `pcd` VALUES ('3050', '达孜县', 'd', '3043');
INSERT INTO `pcd` VALUES ('3051', '墨竹工卡县', 'd', '3043');
INSERT INTO `pcd` VALUES ('3052', '其他', 'd', '3043');
INSERT INTO `pcd` VALUES ('3053', '那曲地区', 'c', '3042');
INSERT INTO `pcd` VALUES ('3054', '那曲县', 'd', '3053');
INSERT INTO `pcd` VALUES ('3055', '嘉黎县', 'd', '3053');
INSERT INTO `pcd` VALUES ('3056', '比如县', 'd', '3053');
INSERT INTO `pcd` VALUES ('3057', '聂荣县', 'd', '3053');
INSERT INTO `pcd` VALUES ('3058', '安多县', 'd', '3053');
INSERT INTO `pcd` VALUES ('3059', '申扎县', 'd', '3053');
INSERT INTO `pcd` VALUES ('3060', '索县', 'd', '3053');
INSERT INTO `pcd` VALUES ('3061', '班戈县', 'd', '3053');
INSERT INTO `pcd` VALUES ('3062', '巴青县', 'd', '3053');
INSERT INTO `pcd` VALUES ('3063', '尼玛县', 'd', '3053');
INSERT INTO `pcd` VALUES ('3064', '其他', 'd', '3053');
INSERT INTO `pcd` VALUES ('3065', '昌都地区', 'c', '3042');
INSERT INTO `pcd` VALUES ('3066', '昌都县', 'd', '3065');
INSERT INTO `pcd` VALUES ('3067', '江达县', 'd', '3065');
INSERT INTO `pcd` VALUES ('3068', '贡觉县', 'd', '3065');
INSERT INTO `pcd` VALUES ('3069', '类乌齐县', 'd', '3065');
INSERT INTO `pcd` VALUES ('3070', '丁青县', 'd', '3065');
INSERT INTO `pcd` VALUES ('3071', '察雅县', 'd', '3065');
INSERT INTO `pcd` VALUES ('3072', '八宿县', 'd', '3065');
INSERT INTO `pcd` VALUES ('3073', '左贡县', 'd', '3065');
INSERT INTO `pcd` VALUES ('3074', '芒康县', 'd', '3065');
INSERT INTO `pcd` VALUES ('3075', '洛隆县', 'd', '3065');
INSERT INTO `pcd` VALUES ('3076', '边坝县', 'd', '3065');
INSERT INTO `pcd` VALUES ('3077', '其他', 'd', '3065');
INSERT INTO `pcd` VALUES ('3078', '林芝地区', 'c', '3042');
INSERT INTO `pcd` VALUES ('3079', '林芝县', 'd', '3078');
INSERT INTO `pcd` VALUES ('3080', '工布江达县', 'd', '3078');
INSERT INTO `pcd` VALUES ('3081', '米林县', 'd', '3078');
INSERT INTO `pcd` VALUES ('3082', '墨脱县', 'd', '3078');
INSERT INTO `pcd` VALUES ('3083', '波密县', 'd', '3078');
INSERT INTO `pcd` VALUES ('3084', '察隅县', 'd', '3078');
INSERT INTO `pcd` VALUES ('3085', '朗县', 'd', '3078');
INSERT INTO `pcd` VALUES ('3086', '其他', 'd', '3078');
INSERT INTO `pcd` VALUES ('3087', '山南地区', 'c', '3042');
INSERT INTO `pcd` VALUES ('3088', '乃东县', 'd', '3087');
INSERT INTO `pcd` VALUES ('3089', '扎囊县', 'd', '3087');
INSERT INTO `pcd` VALUES ('3090', '贡嘎县', 'd', '3087');
INSERT INTO `pcd` VALUES ('3091', '桑日县', 'd', '3087');
INSERT INTO `pcd` VALUES ('3092', '琼结县', 'd', '3087');
INSERT INTO `pcd` VALUES ('3093', '曲松县', 'd', '3087');
INSERT INTO `pcd` VALUES ('3094', '措美县', 'd', '3087');
INSERT INTO `pcd` VALUES ('3095', '洛扎县', 'd', '3087');
INSERT INTO `pcd` VALUES ('3096', '加查县', 'd', '3087');
INSERT INTO `pcd` VALUES ('3097', '隆子县', 'd', '3087');
INSERT INTO `pcd` VALUES ('3098', '错那县', 'd', '3087');
INSERT INTO `pcd` VALUES ('3099', '浪卡子县', 'd', '3087');
INSERT INTO `pcd` VALUES ('3100', '其他', 'd', '3087');
INSERT INTO `pcd` VALUES ('3101', '日喀则地区', 'c', '3042');
INSERT INTO `pcd` VALUES ('3102', '日喀则市', 'd', '3101');
INSERT INTO `pcd` VALUES ('3103', '南木林县', 'd', '3101');
INSERT INTO `pcd` VALUES ('3104', '江孜县', 'd', '3101');
INSERT INTO `pcd` VALUES ('3105', '定日县', 'd', '3101');
INSERT INTO `pcd` VALUES ('3106', '萨迦县', 'd', '3101');
INSERT INTO `pcd` VALUES ('3107', '拉孜县', 'd', '3101');
INSERT INTO `pcd` VALUES ('3108', '昂仁县', 'd', '3101');
INSERT INTO `pcd` VALUES ('3109', '谢通门县', 'd', '3101');
INSERT INTO `pcd` VALUES ('3110', '白朗县', 'd', '3101');
INSERT INTO `pcd` VALUES ('3111', '仁布县', 'd', '3101');
INSERT INTO `pcd` VALUES ('3112', '康马县', 'd', '3101');
INSERT INTO `pcd` VALUES ('3113', '定结县', 'd', '3101');
INSERT INTO `pcd` VALUES ('3114', '仲巴县', 'd', '3101');
INSERT INTO `pcd` VALUES ('3115', '亚东县', 'd', '3101');
INSERT INTO `pcd` VALUES ('3116', '吉隆县', 'd', '3101');
INSERT INTO `pcd` VALUES ('3117', '聂拉木县', 'd', '3101');
INSERT INTO `pcd` VALUES ('3118', '萨嘎县', 'd', '3101');
INSERT INTO `pcd` VALUES ('3119', '岗巴县', 'd', '3101');
INSERT INTO `pcd` VALUES ('3120', '其他', 'd', '3101');
INSERT INTO `pcd` VALUES ('3121', '阿里地区', 'c', '3042');
INSERT INTO `pcd` VALUES ('3122', '噶尔县', 'd', '3121');
INSERT INTO `pcd` VALUES ('3123', '普兰县', 'd', '3121');
INSERT INTO `pcd` VALUES ('3124', '札达县', 'd', '3121');
INSERT INTO `pcd` VALUES ('3125', '日土县', 'd', '3121');
INSERT INTO `pcd` VALUES ('3126', '革吉县', 'd', '3121');
INSERT INTO `pcd` VALUES ('3127', '改则县', 'd', '3121');
INSERT INTO `pcd` VALUES ('3128', '措勤县', 'd', '3121');
INSERT INTO `pcd` VALUES ('3129', '其他', 'd', '3121');
INSERT INTO `pcd` VALUES ('3130', '其他', 'c', '3042');
INSERT INTO `pcd` VALUES ('3131', '其他', 'd', '3130');
INSERT INTO `pcd` VALUES ('3132', '陕西', 'p', null);
INSERT INTO `pcd` VALUES ('3133', '西安', 'c', '3132');
INSERT INTO `pcd` VALUES ('3134', '莲湖区', 'd', '3133');
INSERT INTO `pcd` VALUES ('3135', '新城区', 'd', '3133');
INSERT INTO `pcd` VALUES ('3136', '碑林区', 'd', '3133');
INSERT INTO `pcd` VALUES ('3137', '雁塔区', 'd', '3133');
INSERT INTO `pcd` VALUES ('3138', '灞桥区', 'd', '3133');
INSERT INTO `pcd` VALUES ('3139', '未央区', 'd', '3133');
INSERT INTO `pcd` VALUES ('3140', '阎良区', 'd', '3133');
INSERT INTO `pcd` VALUES ('3141', '临潼区', 'd', '3133');
INSERT INTO `pcd` VALUES ('3142', '长安区', 'd', '3133');
INSERT INTO `pcd` VALUES ('3143', '高陵县', 'd', '3133');
INSERT INTO `pcd` VALUES ('3144', '蓝田县', 'd', '3133');
INSERT INTO `pcd` VALUES ('3145', '户县', 'd', '3133');
INSERT INTO `pcd` VALUES ('3146', '周至县', 'd', '3133');
INSERT INTO `pcd` VALUES ('3147', '其他', 'd', '3133');
INSERT INTO `pcd` VALUES ('3148', '铜川', 'c', '3132');
INSERT INTO `pcd` VALUES ('3149', '耀州区', 'd', '3148');
INSERT INTO `pcd` VALUES ('3150', '王益区', 'd', '3148');
INSERT INTO `pcd` VALUES ('3151', '印台区', 'd', '3148');
INSERT INTO `pcd` VALUES ('3152', '宜君县', 'd', '3148');
INSERT INTO `pcd` VALUES ('3153', '其他', 'd', '3148');
INSERT INTO `pcd` VALUES ('3154', '宝鸡', 'c', '3132');
INSERT INTO `pcd` VALUES ('3155', '渭滨区', 'd', '3154');
INSERT INTO `pcd` VALUES ('3156', '金台区', 'd', '3154');
INSERT INTO `pcd` VALUES ('3157', '陈仓区', 'd', '3154');
INSERT INTO `pcd` VALUES ('3158', '岐山县', 'd', '3154');
INSERT INTO `pcd` VALUES ('3159', '凤翔县', 'd', '3154');
INSERT INTO `pcd` VALUES ('3160', '陇县', 'd', '3154');
INSERT INTO `pcd` VALUES ('3161', '太白县', 'd', '3154');
INSERT INTO `pcd` VALUES ('3162', '麟游县', 'd', '3154');
INSERT INTO `pcd` VALUES ('3163', '扶风县', 'd', '3154');
INSERT INTO `pcd` VALUES ('3164', '千阳县', 'd', '3154');
INSERT INTO `pcd` VALUES ('3165', '眉县', 'd', '3154');
INSERT INTO `pcd` VALUES ('3166', '凤县', 'd', '3154');
INSERT INTO `pcd` VALUES ('3167', '其他', 'd', '3154');
INSERT INTO `pcd` VALUES ('3168', '咸阳', 'c', '3132');
INSERT INTO `pcd` VALUES ('3169', '秦都区', 'd', '3168');
INSERT INTO `pcd` VALUES ('3170', '渭城区', 'd', '3168');
INSERT INTO `pcd` VALUES ('3171', '杨陵区', 'd', '3168');
INSERT INTO `pcd` VALUES ('3172', '兴平市', 'd', '3168');
INSERT INTO `pcd` VALUES ('3173', '礼泉县', 'd', '3168');
INSERT INTO `pcd` VALUES ('3174', '泾阳县', 'd', '3168');
INSERT INTO `pcd` VALUES ('3175', '永寿县', 'd', '3168');
INSERT INTO `pcd` VALUES ('3176', '三原县', 'd', '3168');
INSERT INTO `pcd` VALUES ('3177', '彬县', 'd', '3168');
INSERT INTO `pcd` VALUES ('3178', '旬邑县', 'd', '3168');
INSERT INTO `pcd` VALUES ('3179', '长武县', 'd', '3168');
INSERT INTO `pcd` VALUES ('3180', '乾县', 'd', '3168');
INSERT INTO `pcd` VALUES ('3181', '武功县', 'd', '3168');
INSERT INTO `pcd` VALUES ('3182', '淳化县', 'd', '3168');
INSERT INTO `pcd` VALUES ('3183', '其他', 'd', '3168');
INSERT INTO `pcd` VALUES ('3184', '渭南', 'c', '3132');
INSERT INTO `pcd` VALUES ('3185', '临渭区', 'd', '3184');
INSERT INTO `pcd` VALUES ('3186', '韩城市', 'd', '3184');
INSERT INTO `pcd` VALUES ('3187', '华阴市', 'd', '3184');
INSERT INTO `pcd` VALUES ('3188', '蒲城县', 'd', '3184');
INSERT INTO `pcd` VALUES ('3189', '潼关县', 'd', '3184');
INSERT INTO `pcd` VALUES ('3190', '白水县', 'd', '3184');
INSERT INTO `pcd` VALUES ('3191', '澄城县', 'd', '3184');
INSERT INTO `pcd` VALUES ('3192', '华县', 'd', '3184');
INSERT INTO `pcd` VALUES ('3193', '合阳县', 'd', '3184');
INSERT INTO `pcd` VALUES ('3194', '富平县', 'd', '3184');
INSERT INTO `pcd` VALUES ('3195', '大荔县', 'd', '3184');
INSERT INTO `pcd` VALUES ('3196', '其他', 'd', '3184');
INSERT INTO `pcd` VALUES ('3197', '延安', 'c', '3132');
INSERT INTO `pcd` VALUES ('3198', '宝塔区', 'd', '3197');
INSERT INTO `pcd` VALUES ('3199', '安塞县', 'd', '3197');
INSERT INTO `pcd` VALUES ('3200', '洛川县', 'd', '3197');
INSERT INTO `pcd` VALUES ('3201', '子长县', 'd', '3197');
INSERT INTO `pcd` VALUES ('3202', '黄陵县', 'd', '3197');
INSERT INTO `pcd` VALUES ('3203', '延川县', 'd', '3197');
INSERT INTO `pcd` VALUES ('3204', '富县', 'd', '3197');
INSERT INTO `pcd` VALUES ('3205', '延长县', 'd', '3197');
INSERT INTO `pcd` VALUES ('3206', '甘泉县', 'd', '3197');
INSERT INTO `pcd` VALUES ('3207', '宜川县', 'd', '3197');
INSERT INTO `pcd` VALUES ('3208', '志丹县', 'd', '3197');
INSERT INTO `pcd` VALUES ('3209', '黄龙县', 'd', '3197');
INSERT INTO `pcd` VALUES ('3210', '吴起县', 'd', '3197');
INSERT INTO `pcd` VALUES ('3211', '其他', 'd', '3197');
INSERT INTO `pcd` VALUES ('3212', '汉中', 'c', '3132');
INSERT INTO `pcd` VALUES ('3213', '汉台区', 'd', '3212');
INSERT INTO `pcd` VALUES ('3214', '留坝县', 'd', '3212');
INSERT INTO `pcd` VALUES ('3215', '镇巴县', 'd', '3212');
INSERT INTO `pcd` VALUES ('3216', '城固县', 'd', '3212');
INSERT INTO `pcd` VALUES ('3217', '南郑县', 'd', '3212');
INSERT INTO `pcd` VALUES ('3218', '洋县', 'd', '3212');
INSERT INTO `pcd` VALUES ('3219', '宁强县', 'd', '3212');
INSERT INTO `pcd` VALUES ('3220', '佛坪县', 'd', '3212');
INSERT INTO `pcd` VALUES ('3221', '勉县', 'd', '3212');
INSERT INTO `pcd` VALUES ('3222', '西乡县', 'd', '3212');
INSERT INTO `pcd` VALUES ('3223', '略阳县', 'd', '3212');
INSERT INTO `pcd` VALUES ('3224', '其他', 'd', '3212');
INSERT INTO `pcd` VALUES ('3225', '榆林', 'c', '3132');
INSERT INTO `pcd` VALUES ('3226', '榆阳区', 'd', '3225');
INSERT INTO `pcd` VALUES ('3227', '清涧县', 'd', '3225');
INSERT INTO `pcd` VALUES ('3228', '绥德县', 'd', '3225');
INSERT INTO `pcd` VALUES ('3229', '神木县', 'd', '3225');
INSERT INTO `pcd` VALUES ('3230', '佳县', 'd', '3225');
INSERT INTO `pcd` VALUES ('3231', '府谷县', 'd', '3225');
INSERT INTO `pcd` VALUES ('3232', '子洲县', 'd', '3225');
INSERT INTO `pcd` VALUES ('3233', '靖边县', 'd', '3225');
INSERT INTO `pcd` VALUES ('3234', '横山县', 'd', '3225');
INSERT INTO `pcd` VALUES ('3235', '米脂县', 'd', '3225');
INSERT INTO `pcd` VALUES ('3236', '吴堡县', 'd', '3225');
INSERT INTO `pcd` VALUES ('3237', '定边县', 'd', '3225');
INSERT INTO `pcd` VALUES ('3238', '其他', 'd', '3225');
INSERT INTO `pcd` VALUES ('3239', '安康', 'c', '3132');
INSERT INTO `pcd` VALUES ('3240', '汉滨区', 'd', '3239');
INSERT INTO `pcd` VALUES ('3241', '紫阳县', 'd', '3239');
INSERT INTO `pcd` VALUES ('3242', '岚皋县', 'd', '3239');
INSERT INTO `pcd` VALUES ('3243', '旬阳县', 'd', '3239');
INSERT INTO `pcd` VALUES ('3244', '镇坪县', 'd', '3239');
INSERT INTO `pcd` VALUES ('3245', '平利县', 'd', '3239');
INSERT INTO `pcd` VALUES ('3246', '石泉县', 'd', '3239');
INSERT INTO `pcd` VALUES ('3247', '宁陕县', 'd', '3239');
INSERT INTO `pcd` VALUES ('3248', '白河县', 'd', '3239');
INSERT INTO `pcd` VALUES ('3249', '汉阴县', 'd', '3239');
INSERT INTO `pcd` VALUES ('3250', '其他', 'd', '3239');
INSERT INTO `pcd` VALUES ('3251', '商洛', 'c', '3132');
INSERT INTO `pcd` VALUES ('3252', '商州区', 'd', '3251');
INSERT INTO `pcd` VALUES ('3253', '镇安县', 'd', '3251');
INSERT INTO `pcd` VALUES ('3254', '山阳县', 'd', '3251');
INSERT INTO `pcd` VALUES ('3255', '洛南县', 'd', '3251');
INSERT INTO `pcd` VALUES ('3256', '商南县', 'd', '3251');
INSERT INTO `pcd` VALUES ('3257', '丹凤县', 'd', '3251');
INSERT INTO `pcd` VALUES ('3258', '柞水县', 'd', '3251');
INSERT INTO `pcd` VALUES ('3259', '其他', 'd', '3251');
INSERT INTO `pcd` VALUES ('3260', '其他', 'c', '3132');
INSERT INTO `pcd` VALUES ('3261', '其他', 'd', '3260');
INSERT INTO `pcd` VALUES ('3262', '甘肃', 'p', null);
INSERT INTO `pcd` VALUES ('3263', '兰州', 'c', '3262');
INSERT INTO `pcd` VALUES ('3264', '城关区', 'd', '3263');
INSERT INTO `pcd` VALUES ('3265', '七里河区', 'd', '3263');
INSERT INTO `pcd` VALUES ('3266', '西固区', 'd', '3263');
INSERT INTO `pcd` VALUES ('3267', '安宁区', 'd', '3263');
INSERT INTO `pcd` VALUES ('3268', '红古区', 'd', '3263');
INSERT INTO `pcd` VALUES ('3269', '永登县', 'd', '3263');
INSERT INTO `pcd` VALUES ('3270', '皋兰县', 'd', '3263');
INSERT INTO `pcd` VALUES ('3271', '榆中县', 'd', '3263');
INSERT INTO `pcd` VALUES ('3272', '其他', 'd', '3263');
INSERT INTO `pcd` VALUES ('3273', '嘉峪关', 'c', '3262');
INSERT INTO `pcd` VALUES ('3274', '嘉峪关市', 'd', '3273');
INSERT INTO `pcd` VALUES ('3275', '其他', 'd', '3273');
INSERT INTO `pcd` VALUES ('3276', '金昌', 'c', '3262');
INSERT INTO `pcd` VALUES ('3277', '金川区', 'd', '3276');
INSERT INTO `pcd` VALUES ('3278', '永昌县', 'd', '3276');
INSERT INTO `pcd` VALUES ('3279', '其他', 'd', '3276');
INSERT INTO `pcd` VALUES ('3280', '白银', 'c', '3262');
INSERT INTO `pcd` VALUES ('3281', '白银区', 'd', '3280');
INSERT INTO `pcd` VALUES ('3282', '平川区', 'd', '3280');
INSERT INTO `pcd` VALUES ('3283', '靖远县', 'd', '3280');
INSERT INTO `pcd` VALUES ('3284', '会宁县', 'd', '3280');
INSERT INTO `pcd` VALUES ('3285', '景泰县', 'd', '3280');
INSERT INTO `pcd` VALUES ('3286', '其他', 'd', '3280');
INSERT INTO `pcd` VALUES ('3287', '天水', 'c', '3262');
INSERT INTO `pcd` VALUES ('3288', '清水县', 'd', '3287');
INSERT INTO `pcd` VALUES ('3289', '秦安县', 'd', '3287');
INSERT INTO `pcd` VALUES ('3290', '甘谷县', 'd', '3287');
INSERT INTO `pcd` VALUES ('3291', '武山县', 'd', '3287');
INSERT INTO `pcd` VALUES ('3292', '张家川回族自治县', 'd', '3287');
INSERT INTO `pcd` VALUES ('3293', '北道区', 'd', '3287');
INSERT INTO `pcd` VALUES ('3294', '秦城区', 'd', '3287');
INSERT INTO `pcd` VALUES ('3295', '其他', 'd', '3287');
INSERT INTO `pcd` VALUES ('3296', '武威', 'c', '3262');
INSERT INTO `pcd` VALUES ('3297', '凉州区', 'd', '3296');
INSERT INTO `pcd` VALUES ('3298', '民勤县', 'd', '3296');
INSERT INTO `pcd` VALUES ('3299', '古浪县', 'd', '3296');
INSERT INTO `pcd` VALUES ('3300', '天祝藏族自治县', 'd', '3296');
INSERT INTO `pcd` VALUES ('3301', '其他', 'd', '3296');
INSERT INTO `pcd` VALUES ('3302', '酒泉', 'c', '3262');
INSERT INTO `pcd` VALUES ('3303', '肃州区', 'd', '3302');
INSERT INTO `pcd` VALUES ('3304', '玉门市', 'd', '3302');
INSERT INTO `pcd` VALUES ('3305', '敦煌市', 'd', '3302');
INSERT INTO `pcd` VALUES ('3306', '金塔县', 'd', '3302');
INSERT INTO `pcd` VALUES ('3307', '肃北蒙古族自治县', 'd', '3302');
INSERT INTO `pcd` VALUES ('3308', '阿克塞哈萨克族自治县', 'd', '3302');
INSERT INTO `pcd` VALUES ('3309', '安西县', 'd', '3302');
INSERT INTO `pcd` VALUES ('3310', '其他', 'd', '3302');
INSERT INTO `pcd` VALUES ('3311', '张掖', 'c', '3262');
INSERT INTO `pcd` VALUES ('3312', '甘州区', 'd', '3311');
INSERT INTO `pcd` VALUES ('3313', '民乐县', 'd', '3311');
INSERT INTO `pcd` VALUES ('3314', '临泽县', 'd', '3311');
INSERT INTO `pcd` VALUES ('3315', '高台县', 'd', '3311');
INSERT INTO `pcd` VALUES ('3316', '山丹县', 'd', '3311');
INSERT INTO `pcd` VALUES ('3317', '肃南裕固族自治县', 'd', '3311');
INSERT INTO `pcd` VALUES ('3318', '其他', 'd', '3311');
INSERT INTO `pcd` VALUES ('3319', '庆阳', 'c', '3262');
INSERT INTO `pcd` VALUES ('3320', '西峰区', 'd', '3319');
INSERT INTO `pcd` VALUES ('3321', '庆城县', 'd', '3319');
INSERT INTO `pcd` VALUES ('3322', '环县', 'd', '3319');
INSERT INTO `pcd` VALUES ('3323', '华池县', 'd', '3319');
INSERT INTO `pcd` VALUES ('3324', '合水县', 'd', '3319');
INSERT INTO `pcd` VALUES ('3325', '正宁县', 'd', '3319');
INSERT INTO `pcd` VALUES ('3326', '宁县', 'd', '3319');
INSERT INTO `pcd` VALUES ('3327', '镇原县', 'd', '3319');
INSERT INTO `pcd` VALUES ('3328', '其他', 'd', '3319');
INSERT INTO `pcd` VALUES ('3329', '平凉', 'c', '3262');
INSERT INTO `pcd` VALUES ('3330', '崆峒区', 'd', '3329');
INSERT INTO `pcd` VALUES ('3331', '泾川县', 'd', '3329');
INSERT INTO `pcd` VALUES ('3332', '灵台县', 'd', '3329');
INSERT INTO `pcd` VALUES ('3333', '崇信县', 'd', '3329');
INSERT INTO `pcd` VALUES ('3334', '华亭县', 'd', '3329');
INSERT INTO `pcd` VALUES ('3335', '庄浪县', 'd', '3329');
INSERT INTO `pcd` VALUES ('3336', '静宁县', 'd', '3329');
INSERT INTO `pcd` VALUES ('3337', '其他', 'd', '3329');
INSERT INTO `pcd` VALUES ('3338', '定西', 'c', '3262');
INSERT INTO `pcd` VALUES ('3339', '安定区', 'd', '3338');
INSERT INTO `pcd` VALUES ('3340', '通渭县', 'd', '3338');
INSERT INTO `pcd` VALUES ('3341', '临洮县', 'd', '3338');
INSERT INTO `pcd` VALUES ('3342', '漳县', 'd', '3338');
INSERT INTO `pcd` VALUES ('3343', '岷县', 'd', '3338');
INSERT INTO `pcd` VALUES ('3344', '渭源县', 'd', '3338');
INSERT INTO `pcd` VALUES ('3345', '陇西县', 'd', '3338');
INSERT INTO `pcd` VALUES ('3346', '其他', 'd', '3338');
INSERT INTO `pcd` VALUES ('3347', '陇南', 'c', '3262');
INSERT INTO `pcd` VALUES ('3348', '武都区', 'd', '3347');
INSERT INTO `pcd` VALUES ('3349', '成县', 'd', '3347');
INSERT INTO `pcd` VALUES ('3350', '宕昌县', 'd', '3347');
INSERT INTO `pcd` VALUES ('3351', '康县', 'd', '3347');
INSERT INTO `pcd` VALUES ('3352', '文县', 'd', '3347');
INSERT INTO `pcd` VALUES ('3353', '西和县', 'd', '3347');
INSERT INTO `pcd` VALUES ('3354', '礼县', 'd', '3347');
INSERT INTO `pcd` VALUES ('3355', '两当县', 'd', '3347');
INSERT INTO `pcd` VALUES ('3356', '徽县', 'd', '3347');
INSERT INTO `pcd` VALUES ('3357', '其他', 'd', '3347');
INSERT INTO `pcd` VALUES ('3358', '临夏回族自治州', 'c', '3262');
INSERT INTO `pcd` VALUES ('3359', '临夏市', 'd', '3358');
INSERT INTO `pcd` VALUES ('3360', '临夏县', 'd', '3358');
INSERT INTO `pcd` VALUES ('3361', '康乐县', 'd', '3358');
INSERT INTO `pcd` VALUES ('3362', '永靖县', 'd', '3358');
INSERT INTO `pcd` VALUES ('3363', '广河县', 'd', '3358');
INSERT INTO `pcd` VALUES ('3364', '和政县', 'd', '3358');
INSERT INTO `pcd` VALUES ('3365', '东乡族自治县', 'd', '3358');
INSERT INTO `pcd` VALUES ('3366', '积石山保安族东乡族撒拉族自治县', 'd', '3358');
INSERT INTO `pcd` VALUES ('3367', '其他', 'd', '3358');
INSERT INTO `pcd` VALUES ('3368', '甘南藏族自治州', 'c', '3262');
INSERT INTO `pcd` VALUES ('3369', '合作市', 'd', '3368');
INSERT INTO `pcd` VALUES ('3370', '临潭县', 'd', '3368');
INSERT INTO `pcd` VALUES ('3371', '卓尼县', 'd', '3368');
INSERT INTO `pcd` VALUES ('3372', '舟曲县', 'd', '3368');
INSERT INTO `pcd` VALUES ('3373', '迭部县', 'd', '3368');
INSERT INTO `pcd` VALUES ('3374', '玛曲县', 'd', '3368');
INSERT INTO `pcd` VALUES ('3375', '碌曲县', 'd', '3368');
INSERT INTO `pcd` VALUES ('3376', '夏河县', 'd', '3368');
INSERT INTO `pcd` VALUES ('3377', '其他', 'd', '3368');
INSERT INTO `pcd` VALUES ('3378', '其他', 'c', '3262');
INSERT INTO `pcd` VALUES ('3379', '其他', 'd', '3378');
INSERT INTO `pcd` VALUES ('3380', '青海', 'p', null);
INSERT INTO `pcd` VALUES ('3381', '西宁', 'c', '3380');
INSERT INTO `pcd` VALUES ('3382', '城中区', 'd', '3381');
INSERT INTO `pcd` VALUES ('3383', '城东区', 'd', '3381');
INSERT INTO `pcd` VALUES ('3384', '城西区', 'd', '3381');
INSERT INTO `pcd` VALUES ('3385', '城北区', 'd', '3381');
INSERT INTO `pcd` VALUES ('3386', '湟源县', 'd', '3381');
INSERT INTO `pcd` VALUES ('3387', '湟中县', 'd', '3381');
INSERT INTO `pcd` VALUES ('3388', '大通回族土族自治县', 'd', '3381');
INSERT INTO `pcd` VALUES ('3389', '其他', 'd', '3381');
INSERT INTO `pcd` VALUES ('3390', '海东地区', 'c', '3380');
INSERT INTO `pcd` VALUES ('3391', '平安县', 'd', '3390');
INSERT INTO `pcd` VALUES ('3392', '乐都县', 'd', '3390');
INSERT INTO `pcd` VALUES ('3393', '民和回族土族自治县', 'd', '3390');
INSERT INTO `pcd` VALUES ('3394', '互助土族自治县', 'd', '3390');
INSERT INTO `pcd` VALUES ('3395', '化隆回族自治县', 'd', '3390');
INSERT INTO `pcd` VALUES ('3396', '循化撒拉族自治县', 'd', '3390');
INSERT INTO `pcd` VALUES ('3397', '其他', 'd', '3390');
INSERT INTO `pcd` VALUES ('3398', '海北藏族自治州', 'c', '3380');
INSERT INTO `pcd` VALUES ('3399', '海晏县', 'd', '3398');
INSERT INTO `pcd` VALUES ('3400', '祁连县', 'd', '3398');
INSERT INTO `pcd` VALUES ('3401', '刚察县', 'd', '3398');
INSERT INTO `pcd` VALUES ('3402', '门源回族自治县', 'd', '3398');
INSERT INTO `pcd` VALUES ('3403', '其他', 'd', '3398');
INSERT INTO `pcd` VALUES ('3404', '海南藏族自治州', 'c', '3380');
INSERT INTO `pcd` VALUES ('3405', '共和县', 'd', '3404');
INSERT INTO `pcd` VALUES ('3406', '同德县', 'd', '3404');
INSERT INTO `pcd` VALUES ('3407', '贵德县', 'd', '3404');
INSERT INTO `pcd` VALUES ('3408', '兴海县', 'd', '3404');
INSERT INTO `pcd` VALUES ('3409', '贵南县', 'd', '3404');
INSERT INTO `pcd` VALUES ('3410', '其他', 'd', '3404');
INSERT INTO `pcd` VALUES ('3411', '黄南藏族自治州', 'c', '3380');
INSERT INTO `pcd` VALUES ('3412', '同仁县', 'd', '3411');
INSERT INTO `pcd` VALUES ('3413', '尖扎县', 'd', '3411');
INSERT INTO `pcd` VALUES ('3414', '泽库县', 'd', '3411');
INSERT INTO `pcd` VALUES ('3415', '河南蒙古族自治县', 'd', '3411');
INSERT INTO `pcd` VALUES ('3416', '其他', 'd', '3411');
INSERT INTO `pcd` VALUES ('3417', '果洛藏族自治州', 'c', '3380');
INSERT INTO `pcd` VALUES ('3418', '玛沁县', 'd', '3417');
INSERT INTO `pcd` VALUES ('3419', '班玛县', 'd', '3417');
INSERT INTO `pcd` VALUES ('3420', '甘德县', 'd', '3417');
INSERT INTO `pcd` VALUES ('3421', '达日县', 'd', '3417');
INSERT INTO `pcd` VALUES ('3422', '久治县', 'd', '3417');
INSERT INTO `pcd` VALUES ('3423', '玛多县', 'd', '3417');
INSERT INTO `pcd` VALUES ('3424', '其他', 'd', '3417');
INSERT INTO `pcd` VALUES ('3425', '玉树藏族自治州', 'c', '3380');
INSERT INTO `pcd` VALUES ('3426', '玉树县', 'd', '3425');
INSERT INTO `pcd` VALUES ('3427', '杂多县', 'd', '3425');
INSERT INTO `pcd` VALUES ('3428', '称多县', 'd', '3425');
INSERT INTO `pcd` VALUES ('3429', '治多县', 'd', '3425');
INSERT INTO `pcd` VALUES ('3430', '囊谦县', 'd', '3425');
INSERT INTO `pcd` VALUES ('3431', '曲麻莱县', 'd', '3425');
INSERT INTO `pcd` VALUES ('3432', '其他', 'd', '3425');
INSERT INTO `pcd` VALUES ('3433', '海西蒙古族藏族自治州', 'c', '3380');
INSERT INTO `pcd` VALUES ('3434', '德令哈市', 'd', '3433');
INSERT INTO `pcd` VALUES ('3435', '格尔木市', 'd', '3433');
INSERT INTO `pcd` VALUES ('3436', '乌兰县', 'd', '3433');
INSERT INTO `pcd` VALUES ('3437', '都兰县', 'd', '3433');
INSERT INTO `pcd` VALUES ('3438', '天峻县', 'd', '3433');
INSERT INTO `pcd` VALUES ('3439', '其他', 'd', '3433');
INSERT INTO `pcd` VALUES ('3440', '其他', 'c', '3380');
INSERT INTO `pcd` VALUES ('3441', '其他', 'd', '3440');
INSERT INTO `pcd` VALUES ('3442', '宁夏', 'p', null);
INSERT INTO `pcd` VALUES ('3443', '银川', 'c', '3442');
INSERT INTO `pcd` VALUES ('3444', '兴庆区', 'd', '3443');
INSERT INTO `pcd` VALUES ('3445', '西夏区', 'd', '3443');
INSERT INTO `pcd` VALUES ('3446', '金凤区', 'd', '3443');
INSERT INTO `pcd` VALUES ('3447', '灵武市', 'd', '3443');
INSERT INTO `pcd` VALUES ('3448', '永宁县', 'd', '3443');
INSERT INTO `pcd` VALUES ('3449', '贺兰县', 'd', '3443');
INSERT INTO `pcd` VALUES ('3450', '其他', 'd', '3443');
INSERT INTO `pcd` VALUES ('3451', '石嘴山', 'c', '3442');
INSERT INTO `pcd` VALUES ('3452', '大武口区', 'd', '3451');
INSERT INTO `pcd` VALUES ('3453', '惠农区', 'd', '3451');
INSERT INTO `pcd` VALUES ('3454', '平罗县', 'd', '3451');
INSERT INTO `pcd` VALUES ('3455', '其他', 'd', '3451');
INSERT INTO `pcd` VALUES ('3456', '吴忠', 'c', '3442');
INSERT INTO `pcd` VALUES ('3457', '利通区', 'd', '3456');
INSERT INTO `pcd` VALUES ('3458', '青铜峡市', 'd', '3456');
INSERT INTO `pcd` VALUES ('3459', '盐池县', 'd', '3456');
INSERT INTO `pcd` VALUES ('3460', '同心县', 'd', '3456');
INSERT INTO `pcd` VALUES ('3461', '其他', 'd', '3456');
INSERT INTO `pcd` VALUES ('3462', '固原', 'c', '3442');
INSERT INTO `pcd` VALUES ('3463', '原州区', 'd', '3462');
INSERT INTO `pcd` VALUES ('3464', '西吉县', 'd', '3462');
INSERT INTO `pcd` VALUES ('3465', '隆德县', 'd', '3462');
INSERT INTO `pcd` VALUES ('3466', '泾源县', 'd', '3462');
INSERT INTO `pcd` VALUES ('3467', '彭阳县', 'd', '3462');
INSERT INTO `pcd` VALUES ('3468', '其他', 'd', '3462');
INSERT INTO `pcd` VALUES ('3469', '中卫', 'c', '3442');
INSERT INTO `pcd` VALUES ('3470', '沙坡头区', 'd', '3469');
INSERT INTO `pcd` VALUES ('3471', '中宁县', 'd', '3469');
INSERT INTO `pcd` VALUES ('3472', '海原县', 'd', '3469');
INSERT INTO `pcd` VALUES ('3473', '其他', 'd', '3469');
INSERT INTO `pcd` VALUES ('3474', '其他', 'c', '3442');
INSERT INTO `pcd` VALUES ('3475', '其他', 'd', '3474');
INSERT INTO `pcd` VALUES ('3476', '新疆', 'p', null);
INSERT INTO `pcd` VALUES ('3477', '乌鲁木齐', 'c', '3476');
INSERT INTO `pcd` VALUES ('3478', '天山区', 'd', '3477');
INSERT INTO `pcd` VALUES ('3479', '沙依巴克区', 'd', '3477');
INSERT INTO `pcd` VALUES ('3480', '新市区', 'd', '3477');
INSERT INTO `pcd` VALUES ('3481', '水磨沟区', 'd', '3477');
INSERT INTO `pcd` VALUES ('3482', '头屯河区', 'd', '3477');
INSERT INTO `pcd` VALUES ('3483', '达坂城区', 'd', '3477');
INSERT INTO `pcd` VALUES ('3484', '东山区', 'd', '3477');
INSERT INTO `pcd` VALUES ('3485', '乌鲁木齐县', 'd', '3477');
INSERT INTO `pcd` VALUES ('3486', '其他', 'd', '3477');
INSERT INTO `pcd` VALUES ('3487', '克拉玛依', 'c', '3476');
INSERT INTO `pcd` VALUES ('3488', '克拉玛依区', 'd', '3487');
INSERT INTO `pcd` VALUES ('3489', '独山子区', 'd', '3487');
INSERT INTO `pcd` VALUES ('3490', '白碱滩区', 'd', '3487');
INSERT INTO `pcd` VALUES ('3491', '乌尔禾区', 'd', '3487');
INSERT INTO `pcd` VALUES ('3492', '其他', 'd', '3487');
INSERT INTO `pcd` VALUES ('3493', '吐鲁番地区', 'c', '3476');
INSERT INTO `pcd` VALUES ('3494', '吐鲁番市', 'd', '3493');
INSERT INTO `pcd` VALUES ('3495', '托克逊县', 'd', '3493');
INSERT INTO `pcd` VALUES ('3496', '鄯善县', 'd', '3493');
INSERT INTO `pcd` VALUES ('3497', '其他', 'd', '3493');
INSERT INTO `pcd` VALUES ('3498', '哈密地区', 'c', '3476');
INSERT INTO `pcd` VALUES ('3499', '哈密市', 'd', '3498');
INSERT INTO `pcd` VALUES ('3500', '伊吾县', 'd', '3498');
INSERT INTO `pcd` VALUES ('3501', '巴里坤哈萨克自治县', 'd', '3498');
INSERT INTO `pcd` VALUES ('3502', '其他', 'd', '3498');
INSERT INTO `pcd` VALUES ('3503', '和田地区', 'c', '3476');
INSERT INTO `pcd` VALUES ('3504', '和田市', 'd', '3503');
INSERT INTO `pcd` VALUES ('3505', '和田县', 'd', '3503');
INSERT INTO `pcd` VALUES ('3506', '洛浦县', 'd', '3503');
INSERT INTO `pcd` VALUES ('3507', '民丰县', 'd', '3503');
INSERT INTO `pcd` VALUES ('3508', '皮山县', 'd', '3503');
INSERT INTO `pcd` VALUES ('3509', '策勒县', 'd', '3503');
INSERT INTO `pcd` VALUES ('3510', '于田县', 'd', '3503');
INSERT INTO `pcd` VALUES ('3511', '墨玉县', 'd', '3503');
INSERT INTO `pcd` VALUES ('3512', '其他', 'd', '3503');
INSERT INTO `pcd` VALUES ('3513', '阿克苏地区', 'c', '3476');
INSERT INTO `pcd` VALUES ('3514', '阿克苏市', 'd', '3513');
INSERT INTO `pcd` VALUES ('3515', '温宿县', 'd', '3513');
INSERT INTO `pcd` VALUES ('3516', '沙雅县', 'd', '3513');
INSERT INTO `pcd` VALUES ('3517', '拜城县', 'd', '3513');
INSERT INTO `pcd` VALUES ('3518', '阿瓦提县', 'd', '3513');
INSERT INTO `pcd` VALUES ('3519', '库车县', 'd', '3513');
INSERT INTO `pcd` VALUES ('3520', '柯坪县', 'd', '3513');
INSERT INTO `pcd` VALUES ('3521', '新和县', 'd', '3513');
INSERT INTO `pcd` VALUES ('3522', '乌什县', 'd', '3513');
INSERT INTO `pcd` VALUES ('3523', '其他', 'd', '3513');
INSERT INTO `pcd` VALUES ('3524', '喀什地区', 'c', '3476');
INSERT INTO `pcd` VALUES ('3525', '喀什市', 'd', '3524');
INSERT INTO `pcd` VALUES ('3526', '巴楚县', 'd', '3524');
INSERT INTO `pcd` VALUES ('3527', '泽普县', 'd', '3524');
INSERT INTO `pcd` VALUES ('3528', '伽师县', 'd', '3524');
INSERT INTO `pcd` VALUES ('3529', '叶城县', 'd', '3524');
INSERT INTO `pcd` VALUES ('3530', '岳普湖县', 'd', '3524');
INSERT INTO `pcd` VALUES ('3531', '疏勒县', 'd', '3524');
INSERT INTO `pcd` VALUES ('3532', '麦盖提县', 'd', '3524');
INSERT INTO `pcd` VALUES ('3533', '英吉沙县', 'd', '3524');
INSERT INTO `pcd` VALUES ('3534', '莎车县', 'd', '3524');
INSERT INTO `pcd` VALUES ('3535', '疏附县', 'd', '3524');
INSERT INTO `pcd` VALUES ('3536', '塔什库尔干塔吉克自治县', 'd', '3524');
INSERT INTO `pcd` VALUES ('3537', '其他', 'd', '3524');
INSERT INTO `pcd` VALUES ('3538', '克孜勒苏柯尔克孜自治州', 'c', '3476');
INSERT INTO `pcd` VALUES ('3539', '阿图什市', 'd', '3538');
INSERT INTO `pcd` VALUES ('3540', '阿合奇县', 'd', '3538');
INSERT INTO `pcd` VALUES ('3541', '乌恰县', 'd', '3538');
INSERT INTO `pcd` VALUES ('3542', '阿克陶县', 'd', '3538');
INSERT INTO `pcd` VALUES ('3543', '其他', 'd', '3538');
INSERT INTO `pcd` VALUES ('3544', '巴音郭楞蒙古自治州', 'c', '3476');
INSERT INTO `pcd` VALUES ('3545', '库尔勒市', 'd', '3544');
INSERT INTO `pcd` VALUES ('3546', '和静县', 'd', '3544');
INSERT INTO `pcd` VALUES ('3547', '尉犁县', 'd', '3544');
INSERT INTO `pcd` VALUES ('3548', '和硕县', 'd', '3544');
INSERT INTO `pcd` VALUES ('3549', '且末县', 'd', '3544');
INSERT INTO `pcd` VALUES ('3550', '博湖县', 'd', '3544');
INSERT INTO `pcd` VALUES ('3551', '轮台县', 'd', '3544');
INSERT INTO `pcd` VALUES ('3552', '若羌县', 'd', '3544');
INSERT INTO `pcd` VALUES ('3553', '焉耆回族自治县', 'd', '3544');
INSERT INTO `pcd` VALUES ('3554', '其他', 'd', '3544');
INSERT INTO `pcd` VALUES ('3555', '昌吉回族自治州', 'c', '3476');
INSERT INTO `pcd` VALUES ('3556', '昌吉市', 'd', '3555');
INSERT INTO `pcd` VALUES ('3557', '阜康市', 'd', '3555');
INSERT INTO `pcd` VALUES ('3558', '奇台县', 'd', '3555');
INSERT INTO `pcd` VALUES ('3559', '玛纳斯县', 'd', '3555');
INSERT INTO `pcd` VALUES ('3560', '吉木萨尔县', 'd', '3555');
INSERT INTO `pcd` VALUES ('3561', '呼图壁县', 'd', '3555');
INSERT INTO `pcd` VALUES ('3562', '木垒哈萨克自治县', 'd', '3555');
INSERT INTO `pcd` VALUES ('3563', '米泉市', 'd', '3555');
INSERT INTO `pcd` VALUES ('3564', '其他', 'd', '3555');
INSERT INTO `pcd` VALUES ('3565', '博尔塔拉蒙古自治州', 'c', '3476');
INSERT INTO `pcd` VALUES ('3566', '博乐市', 'd', '3565');
INSERT INTO `pcd` VALUES ('3567', '精河县', 'd', '3565');
INSERT INTO `pcd` VALUES ('3568', '温泉县', 'd', '3565');
INSERT INTO `pcd` VALUES ('3569', '其他', 'd', '3565');
INSERT INTO `pcd` VALUES ('3570', '石河子', 'c', '3476');
INSERT INTO `pcd` VALUES ('3571', '石河子', 'd', '3570');
INSERT INTO `pcd` VALUES ('3572', '阿拉尔', 'c', '3476');
INSERT INTO `pcd` VALUES ('3573', '阿拉尔', 'd', '3572');
INSERT INTO `pcd` VALUES ('3574', '图木舒克', 'c', '3476');
INSERT INTO `pcd` VALUES ('3575', '图木舒克', 'd', '3574');
INSERT INTO `pcd` VALUES ('3576', '五家渠', 'c', '3476');
INSERT INTO `pcd` VALUES ('3577', '五家渠', 'd', '3576');
INSERT INTO `pcd` VALUES ('3578', '伊犁哈萨克自治州', 'c', '3476');
INSERT INTO `pcd` VALUES ('3579', '伊宁市', 'd', '3578');
INSERT INTO `pcd` VALUES ('3580', '奎屯市', 'd', '3578');
INSERT INTO `pcd` VALUES ('3581', '伊宁县', 'd', '3578');
INSERT INTO `pcd` VALUES ('3582', '特克斯县', 'd', '3578');
INSERT INTO `pcd` VALUES ('3583', '尼勒克县', 'd', '3578');
INSERT INTO `pcd` VALUES ('3584', '昭苏县', 'd', '3578');
INSERT INTO `pcd` VALUES ('3585', '新源县', 'd', '3578');
INSERT INTO `pcd` VALUES ('3586', '霍城县', 'd', '3578');
INSERT INTO `pcd` VALUES ('3587', '巩留县', 'd', '3578');
INSERT INTO `pcd` VALUES ('3588', '察布查尔锡伯自治县', 'd', '3578');
INSERT INTO `pcd` VALUES ('3589', '塔城地区', 'd', '3578');
INSERT INTO `pcd` VALUES ('3590', '阿勒泰地区', 'd', '3578');
INSERT INTO `pcd` VALUES ('3591', '其他', 'd', '3578');
INSERT INTO `pcd` VALUES ('3592', '其他', 'c', '3476');
INSERT INTO `pcd` VALUES ('3593', '其他', 'd', '3592');
INSERT INTO `pcd` VALUES ('3594', '台湾', 'p', null);
INSERT INTO `pcd` VALUES ('3595', '台湾', 'c', '3594');
INSERT INTO `pcd` VALUES ('3596', '台北市', 'd', '3595');
INSERT INTO `pcd` VALUES ('3597', '高雄市', 'd', '3595');
INSERT INTO `pcd` VALUES ('3598', '台北县', 'd', '3595');
INSERT INTO `pcd` VALUES ('3599', '桃园县', 'd', '3595');
INSERT INTO `pcd` VALUES ('3600', '新竹县', 'd', '3595');
INSERT INTO `pcd` VALUES ('3601', '苗栗县', 'd', '3595');
INSERT INTO `pcd` VALUES ('3602', '台中县', 'd', '3595');
INSERT INTO `pcd` VALUES ('3603', '彰化县', 'd', '3595');
INSERT INTO `pcd` VALUES ('3604', '南投县', 'd', '3595');
INSERT INTO `pcd` VALUES ('3605', '云林县', 'd', '3595');
INSERT INTO `pcd` VALUES ('3606', '嘉义县', 'd', '3595');
INSERT INTO `pcd` VALUES ('3607', '台南县', 'd', '3595');
INSERT INTO `pcd` VALUES ('3608', '高雄县', 'd', '3595');
INSERT INTO `pcd` VALUES ('3609', '屏东县', 'd', '3595');
INSERT INTO `pcd` VALUES ('3610', '宜兰县', 'd', '3595');
INSERT INTO `pcd` VALUES ('3611', '花莲县', 'd', '3595');
INSERT INTO `pcd` VALUES ('3612', '台东县', 'd', '3595');
INSERT INTO `pcd` VALUES ('3613', '澎湖县', 'd', '3595');
INSERT INTO `pcd` VALUES ('3614', '基隆市', 'd', '3595');
INSERT INTO `pcd` VALUES ('3615', '新竹市', 'd', '3595');
INSERT INTO `pcd` VALUES ('3616', '台中市', 'd', '3595');
INSERT INTO `pcd` VALUES ('3617', '嘉义市', 'd', '3595');
INSERT INTO `pcd` VALUES ('3618', '台南市', 'd', '3595');
INSERT INTO `pcd` VALUES ('3619', '其他', 'd', '3595');
INSERT INTO `pcd` VALUES ('3620', '其他', 'c', '3594');
INSERT INTO `pcd` VALUES ('3621', '其他', 'd', '3620');
INSERT INTO `pcd` VALUES ('3622', '澳门', 'p', null);
INSERT INTO `pcd` VALUES ('3623', '澳门', 'c', '3622');
INSERT INTO `pcd` VALUES ('3624', '花地玛堂区', 'd', '3623');
INSERT INTO `pcd` VALUES ('3625', '圣安多尼堂区', 'd', '3623');
INSERT INTO `pcd` VALUES ('3626', '大堂区', 'd', '3623');
INSERT INTO `pcd` VALUES ('3627', '望德堂区', 'd', '3623');
INSERT INTO `pcd` VALUES ('3628', '风顺堂区', 'd', '3623');
INSERT INTO `pcd` VALUES ('3629', '嘉模堂区', 'd', '3623');
INSERT INTO `pcd` VALUES ('3630', '圣方济各堂区', 'd', '3623');
INSERT INTO `pcd` VALUES ('3631', '路凼', 'd', '3623');
INSERT INTO `pcd` VALUES ('3632', '其他', 'd', '3623');
INSERT INTO `pcd` VALUES ('3633', '香港', 'p', null);
INSERT INTO `pcd` VALUES ('3634', '香港', 'c', '3633');
INSERT INTO `pcd` VALUES ('3635', '中西区', 'd', '3634');
INSERT INTO `pcd` VALUES ('3636', '湾仔区', 'd', '3634');
INSERT INTO `pcd` VALUES ('3637', '东区', 'd', '3634');
INSERT INTO `pcd` VALUES ('3638', '南区', 'd', '3634');
INSERT INTO `pcd` VALUES ('3639', '深水埗区', 'd', '3634');
INSERT INTO `pcd` VALUES ('3640', '油尖旺区', 'd', '3634');
INSERT INTO `pcd` VALUES ('3641', '九龙城区', 'd', '3634');
INSERT INTO `pcd` VALUES ('3642', '黄大仙区', 'd', '3634');
INSERT INTO `pcd` VALUES ('3643', '观塘区', 'd', '3634');
INSERT INTO `pcd` VALUES ('3644', '北区', 'd', '3634');
INSERT INTO `pcd` VALUES ('3645', '大埔区', 'd', '3634');
INSERT INTO `pcd` VALUES ('3646', '沙田区', 'd', '3634');
INSERT INTO `pcd` VALUES ('3647', '西贡区', 'd', '3634');
INSERT INTO `pcd` VALUES ('3648', '元朗区', 'd', '3634');
INSERT INTO `pcd` VALUES ('3649', '屯门区', 'd', '3634');
INSERT INTO `pcd` VALUES ('3650', '荃湾区', 'd', '3634');
INSERT INTO `pcd` VALUES ('3651', '葵青区', 'd', '3634');
INSERT INTO `pcd` VALUES ('3652', '离岛区', 'd', '3634');
INSERT INTO `pcd` VALUES ('3653', '其他', 'd', '3634');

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
-- Records of sys_perm
-- ----------------------------
INSERT INTO `sys_perm` VALUES ('876708082437197920', '876708082437197910', 'sysUser.view', '查看用户', '0');
INSERT INTO `sys_perm` VALUES ('876708082437197921', '876708082437197910', 'sysUser.edit', '编辑用户', '0');
INSERT INTO `sys_perm` VALUES ('876708082437197922', '876708082437197910', 'sysUser.del', '删除用户', '0');
INSERT INTO `sys_perm` VALUES ('876708082437197923', '876708082437197911', 'sysRole.view', '查看角色', '0');
INSERT INTO `sys_perm` VALUES ('876708082437197924', '876708082437197911', 'sysRole.edit', '更新角色', '0');
INSERT INTO `sys_perm` VALUES ('876708082437197925', '876708082437197911', 'sysRole.del', '删除角色', '0');
INSERT INTO `sys_perm` VALUES ('1012573379300782082', '112573379300782085', 'Org.view', '查看组织', '0');
INSERT INTO `sys_perm` VALUES ('1012573379300782083', '112573379300782085', 'Org.edit', '编辑组织', '0');
INSERT INTO `sys_perm` VALUES ('1012573379300782084', '112573379300782085', 'Org.del', '删除组织', '0');
INSERT INTO `sys_perm` VALUES ('1012573379300782088', '112573379300782088', 'eav.view', '新建自定义表单', '0');
INSERT INTO `sys_perm` VALUES ('1012573379300782089', '112573379300782088', 'eav.del', '删除自定义表单', '0');
INSERT INTO `sys_perm` VALUES ('1012573379300782090', '112573379300782088', 'eav.edit', '编辑自定义表单', '0');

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
-- Records of sys_perm_group
-- ----------------------------
INSERT INTO `sys_perm_group` VALUES ('100000000000000001', '100000000000000001', null, 'root', '权限管理');
INSERT INTO `sys_perm_group` VALUES ('112573379300782085', '100000000000000001', '100000000000000001', 'Org.management', '组织管理');
INSERT INTO `sys_perm_group` VALUES ('112573379300782088', '100000000000000001', '100000000000000001', 'EAV.management', '自定义表单管理');
INSERT INTO `sys_perm_group` VALUES ('876708082437197910', '100000000000000001', '100000000000000001', 'sysUser.management', '用户管理');
INSERT INTO `sys_perm_group` VALUES ('876708082437197911', '100000000000000001', '100000000000000001', 'sysRole.management', '角色管理');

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
-- Records of sys_role
-- ----------------------------
INSERT INTO `sys_role` VALUES ('876708082437197826', '100000000000000001', '1', '0', '超级管理员', 'administrator', '1', '1');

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
-- Records of sys_role_perm
-- ----------------------------
INSERT INTO `sys_role_perm` VALUES ('876708082437197932', '876708082437197920', '876708082437197826');
INSERT INTO `sys_role_perm` VALUES ('876708082437197933', '876708082437197921', '876708082437197826');
INSERT INTO `sys_role_perm` VALUES ('876708082437197934', '876708082437197922', '876708082437197826');
INSERT INTO `sys_role_perm` VALUES ('876708082437197935', '876708082437197923', '876708082437197826');
INSERT INTO `sys_role_perm` VALUES ('876708082437197936', '876708082437197924', '876708082437197826');
INSERT INTO `sys_role_perm` VALUES ('876708082437197937', '876708082437197925', '876708082437197826');
INSERT INTO `sys_role_perm` VALUES ('876708082437197938', '1012573379300782082', '876708082437197826');
INSERT INTO `sys_role_perm` VALUES ('876708082437197939', '1012573379300782083', '876708082437197826');
INSERT INTO `sys_role_perm` VALUES ('876708082437197940', '1012573379300782084', '876708082437197826');
INSERT INTO `sys_role_perm` VALUES ('876708082437197941', '1012573379300782088', '876708082437197826');
INSERT INTO `sys_role_perm` VALUES ('876708082437197942', '1012573379300782089', '876708082437197826');
INSERT INTO `sys_role_perm` VALUES ('876708082437197943', '1012573379300782090', '876708082437197826');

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
-- Records of sys_role_perm_group
-- ----------------------------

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
-- Records of sys_user_role
-- ----------------------------
INSERT INTO `sys_user_role` VALUES ('876708082437197830', '876708082437197827', '876708082437197826');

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
-- Records of t_config_field
-- ----------------------------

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
-- Records of t_config_field_group
-- ----------------------------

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
-- Records of t_config_field_item
-- ----------------------------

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
-- Records of t_config_global
-- ----------------------------
INSERT INTO `t_config_global` VALUES ('1', 'zh', '1', '100000000000000010');
INSERT INTO `t_config_global` VALUES ('2', 'en', '0', '100000000000000010');
INSERT INTO `t_config_global` VALUES ('3', 'zh', '1', '100000000000000001');
INSERT INTO `t_config_global` VALUES ('4', 'en', '0', '100000000000000001');

-- ----------------------------
-- Table structure for t_eav_attribute
-- ----------------------------
DROP TABLE IF EXISTS `t_eav_attribute`;
CREATE TABLE `t_eav_attribute` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键id',
  `entity_id` bigint(20) NOT NULL COMMENT '实体类ID',
  `attribute_name` varchar(50) NOT NULL COMMENT '属性名称',
  `field_name` varchar(50) NOT NULL COMMENT '字段名',
  `field_type` varchar(50) NOT NULL COMMENT '类型',
  PRIMARY KEY (`id`),
  UNIQUE KEY `attribute_name` (`attribute_name`,`entity_id`),
  KEY `entity_id` (`entity_id`),
  CONSTRAINT `t_eav_attribute_ibfk_1` FOREIGN KEY (`entity_id`) REFERENCES `t_eav_entity` (`id`) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8;

-- ----------------------------
-- Records of t_eav_attribute
-- ----------------------------

-- ----------------------------
-- Table structure for t_eav_config
-- ----------------------------
DROP TABLE IF EXISTS `t_eav_config`;
CREATE TABLE `t_eav_config` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `title` varchar(50) NOT NULL COMMENT '表单名',
  `config` text COMMENT '表单配置',
  `origin_config` text COMMENT '画布配置',
  `entity_id` bigint(20) NOT NULL COMMENT '实体类ID',
  `org_id` bigint(20) NOT NULL COMMENT '所属部门id',
  PRIMARY KEY (`id`),
  UNIQUE KEY `title` (`title`,`org_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8;

-- ----------------------------
-- Records of t_eav_config
-- ----------------------------

-- ----------------------------
-- Table structure for t_eav_entity
-- ----------------------------
DROP TABLE IF EXISTS `t_eav_entity`;
CREATE TABLE `t_eav_entity` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `entity_name` varchar(50) NOT NULL,
  `table_name` varchar(255) DEFAULT NULL,
  `org_id` bigint(20) NOT NULL COMMENT '所属部门id',
  `org_tag` varchar(100) DEFAULT NULL COMMENT '隔离标识',
  `name` varchar(50) NOT NULL COMMENT '实体名称',
  `note` varchar(200) DEFAULT NULL COMMENT '实体描述',
  PRIMARY KEY (`id`),
  UNIQUE KEY `entity_name` (`entity_name`,`org_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8;

-- ----------------------------
-- Records of t_eav_entity
-- ----------------------------

-- ----------------------------
-- Table structure for t_eav_value
-- ----------------------------
DROP TABLE IF EXISTS `t_eav_value`;
CREATE TABLE `t_eav_value` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键id',
  `row_id` bigint(20) NOT NULL COMMENT '行数，确定同一个实体的所有属性的值的同一条记录',
  `attribute_id` bigint(20) NOT NULL,
  `attribute_value` varchar(255) DEFAULT NULL COMMENT '长字符串为 varchar(255)',
  PRIMARY KEY (`id`),
  UNIQUE KEY `row_id` (`row_id`,`attribute_id`),
  KEY `attribute_id` (`attribute_id`),
  CONSTRAINT `t_eav_value_ibfk_1` FOREIGN KEY (`attribute_id`) REFERENCES `t_eav_attribute` (`id`) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8;

-- ----------------------------
-- Records of t_eav_value
-- ----------------------------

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
-- Records of t_operation_log
-- ----------------------------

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
-- Records of t_org_user_relation
-- ----------------------------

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
-- Records of t_server_org
-- ----------------------------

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
-- Records of t_stock_images
-- ----------------------------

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
-- Records of t_stock_tag
-- ----------------------------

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
-- Records of t_stock_tag_relation
-- ----------------------------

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
-- Records of t_sys_org
-- ----------------------------
INSERT INTO `t_sys_org` VALUES ('100000000000000001', null, '可圈点科技有限公司 ', 'A1', '广州可圈点信息科技有限公司', '1', '1', '8', '总公司', 'NORMAL', '0', '2020-09-12 10:53:36', null);
INSERT INTO `t_sys_org` VALUES ('100000000000000030', '100000000000000001', '汉家影院广告管理平台 ', 'System', '汉家影院广告管理平台', '2', '2', '7', '总公司', 'NORMAL', '0', '2020-09-12 10:53:36', null);
INSERT INTO `t_sys_org` VALUES ('100000000000000040', '100000000000000030', '广告主 ', 'Advertiser', '广告主', '3', '3', '4', '总公司', 'NORMAL', '0', '2020-09-12 10:53:36', null);
INSERT INTO `t_sys_org` VALUES ('100000000000000050', '100000000000000030', '各大影线 ', 'Cinema', '各大影线', '3', '5', '6', '总公司', 'NORMAL', '0', '2020-09-12 10:53:36', null);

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
-- Records of t_sys_position
-- ----------------------------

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
-- Records of t_sys_user
-- ----------------------------
INSERT INTO `t_sys_user` VALUES ('876708082437197827', '', 'admin', '100000000000000001', null, 'b5106d36993ba6afd2b5b99e3e46e1af', 'p683b', '管理员', '1997-05-05 00:00:00', '2', 'admin@kequandian.net', '0', '18200000000', '1', '2020-09-12 10:53:36', '1', '1', '0', '0', '101', null, '0');
INSERT INTO `t_sys_user` VALUES ('876708082437197829', '', 'inspector', '100000000000000001', null, 'cf9bfbe6278fa75794d517a0e36d9263', 'ixki5', '观察者', '1997-05-05 00:00:00', '2', 'inspector@kequandian.net', '0', '18200000001', '1', '2020-09-12 10:53:36', '1', '1', '0', '0', '102', null, '0');
INSERT INTO `t_sys_user` VALUES ('876708082437197830', '', 'admin', '100000000000000010', null, 'b5106d36993ba6afd2b5b99e3e46e1af', 'p683b', '管理员', '1997-05-05 00:00:00', '2', 'admin10@kequandian.net', '0', '18200000003', '1', '2020-09-12 10:53:36', '1', '1', '0', '0', '101', null, '0');
INSERT INTO `t_sys_user` VALUES ('876708082437197831', '', 'inspector', '100000000000000010', null, 'cf9bfbe6278fa75794d517a0e36d9263', 'ixki5', '观察者', '1997-05-05 00:00:00', '2', 'inspector10@kequandian.net', '0', '18200000004', '1', '2020-09-12 10:53:36', '1', '1', '0', '0', '102', null, '0');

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

-- ----------------------------
-- Records of t_tenant
-- ----------------------------
