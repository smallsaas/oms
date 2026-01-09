DROP TABLE IF EXISTS `t_account_order`;
CREATE TABLE `t_account_order` (
                                   `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键id',
                                   `user_id` bigint(20) NOT NULL COMMENT '用户userid',
                                   `org_id` bigint(20) DEFAULT NULL,
                                   `order_id` bigint(20) DEFAULT NULL COMMENT '订单id',
                                   `order_number` bigint(20) NOT NULL COMMENT '订单号',
                                   `price` decimal(8,2) NOT NULL COMMENT '价格',
                                   `deal_price` decimal(8,2) NOT NULL COMMENT '成交价格',
                                   `coins` decimal(8,2) DEFAULT NULL COMMENT '硬币',
                                   `profit` decimal(8,2) NOT NULL COMMENT '利润',
                                   `agent_id` bigint(20) DEFAULT NULL,
                                   `type` varchar(50) DEFAULT NULL COMMENT '弃用',
                                   `settlement` varchar(30) NOT NULL DEFAULT 'Unsettled' COMMENT '弃用 结算状态Unsettled - 未结算  Settled-已结算',
                                   `settlement_price` decimal(8,2) DEFAULT NULL COMMENT '弃用 结算金额',
                                   `settlement_time` datetime DEFAULT NULL COMMENT '弃用 结算时间',
                                   `product_name` varchar(200) DEFAULT NULL,
                                   `order_time` datetime DEFAULT NULL COMMENT '下单时间',
                                   `appid` varchar(50) DEFAULT NULL,
                                   `status` varchar(60) DEFAULT NULL,
                                   `goods_id` bigint(20) DEFAULT NULL,
                                   `product_id` bigint(20) DEFAULT NULL,
                                   `status_describe` varchar(100) DEFAULT NULL,
                                   `reference` varchar(100) DEFAULT NULL,
                                   `pre_storage_price` decimal(8,2) NOT NULL COMMENT '预存金额',
                                   PRIMARY KEY (`id`),
                                   UNIQUE KEY `order_number` (`order_number`)
) ENGINE=InnoDB AUTO_INCREMENT=21 DEFAULT CHARSET=utf8;

DROP TABLE IF EXISTS `t_account_product`;
CREATE TABLE `t_account_product` (
                                     `id` bigint(20) NOT NULL AUTO_INCREMENT,
                                     `name` varchar(50) DEFAULT NULL,
                                     `goods_id` bigint(20) DEFAULT NULL,
                                     `product_id` bigint(20) DEFAULT NULL,
                                     `monthly_fee` decimal(8,2) DEFAULT NULL,
                                     `full_name` varchar(200) DEFAULT NULL,
                                     `appid` varchar(50) DEFAULT NULL COMMENT 'appid 预留 与订单appid 同步',
                                     `org_id` bigint(20) DEFAULT NULL COMMENT '预留',
                                     PRIMARY KEY (`id`),
                                     UNIQUE KEY `goods_id` (`goods_id`),
                                     UNIQUE KEY `product_id` (`product_id`)
) ENGINE=InnoDB AUTO_INCREMENT=4 DEFAULT CHARSET=utf8;

-- 线下提现
DROP TABLE IF EXISTS `t_account_withdrawal_offline`;
CREATE TABLE `t_account_withdrawal_offline` (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `balance` decimal(10,2) DEFAULT NULL,
  `create_time` datetime DEFAULT NULL,
  `status` int(11) DEFAULT '0',
  `user_id` int(11) DEFAULT NULL,
  `note` varchar(500) DEFAULT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8;