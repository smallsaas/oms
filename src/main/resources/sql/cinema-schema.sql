SET FOREIGN_KEY_CHECKS=0;

DROP TABLE IF EXISTS `ca_film`;
CREATE TABLE `ca_film` (
  `id` bigint(20) NOT NULL,
  `org_id` bigint(20) DEFAULT NULL COMMENT '鎵�灞炵粍缁嘔D',
  `org_tag` varchar(100) DEFAULT NULL COMMENT '缁勭粐鏍囧織',
  `name` varchar(255) NOT NULL COMMENT '褰辩墖鍚嶇О',
  `manufacture_areas` varchar(255) NOT NULL COMMENT '鍑哄搧鍦板尯',
  `cover` varchar(255) NOT NULL COMMENT '褰辩墖灏侀潰',
  `producer` varchar(255) NOT NULL COMMENT '褰辩墖鍑哄搧鏂�',
  `film_code` varchar(50) NOT NULL COMMENT '褰辩墖缂栧彿',
  `created_time` datetime DEFAULT CURRENT_TIMESTAMP,
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8;

DROP TABLE IF EXISTS `ca_film_schedule`;
CREATE TABLE `ca_film_schedule` (
  `id` bigint(20) NOT NULL,
  `org_id` bigint(20) DEFAULT NULL COMMENT '鎵�灞炵粍缁嘔D',
  `org_tag` varchar(100) DEFAULT NULL COMMENT '缁勭粐鏍囧織',
  `film_id` bigint(20) NOT NULL COMMENT '褰辩墖id',
  `film_name` varchar(100) NOT NULL COMMENT '褰辩墖鍚嶇О',
  `manufacture_areas` varchar(255) NOT NULL COMMENT '鍑哄搧鍦板尯',
  `producer` varchar(255) NOT NULL COMMENT '褰辩墖鍑哄搧鏂�',
  `film_start_time` datetime DEFAULT NULL COMMENT '鎾斁寮�濮嬫椂闂�',
  `film_end_time` datetime DEFAULT NULL COMMENT '鎾斁缁撴潫鏃堕棿',
  `status` varchar(50) NOT NULL COMMENT '涓婃槧鐘舵�侊紙鏈笂鏄狅紝涓婃槧涓紝宸蹭笂鏄狅級',
  `created_time` datetime DEFAULT CURRENT_TIMESTAMP,
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '鏇存柊鏃堕棿',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8;

DROP TABLE IF EXISTS `ca_planning_material`;
CREATE TABLE `ca_planning_material` (
  `id` bigint(20) NOT NULL,
  `org_id` bigint(20) DEFAULT NULL COMMENT '鎵�灞炵粍缁嘔D',
  `org_tag` varchar(100) DEFAULT NULL COMMENT '缁勭粐鏍囧織',
  `name` varchar(255) DEFAULT NULL COMMENT '绱犳潗鍚嶇О',
  `file_url` varchar(255) DEFAULT NULL COMMENT '绱犳潗url',
  `del_flag` char(1) DEFAULT NULL COMMENT '鍒犻櫎鐘舵�侊紙0-鏈垹闄わ紝1-宸插垹闄わ級',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP,
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP,
  `note` text COMMENT '璇存槑 澶囨敞',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8;

DROP TABLE IF EXISTS `ca_planning_order`;
CREATE TABLE `ca_planning_order` (
  `id` bigint(20) NOT NULL,
  `org_id` bigint(20) DEFAULT NULL COMMENT '鎵�灞炵粍缁嘔D',
  `org_tag` varchar(100) DEFAULT NULL COMMENT '缁勭粐鏍囧織',
  `plan_id` bigint(20) NOT NULL COMMENT '骞垮憡璁″垝id',
  `order_number` varchar(255) NOT NULL COMMENT '璁㈠崟缂栧彿',
  `fee` decimal(10,2) DEFAULT NULL COMMENT '棰勮鏈�澶ч绠�',
  `status` varchar(50) DEFAULT NULL COMMENT '璁㈠崟鐘舵�侊紙鎵ц涓�佸凡浣滃簾銆佹墽琛屽畬姣曪級',
  `advertiser_id` bigint(20) NOT NULL COMMENT '骞垮憡涓籭d',
  `assistant_id` bigint(20) NOT NULL COMMENT '搴楀皬浜宨d',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8;

DROP TABLE IF EXISTS `ca_order_task`;
CREATE TABLE `ca_order_task` (
  `id` bigint(20) NOT NULL,
  `org_id` bigint(20) DEFAULT NULL COMMENT '鎵�灞炵粍缁嘔D',
  `org_tag` varchar(100) DEFAULT NULL COMMENT '缁勭粐鏍囧織',
  `planning_order_id` bigint(20) NOT NULL COMMENT '鎬昏鍗昳d',
  `task_number` varchar(255) DEFAULT NULL COMMENT '瀛愯鍗曠紪鍙�',
  `cinema_id` bigint(20) DEFAULT NULL COMMENT '褰遍櫌id',
  `status` varchar(50) DEFAULT NULL COMMENT '璁㈠崟鐘舵�侊紙寰呮姇鏀俱�佹姇鏀句腑銆佹姇鏀剧粨鏉熴�佸凡缁撴銆佸凡缁撶畻 锛�',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8;

DROP TABLE IF EXISTS `ca_order_task_history`;
CREATE TABLE `ca_order_task_history` (
  `id` bigint(20) NOT NULL,
  `order_task_id` bigint(20) NOT NULL COMMENT '瀛愯鍗昳d',
  `operator` bigint(20) DEFAULT NULL COMMENT '鎵ц浜篿d',
  `created_time` datetime DEFAULT CURRENT_TIMESTAMP,
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP,
  `film_name` varchar(100) DEFAULT NULL COMMENT '褰辩墖鍚�',
  `film_id` bigint(20) NOT NULL COMMENT '褰辩墖id',
  `from_film_start_date` datetime DEFAULT NULL COMMENT '鎺掓湡鎾斁寮�濮嬫棩鏈�',
  `from_film_end_date` datetime DEFAULT NULL COMMENT '鎺掓湡鎾斁缁撴潫鏃ユ湡',
  `to_film_start_date` datetime DEFAULT NULL COMMENT '鎺掓湡鎾斁寮�濮嬫棩鏈�',
  `to_film_end_date` datetime DEFAULT NULL COMMENT '鎺掓湡鎾斁缁撴潫鏃ユ湡',
  `from_duration` smallint(6) DEFAULT NULL COMMENT '骞垮憡鏃堕暱 // 绉�',
  `to_duration` smallint(6) DEFAULT NULL COMMENT '骞垮憡鏃堕暱 // 绉�',
  `from_round` smallint(6) DEFAULT NULL COMMENT '鍦烘',
  `to_round` smallint(6) DEFAULT NULL COMMENT '鍦烘',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8;

DROP TABLE IF EXISTS `ca_order_task_schedule`;
CREATE TABLE `ca_order_task_schedule` (
  `id` bigint(20) NOT NULL,
  `order_task_id` bigint(20) NOT NULL COMMENT '瀛愯鍗昳d',
  `film_name` varchar(100) DEFAULT NULL COMMENT '褰辩墖鍚�',
  `status` varchar(50) DEFAULT NULL COMMENT '褰辩墖鎶曟斁鐘舵�侊紙鏈姇鏀撅紝宸叉姇鏀撅紝宸叉嫆缁濓級',
  `film_start_date` datetime DEFAULT NULL COMMENT '鎺掓湡鎾斁寮�濮嬫棩鏈�',
  `film_end_date` datetime DEFAULT NULL COMMENT '鎺掓湡鎾斁缁撴潫鏃ユ湡',
  `round` smallint(6) DEFAULT NULL COMMENT '鍦烘 (姣忓ぉ)',
  `room_number` smallint(6) DEFAULT NULL COMMENT '褰卞巺鏁�',
  `cast_show_time` datetime DEFAULT NULL COMMENT '鎶曟斁鏃堕棿 // 鍏蜂綋鏃堕棿',
  `duration` smallint(6) DEFAULT NULL COMMENT '骞垮憡鏃堕暱 // 绉�',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8;

DROP TABLE IF EXISTS `ca_adverting_plan`;
CREATE TABLE `ca_adverting_plan` (
  `id` bigint(20) NOT NULL,
  `org_id` bigint(20) DEFAULT NULL COMMENT '鎵�灞炵粍缁嘔D',
  `org_tag` varchar(100) DEFAULT NULL COMMENT '缁勭粐鏍囧織',
  `advertiser_id` bigint(20) NOT NULL COMMENT '骞垮憡涓籭d',
  `assistant_id` bigint(20) NOT NULL COMMENT '搴楀皬浜宨d',
  `plan_number` varchar(50) NOT NULL COMMENT '璁″垝缂栧彿',
  `name` varchar(255) DEFAULT NULL COMMENT '骞垮憡鍚嶇О',
  `budget` decimal(10,2) DEFAULT NULL COMMENT '骞垮憡棰勭畻',
  `release_start_time` datetime DEFAULT NULL COMMENT '鎶曟斁寮�濮嬫棩鏈�',
  `release_end_time` datetime DEFAULT NULL COMMENT '鎶曟斁缁撴潫鏃ユ湡',
  `type` varchar(50) DEFAULT NULL COMMENT '骞垮憡绫诲瀷',
  `duration` varchar(50) DEFAULT NULL COMMENT '骞垮憡鏃堕暱',
  `district` varchar(255) DEFAULT NULL COMMENT '宸查�夊尯鍩�',
  `created_time` datetime DEFAULT CURRENT_TIMESTAMP,
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP,
  `note` text COMMENT '璇存槑 澶囨敞',
  `status` varchar(50) DEFAULT NULL COMMENT '骞垮憡璁″垝鐘舵�侊紙寰呭鏍搞�佸凡瀹℃牳銆佸凡涓嬪崟銆佸凡鎷掔粷锛�',
  `reason` text COMMENT '鎷掔粷鍘熷洜',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8;

DROP TABLE IF EXISTS `ca_plan_cinema`;
CREATE TABLE `ca_plan_cinema` (
  `id` bigint(20) NOT NULL,
  `plan_id` bigint(20) NOT NULL COMMENT '骞垮憡璁″垝id',
  `cinema_id` bigint(20) NOT NULL COMMENT '褰遍櫌id',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8;

DROP TABLE IF EXISTS `ca_plan_film`;
CREATE TABLE `ca_plan_film` (
  `id` bigint(20) NOT NULL,
  `plan_id` bigint(20) NOT NULL COMMENT '骞垮憡璁″垝id',
  `film_id` bigint(20) NOT NULL COMMENT '褰辩墖id',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8;

DROP TABLE IF EXISTS `ca_plan_material`;
CREATE TABLE `ca_plan_material` (
  `id` bigint(20) NOT NULL,
  `plan_id` bigint(20) NOT NULL COMMENT '骞垮憡璁″垝id',
  `material_id` bigint(20) DEFAULT NULL COMMENT '骞垮憡绱犳潗id',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP,
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP,
  `note` text COMMENT '璇存槑 澶囨敞',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8;












