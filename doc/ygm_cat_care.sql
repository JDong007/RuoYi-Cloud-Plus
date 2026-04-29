-- ----------------------------
-- Chat2DB export data , export time: 2026-04-27 15:47:55
-- ----------------------------
SET FOREIGN_KEY_CHECKS=0;
-- ----------------------------
-- Table structure for table ygm_adoption
-- ----------------------------
DROP TABLE IF EXISTS `ygm_adoption`;
CREATE TABLE `ygm_adoption` (
  `id` bigint unsigned NOT NULL AUTO_INCREMENT,
  `user_id` bigint unsigned NOT NULL COMMENT '送养用户',
  `cat_name` varchar(64) COLLATE utf8mb4_unicode_ci NOT NULL,
  `breed` varchar(64) COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  `age_month` smallint DEFAULT NULL COMMENT '年龄（月）',
  `gender` tinyint DEFAULT NULL,
  `health_status` tinyint DEFAULT NULL,
  `neuter_status` tinyint DEFAULT NULL,
  `photos` json DEFAULT NULL,
  `description` text COLLATE utf8mb4_unicode_ci,
  `adoption_requirements` varchar(500) COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  `reward_amount` decimal(10,2) DEFAULT NULL,
  `status` tinyint NOT NULL DEFAULT '1' COMMENT '1待领养 2已领养 3下架',
  `audit_status` tinyint NOT NULL DEFAULT '0' COMMENT '0待审 1通过 2拒绝',
  `created_at` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `updated_at` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  `deleted_at` datetime DEFAULT NULL,
  PRIMARY KEY (`id`),
  KEY `idx_user_id` (`user_id`),
  KEY `idx_status` (`status`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='送养信息表';

-- ----------------------------
-- Table structure for table ygm_adoption_apply
-- ----------------------------
DROP TABLE IF EXISTS `ygm_adoption_apply`;
CREATE TABLE `ygm_adoption_apply` (
  `id` bigint unsigned NOT NULL AUTO_INCREMENT,
  `adoption_id` bigint unsigned NOT NULL,
  `applicant_user_id` bigint unsigned NOT NULL,
  `housing_type` tinyint DEFAULT NULL COMMENT '住宅类型',
  `has_screen_windows` tinyint NOT NULL DEFAULT '0' COMMENT '是否有纱窗',
  `home_visit_video` varchar(512) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '家访视频URL',
  `extra_info` json DEFAULT NULL COMMENT '问卷扩展',
  `status` tinyint NOT NULL DEFAULT '0' COMMENT '0待审 1通过 2拒绝',
  `created_at` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `updated_at` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  PRIMARY KEY (`id`),
  KEY `idx_adoption` (`adoption_id`),
  KEY `idx_applicant` (`applicant_user_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='领养申请表';

-- ----------------------------
-- Table structure for table ygm_adoption_followup
-- ----------------------------
DROP TABLE IF EXISTS `ygm_adoption_followup`;
CREATE TABLE `ygm_adoption_followup` (
  `id` bigint unsigned NOT NULL AUTO_INCREMENT,
  `adoption_id` bigint unsigned NOT NULL,
  `apply_id` bigint unsigned DEFAULT NULL,
  `followup_day` smallint NOT NULL COMMENT '30/90/180',
  `due_date` date NOT NULL,
  `remind_sent` tinyint NOT NULL DEFAULT '0',
  `content` text COLLATE utf8mb4_unicode_ci,
  `completed_at` datetime DEFAULT NULL,
  `created_at` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP,
  PRIMARY KEY (`id`),
  KEY `idx_adoption` (`adoption_id`),
  KEY `idx_due` (`due_date`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='领养回访记录';

-- ----------------------------
-- Table structure for table ygm_ai_message
-- ----------------------------
DROP TABLE IF EXISTS `ygm_ai_message`;
CREATE TABLE `ygm_ai_message` (
  `id` bigint unsigned NOT NULL AUTO_INCREMENT,
  `session_id` varchar(64) COLLATE utf8mb4_unicode_ci NOT NULL,
  `role` tinyint NOT NULL COMMENT '1用户 2AI',
  `content` text COLLATE utf8mb4_unicode_ci,
  `visit_level` tinyint DEFAULT NULL COMMENT '1居家 2建议就诊 3立即就医',
  `related_hospital_id` bigint unsigned DEFAULT NULL,
  `related_product_ids` json DEFAULT NULL,
  `created_at` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP,
  PRIMARY KEY (`id`),
  KEY `idx_session` (`session_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='AI咨询消息';

-- ----------------------------
-- Table structure for table ygm_ai_report
-- ----------------------------
DROP TABLE IF EXISTS `ygm_ai_report`;
CREATE TABLE `ygm_ai_report` (
  `id` bigint unsigned NOT NULL AUTO_INCREMENT,
  `order_id` bigint unsigned NOT NULL,
  `generate_time` datetime NOT NULL COMMENT '报告生成时间',
  `highlight_moments` json DEFAULT NULL COMMENT '高光时刻数组',
  `abnormal_alerts` json DEFAULT NULL COMMENT '异常警报数组',
  `feeding_times` tinyint NOT NULL DEFAULT '0' COMMENT '喂食次数',
  `water_times` tinyint NOT NULL DEFAULT '0' COMMENT '换水次数',
  `litter_times` tinyint NOT NULL DEFAULT '0' COMMENT '清砂次数',
  `play_duration` smallint NOT NULL DEFAULT '0' COMMENT '陪玩时长（分钟）',
  `cat_mood` varchar(16) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT 'happy/normal/anxious',
  `created_at` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP,
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_order_id` (`order_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='AI巡检报告表（喵星云）';

-- ----------------------------
-- Table structure for table ygm_ai_score
-- ----------------------------
DROP TABLE IF EXISTS `ygm_ai_score`;
CREATE TABLE `ygm_ai_score` (
  `id` bigint unsigned NOT NULL AUTO_INCREMENT,
  `user_id` bigint unsigned NOT NULL,
  `cat_id` bigint unsigned DEFAULT NULL,
  `photo_url` varchar(512) COLLATE utf8mb4_unicode_ci NOT NULL,
  `appearance_score` tinyint DEFAULT NULL,
  `cuteness_score` tinyint DEFAULT NULL,
  `health_score` tinyint DEFAULT NULL,
  `activity_score` tinyint DEFAULT NULL,
  `overall_score` tinyint DEFAULT NULL,
  `breed_rank_hint` varchar(64) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '品种内排名提示',
  `report_card_url` varchar(512) COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  `compare_result` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  `created_at` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP,
  PRIMARY KEY (`id`),
  KEY `idx_user` (`user_id`),
  KEY `idx_cat` (`cat_id`)
) ENGINE=InnoDB AUTO_INCREMENT=6 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='AI猫咪评分记录';

-- ----------------------------
-- Table structure for table ygm_ai_session
-- ----------------------------
DROP TABLE IF EXISTS `ygm_ai_session`;
CREATE TABLE `ygm_ai_session` (
  `id` varchar(64) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '会话ID',
  `user_id` bigint unsigned NOT NULL,
  `cat_id` bigint unsigned DEFAULT NULL,
  `consult_type` tinyint NOT NULL DEFAULT '1' COMMENT '1问答 2症状自查 3饮食 4选品 5紧急',
  `created_at` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `updated_at` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  PRIMARY KEY (`id`),
  KEY `idx_user` (`user_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='AI咨询会话';

-- ----------------------------
-- Table structure for table ygm_cat_profile
-- ----------------------------
DROP TABLE IF EXISTS `ygm_cat_profile`;
CREATE TABLE `ygm_cat_profile` (
  `id` bigint unsigned NOT NULL AUTO_INCREMENT,
  `cat_no` varchar(32) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '猫咪编号',
  `user_id` bigint unsigned NOT NULL,
  `cat_name` varchar(64) COLLATE utf8mb4_unicode_ci NOT NULL,
  `avatar` varchar(512) COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  `avatar_oss_id` bigint unsigned DEFAULT NULL COMMENT '头像资源 OSS 主键（sys_oss.oss_id）',
  `breed` varchar(64) COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  `birthday` date DEFAULT NULL,
  `gender` tinyint NOT NULL DEFAULT '0' COMMENT '0未知 1公 2母',
  `weight` decimal(4,2) DEFAULT NULL COMMENT '体重kg',
  `color` varchar(64) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '毛色',
  `character_tags` json DEFAULT NULL,
  `is_neutered` tinyint NOT NULL DEFAULT '0',
  `neuter_date` date DEFAULT NULL,
  `health_status` tinyint NOT NULL DEFAULT '1' COMMENT '1健康 2亚健康 3生病',
  `medical_history` text COLLATE utf8mb4_unicode_ci,
  `diet_habits` varchar(512) COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  `emergency_notes` text COLLATE utf8mb4_unicode_ci,
  `card_style` tinyint NOT NULL DEFAULT '1' COMMENT '名片样式1-5',
  `is_public` tinyint NOT NULL DEFAULT '1' COMMENT '0私密 1公开',
  `view_count` int NOT NULL DEFAULT '0',
  `rub_count` int NOT NULL DEFAULT '0' COMMENT '被蹭次数',
  `relative_cat_id` bigint unsigned DEFAULT NULL COMMENT '猫亲家快捷关联（可选）',
  `created_at` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `updated_at` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  `deleted_at` datetime DEFAULT NULL,
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_cat_no` (`cat_no`),
  KEY `idx_user_id` (`user_id`),
  KEY `idx_is_public` (`is_public`),
  KEY `idx_cat_public` (`is_public`,`view_count`)
) ENGINE=InnoDB AUTO_INCREMENT=3 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='猫咪档案主表';

-- ----------------------------
-- Table structure for table ygm_cat_relative
-- ----------------------------
DROP TABLE IF EXISTS `ygm_cat_relative`;
CREATE TABLE `ygm_cat_relative` (
  `id` bigint unsigned NOT NULL AUTO_INCREMENT,
  `cat_id` bigint unsigned NOT NULL,
  `target_cat_id` bigint unsigned NOT NULL,
  `status` tinyint NOT NULL DEFAULT '0' COMMENT '0待确认 1已接受 2已拒绝',
  `created_at` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `updated_at` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_cat_pair` (`cat_id`,`target_cat_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='猫亲家关系表';

-- ----------------------------
-- Table structure for table ygm_cat_vaccine
-- ----------------------------
DROP TABLE IF EXISTS `ygm_cat_vaccine`;
CREATE TABLE `ygm_cat_vaccine` (
  `id` bigint unsigned NOT NULL AUTO_INCREMENT,
  `cat_id` bigint unsigned NOT NULL,
  `vaccine_name` varchar(64) COLLATE utf8mb4_unicode_ci NOT NULL,
  `vaccine_date` date NOT NULL,
  `next_date` date DEFAULT NULL,
  `hospital` varchar(128) COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  `remind_sent` tinyint NOT NULL DEFAULT '0',
  `created_at` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP,
  PRIMARY KEY (`id`),
  KEY `idx_cat_id` (`cat_id`),
  KEY `idx_next_date` (`next_date`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='疫苗记录表';

-- ----------------------------
-- Table structure for table ygm_cleaner_area
-- ----------------------------
DROP TABLE IF EXISTS `ygm_cleaner_area`;
CREATE TABLE `ygm_cleaner_area` (
  `id` bigint unsigned NOT NULL AUTO_INCREMENT,
  `cleaner_id` bigint unsigned NOT NULL COMMENT '喵洁士ID（ygm_cleaner_profile.id）',
  `province` varchar(32) COLLATE utf8mb4_unicode_ci NOT NULL,
  `city` varchar(32) COLLATE utf8mb4_unicode_ci NOT NULL,
  `district` varchar(32) COLLATE utf8mb4_unicode_ci NOT NULL,
  `street` varchar(64) COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  `center_longitude` decimal(10,6) NOT NULL COMMENT '区域中心经度',
  `center_latitude` decimal(10,6) NOT NULL COMMENT '区域中心纬度',
  `service_radius` int NOT NULL DEFAULT '5000' COMMENT '服务半径（米）',
  `created_at` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `updated_at` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  PRIMARY KEY (`id`),
  KEY `idx_cleaner_id` (`cleaner_id`),
  KEY `idx_location` (`center_longitude`,`center_latitude`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='喵洁士服务区域表';

-- ----------------------------
-- Table structure for table ygm_cleaner_income
-- ----------------------------
DROP TABLE IF EXISTS `ygm_cleaner_income`;
CREATE TABLE `ygm_cleaner_income` (
  `id` bigint unsigned NOT NULL AUTO_INCREMENT,
  `cleaner_id` bigint unsigned NOT NULL,
  `order_id` bigint unsigned DEFAULT NULL COMMENT '关联订单ID',
  `income_type` tinyint NOT NULL COMMENT '1订单收入 2奖励 3提现 4退款扣除',
  `amount` decimal(10,2) NOT NULL COMMENT '金额（正=收入，负=支出）',
  `balance` decimal(10,2) NOT NULL COMMENT '变动后余额',
  `remark` varchar(256) COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  `created_at` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP,
  PRIMARY KEY (`id`),
  KEY `idx_cleaner_id` (`cleaner_id`),
  KEY `idx_income_type` (`income_type`),
  KEY `idx_created_at` (`created_at`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='喵洁士收入明细表';

-- ----------------------------
-- Table structure for table ygm_cleaner_profile
-- ----------------------------
DROP TABLE IF EXISTS `ygm_cleaner_profile`;
CREATE TABLE `ygm_cleaner_profile` (
  `id` bigint unsigned NOT NULL AUTO_INCREMENT,
  `user_id` bigint unsigned NOT NULL COMMENT '关联用户ID',
  `mjs_no` varchar(32) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '喵洁士编号',
  `service_years` tinyint NOT NULL DEFAULT '0' COMMENT '养猫年限',
  `cat_types` varchar(64) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '擅长类型，逗号分隔',
  `has_first_aid` tinyint NOT NULL DEFAULT '0' COMMENT '是否有急救证书',
  `id_card_front_oss_id` bigint unsigned DEFAULT NULL COMMENT '身份证正面资源 OSS 主键（sys_oss.oss_id）',
  `id_card_back_oss_id` bigint unsigned DEFAULT NULL COMMENT '身份证反面资源 OSS 主键（sys_oss.oss_id）',
  `intro` text COLLATE utf8mb4_unicode_ci COMMENT '个人简介',
  `level` tinyint NOT NULL DEFAULT '1' COMMENT '等级 Lv1-Lv6',
  `level_name` varchar(32) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '等级名称',
  `total_orders` int NOT NULL DEFAULT '0' COMMENT '总接单数',
  `completed_orders` int NOT NULL DEFAULT '0' COMMENT '已完成订单数',
  `rating` decimal(3,1) NOT NULL DEFAULT '5.0' COMMENT '综合评分',
  `good_rate` decimal(5,2) NOT NULL DEFAULT '100.00' COMMENT '好评率（%）',
  `repurchase_rate` decimal(5,2) NOT NULL DEFAULT '0.00' COMMENT '复购率（%）',
  `deposit_amount` decimal(10,2) NOT NULL DEFAULT '0.00' COMMENT '保证金金额',
  `deposit_status` tinyint NOT NULL DEFAULT '0' COMMENT '0未缴 1已缴',
  `insurance_status` tinyint NOT NULL DEFAULT '0' COMMENT '0未购 1已购',
  `apply_status` tinyint NOT NULL DEFAULT '0' COMMENT '0未申请，1待审核 2培训中 3已通过 4拒绝',
  `status` tinyint NOT NULL DEFAULT '1' COMMENT '在线状态：0休息 1接单中',
  `created_at` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `updated_at` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  `deleted_at` datetime DEFAULT NULL,
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_user_id` (`user_id`),
  UNIQUE KEY `uk_mjs_no` (`mjs_no`),
  KEY `idx_level` (`level`),
  KEY `idx_rating` (`rating`),
  KEY `idx_apply_status` (`apply_status`)
) ENGINE=InnoDB AUTO_INCREMENT=15 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='喵洁士资料表';

-- ----------------------------
-- Table structure for table ygm_cleaner_schedule
-- ----------------------------
DROP TABLE IF EXISTS `ygm_cleaner_schedule`;
CREATE TABLE `ygm_cleaner_schedule` (
  `id` bigint unsigned NOT NULL AUTO_INCREMENT,
  `cleaner_id` bigint unsigned NOT NULL,
  `week_day` tinyint NOT NULL COMMENT '星期：1-7',
  `start_time` time NOT NULL COMMENT '可接单开始时间',
  `end_time` time NOT NULL COMMENT '可接单结束时间',
  `max_orders` tinyint NOT NULL DEFAULT '3' COMMENT '当日最大接单量',
  `is_available` tinyint NOT NULL DEFAULT '1' COMMENT '0不接单 1接单',
  `created_at` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `updated_at` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_cleaner_weekday` (`cleaner_id`,`week_day`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='喵洁士排班表';

-- ----------------------------
-- Table structure for table ygm_comment
-- ----------------------------
DROP TABLE IF EXISTS `ygm_comment`;
CREATE TABLE `ygm_comment` (
  `id` bigint unsigned NOT NULL AUTO_INCREMENT,
  `moment_id` bigint unsigned NOT NULL,
  `user_id` bigint unsigned NOT NULL,
  `parent_id` bigint unsigned DEFAULT NULL,
  `reply_to_user_id` bigint unsigned DEFAULT NULL,
  `content` varchar(500) COLLATE utf8mb4_unicode_ci NOT NULL,
  `created_at` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP,
  PRIMARY KEY (`id`),
  KEY `idx_moment_id` (`moment_id`),
  KEY `idx_parent_id` (`parent_id`),
  KEY `idx_user_id` (`user_id`)
) ENGINE=InnoDB AUTO_INCREMENT=3 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='评论表';

-- ----------------------------
-- Table structure for table ygm_evaluation
-- ----------------------------
DROP TABLE IF EXISTS `ygm_evaluation`;
CREATE TABLE `ygm_evaluation` (
  `id` bigint unsigned NOT NULL AUTO_INCREMENT,
  `order_id` bigint unsigned NOT NULL,
  `evaluator_id` bigint unsigned NOT NULL,
  `evaluatee_id` bigint unsigned NOT NULL,
  `evaluator_type` tinyint NOT NULL COMMENT '1铲屎官评喵洁士 2喵洁士评铲屎官',
  `service_quality` tinyint DEFAULT NULL,
  `punctuality` tinyint DEFAULT NULL,
  `professionalism` tinyint DEFAULT NULL,
  `care_attitude` tinyint DEFAULT NULL,
  `video_record` tinyint DEFAULT NULL,
  `communication` tinyint DEFAULT NULL,
  `environment` tinyint DEFAULT NULL,
  `description_match` tinyint DEFAULT NULL,
  `friendliness` tinyint DEFAULT NULL,
  `overall_rating` decimal(2,1) NOT NULL,
  `content` text COLLATE utf8mb4_unicode_ci,
  `tags` json DEFAULT NULL,
  `photos` json DEFAULT NULL,
  `is_anonymous` tinyint NOT NULL DEFAULT '0',
  `reply_content` text COLLATE utf8mb4_unicode_ci,
  `reply_time` datetime DEFAULT NULL,
  `appeal_reason` text COLLATE utf8mb4_unicode_ci,
  `appeal_status` tinyint DEFAULT NULL,
  `created_at` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `updated_at` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  `deleted_at` datetime DEFAULT NULL,
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_order_evaluator` (`order_id`,`evaluator_type`),
  KEY `idx_evaluatee_id` (`evaluatee_id`),
  KEY `idx_overall_rating` (`overall_rating`),
  KEY `idx_eval_created` (`created_at`,`overall_rating`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='评价表';

-- ----------------------------
-- Table structure for table ygm_feeding_point
-- ----------------------------
DROP TABLE IF EXISTS `ygm_feeding_point`;
CREATE TABLE `ygm_feeding_point` (
  `id` bigint unsigned NOT NULL AUTO_INCREMENT,
  `user_id` bigint unsigned NOT NULL COMMENT '上报用户',
  `location_name` varchar(100) COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  `address` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  `longitude` decimal(10,6) NOT NULL,
  `latitude` decimal(10,6) NOT NULL,
  `service_radius` int DEFAULT NULL,
  `photos` json DEFAULT NULL,
  `cat_count` int DEFAULT NULL,
  `is_neutered` tinyint DEFAULT NULL,
  `urgency_level` tinyint NOT NULL DEFAULT '1' COMMENT '1一般 2较急 3紧急',
  `heat_value` int NOT NULL DEFAULT '0',
  `created_at` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `updated_at` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  `deleted_at` datetime DEFAULT NULL,
  PRIMARY KEY (`id`),
  KEY `idx_loc` (`longitude`,`latitude`),
  KEY `idx_heat` (`heat_value`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='投喂点';

-- ----------------------------
-- Table structure for table ygm_follow
-- ----------------------------
DROP TABLE IF EXISTS `ygm_follow`;
CREATE TABLE `ygm_follow` (
  `id` bigint unsigned NOT NULL AUTO_INCREMENT,
  `user_id` bigint unsigned NOT NULL COMMENT '关注者',
  `follow_type` tinyint NOT NULL COMMENT '1用户 2猫咪',
  `target_id` bigint unsigned NOT NULL,
  `created_at` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP,
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_user_follow` (`user_id`,`follow_type`,`target_id`),
  KEY `idx_target` (`follow_type`,`target_id`)
) ENGINE=InnoDB AUTO_INCREMENT=2 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='关注表';

-- ----------------------------
-- Table structure for table ygm_hospital
-- ----------------------------
DROP TABLE IF EXISTS `ygm_hospital`;
CREATE TABLE `ygm_hospital` (
  `id` bigint unsigned NOT NULL AUTO_INCREMENT,
  `name` varchar(128) COLLATE utf8mb4_unicode_ci NOT NULL,
  `address` varchar(256) COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  `phone` varchar(32) COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  `longitude` decimal(10,6) DEFAULT NULL,
  `latitude` decimal(10,6) DEFAULT NULL,
  `created_at` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `updated_at` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  PRIMARY KEY (`id`),
  KEY `idx_loc` (`longitude`,`latitude`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='合作医院';

-- ----------------------------
-- Table structure for table ygm_like
-- ----------------------------
DROP TABLE IF EXISTS `ygm_like`;
CREATE TABLE `ygm_like` (
  `id` bigint unsigned NOT NULL AUTO_INCREMENT,
  `user_id` bigint unsigned NOT NULL,
  `target_type` tinyint NOT NULL COMMENT '1动态 2评论 3猫咪',
  `target_id` bigint unsigned NOT NULL,
  `created_at` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP,
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_user_target` (`user_id`,`target_type`,`target_id`),
  KEY `idx_target` (`target_type`,`target_id`)
) ENGINE=InnoDB AUTO_INCREMENT=4 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='点赞表';

-- ----------------------------
-- Table structure for table ygm_lost_cat
-- ----------------------------
DROP TABLE IF EXISTS `ygm_lost_cat`;
CREATE TABLE `ygm_lost_cat` (
  `id` bigint unsigned NOT NULL AUTO_INCREMENT,
  `user_id` bigint unsigned NOT NULL,
  `title` varchar(128) COLLATE utf8mb4_unicode_ci NOT NULL,
  `description` text COLLATE utf8mb4_unicode_ci,
  `photos` json DEFAULT NULL,
  `longitude` decimal(10,6) DEFAULT NULL,
  `latitude` decimal(10,6) DEFAULT NULL,
  `reward_amount` decimal(10,2) DEFAULT NULL,
  `status` tinyint NOT NULL DEFAULT '0' COMMENT '0寻找中 1已找回 2已放弃',
  `winner_clue_id` bigint unsigned DEFAULT NULL,
  `created_at` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `updated_at` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  `deleted_at` datetime DEFAULT NULL,
  PRIMARY KEY (`id`),
  KEY `idx_user` (`user_id`),
  KEY `idx_status` (`status`),
  KEY `idx_loc` (`longitude`,`latitude`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='寻猫启示';

-- ----------------------------
-- Table structure for table ygm_lost_cat_clue
-- ----------------------------
DROP TABLE IF EXISTS `ygm_lost_cat_clue`;
CREATE TABLE `ygm_lost_cat_clue` (
  `id` bigint unsigned NOT NULL AUTO_INCREMENT,
  `lost_cat_id` bigint unsigned NOT NULL,
  `user_id` bigint unsigned NOT NULL COMMENT '线索提供者',
  `content` varchar(512) COLLATE utf8mb4_unicode_ci NOT NULL,
  `photos` json DEFAULT NULL,
  `reward_paid` tinyint NOT NULL DEFAULT '0',
  `status` tinyint NOT NULL DEFAULT '0' COMMENT '0待确认 1有效 2无效',
  `created_at` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP,
  PRIMARY KEY (`id`),
  KEY `idx_lost` (`lost_cat_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='寻猫线索';

-- ----------------------------
-- Table structure for table ygm_mall_cart
-- ----------------------------
DROP TABLE IF EXISTS `ygm_mall_cart`;
CREATE TABLE `ygm_mall_cart` (
  `id` bigint unsigned NOT NULL AUTO_INCREMENT,
  `user_id` bigint unsigned NOT NULL,
  `sku_id` bigint unsigned NOT NULL,
  `quantity` int NOT NULL DEFAULT '1',
  `is_selected` tinyint NOT NULL DEFAULT '1',
  `created_at` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `updated_at` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_user_sku` (`user_id`,`sku_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='购物车';

-- ----------------------------
-- Table structure for table ygm_mall_category
-- ----------------------------
DROP TABLE IF EXISTS `ygm_mall_category`;
CREATE TABLE `ygm_mall_category` (
  `id` bigint unsigned NOT NULL AUTO_INCREMENT,
  `parent_id` bigint unsigned NOT NULL DEFAULT '0',
  `category_name` varchar(50) COLLATE utf8mb4_unicode_ci NOT NULL,
  `category_icon` varchar(512) COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  `sort_order` int NOT NULL DEFAULT '0',
  `created_at` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `updated_at` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  PRIMARY KEY (`id`),
  KEY `idx_parent` (`parent_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='商品分类';

-- ----------------------------
-- Table structure for table ygm_mall_order
-- ----------------------------
DROP TABLE IF EXISTS `ygm_mall_order`;
CREATE TABLE `ygm_mall_order` (
  `id` bigint unsigned NOT NULL AUTO_INCREMENT,
  `user_id` bigint unsigned NOT NULL,
  `order_no` varchar(32) COLLATE utf8mb4_unicode_ci NOT NULL,
  `order_type` tinyint NOT NULL DEFAULT '1' COMMENT '1普通 2团购 3订阅',
  `total_amount` decimal(10,2) NOT NULL,
  `charity_amount` decimal(10,2) NOT NULL DEFAULT '0.00' COMMENT '公益捐赠金额',
  `status` tinyint NOT NULL DEFAULT '0' COMMENT '0待支付 1待发货 2待收货 3已完成 4已取消',
  `address_id` bigint unsigned DEFAULT NULL,
  `pay_status` tinyint NOT NULL DEFAULT '0',
  `logistics_carrier` varchar(64) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '承运方',
  `logistics_tracking_no` varchar(128) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '运单号',
  `logistics_nodes` json DEFAULT NULL COMMENT '物流节点（可选）',
  `created_at` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `updated_at` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  `deleted_at` datetime DEFAULT NULL,
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_order_no` (`order_no`),
  KEY `idx_user` (`user_id`),
  KEY `idx_status` (`status`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='商城订单';

-- ----------------------------
-- Table structure for table ygm_mall_order_item
-- ----------------------------
DROP TABLE IF EXISTS `ygm_mall_order_item`;
CREATE TABLE `ygm_mall_order_item` (
  `id` bigint unsigned NOT NULL AUTO_INCREMENT,
  `order_id` bigint unsigned NOT NULL,
  `sku_id` bigint unsigned NOT NULL,
  `product_name` varchar(128) COLLATE utf8mb4_unicode_ci NOT NULL,
  `sku_name` varchar(128) COLLATE utf8mb4_unicode_ci NOT NULL,
  `main_image` varchar(512) COLLATE utf8mb4_unicode_ci NOT NULL,
  `unit_price` decimal(10,2) NOT NULL,
  `quantity` smallint NOT NULL,
  `subtotal` decimal(10,2) NOT NULL,
  PRIMARY KEY (`id`),
  KEY `idx_order_id` (`order_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='商城订单明细（快照）';

-- ----------------------------
-- Table structure for table ygm_mall_product
-- ----------------------------
DROP TABLE IF EXISTS `ygm_mall_product`;
CREATE TABLE `ygm_mall_product` (
  `id` bigint unsigned NOT NULL AUTO_INCREMENT,
  `category_id` bigint unsigned NOT NULL,
  `product_name` varchar(100) COLLATE utf8mb4_unicode_ci NOT NULL,
  `product_desc` text COLLATE utf8mb4_unicode_ci,
  `main_image` varchar(512) COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  `merchant_type` tinyint NOT NULL DEFAULT '1' COMMENT '1自营 2POP',
  `is_subscription` tinyint NOT NULL DEFAULT '0',
  `subscription_discount` decimal(3,2) DEFAULT NULL,
  `is_group_buy` tinyint NOT NULL DEFAULT '0',
  `group_buy_end_at` datetime DEFAULT NULL COMMENT '团购截止时间（仅 is_group_buy=1 时有效）',
  `sale_price` decimal(10,2) NOT NULL DEFAULT '0.00' COMMENT '展示价（明细价以SKU为准）',
  `stock` int NOT NULL DEFAULT '0' COMMENT '总库存汇总或主仓',
  `sales_count` int NOT NULL DEFAULT '0',
  `is_hot` tinyint NOT NULL DEFAULT '0',
  `status` tinyint NOT NULL DEFAULT '1' COMMENT '0下架 1上架',
  `created_at` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `updated_at` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  `deleted_at` datetime DEFAULT NULL,
  PRIMARY KEY (`id`),
  KEY `idx_category` (`category_id`),
  KEY `idx_name` (`product_name`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='商品表';

-- ----------------------------
-- Table structure for table ygm_mall_sku
-- ----------------------------
DROP TABLE IF EXISTS `ygm_mall_sku`;
CREATE TABLE `ygm_mall_sku` (
  `id` bigint unsigned NOT NULL AUTO_INCREMENT,
  `product_id` bigint unsigned NOT NULL,
  `sku_name` varchar(50) COLLATE utf8mb4_unicode_ci NOT NULL,
  `sale_price` decimal(10,2) NOT NULL,
  `cost_price` decimal(10,2) DEFAULT NULL,
  `stock` int NOT NULL DEFAULT '0',
  `sku_attrs` json DEFAULT NULL,
  `created_at` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `updated_at` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  PRIMARY KEY (`id`),
  KEY `idx_product` (`product_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='SKU表';

-- ----------------------------
-- Table structure for table ygm_mall_subscription
-- ----------------------------
DROP TABLE IF EXISTS `ygm_mall_subscription`;
CREATE TABLE `ygm_mall_subscription` (
  `id` bigint unsigned NOT NULL AUTO_INCREMENT,
  `user_id` bigint unsigned NOT NULL,
  `sku_id` bigint unsigned NOT NULL,
  `cycle_type` tinyint NOT NULL COMMENT '1周 2月',
  `next_ship_date` date DEFAULT NULL,
  `status` tinyint NOT NULL DEFAULT '1' COMMENT '0暂停 1有效',
  `created_at` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `updated_at` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  PRIMARY KEY (`id`),
  KEY `idx_user` (`user_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='订阅计划';

-- ----------------------------
-- Table structure for table ygm_moment
-- ----------------------------
DROP TABLE IF EXISTS `ygm_moment`;
CREATE TABLE `ygm_moment` (
  `id` bigint unsigned NOT NULL AUTO_INCREMENT,
  `user_id` bigint unsigned NOT NULL,
  `content` text COLLATE utf8mb4_unicode_ci,
  `content_type` tinyint NOT NULL DEFAULT '1' COMMENT '1图文 2视频',
  `media_urls` json DEFAULT NULL,
  `media_oss_ids` json DEFAULT NULL COMMENT '资源服务 ossId 列表（JSON 数组）',
  `cover_oss_id` varchar(64) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '视频封面 ossId（首帧/系统缩略图）',
  `topic_id` bigint unsigned DEFAULT NULL,
  `cat_id` bigint unsigned DEFAULT NULL,
  `location` varchar(128) COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  `longitude` decimal(10,6) DEFAULT NULL,
  `latitude` decimal(10,6) DEFAULT NULL,
  `like_count` int NOT NULL DEFAULT '0',
  `comment_count` int NOT NULL DEFAULT '0',
  `collect_count` int NOT NULL DEFAULT '0',
  `view_count` int NOT NULL DEFAULT '0',
  `content_level` tinyint NOT NULL DEFAULT '1' COMMENT '1普通 2优质 3官方推荐',
  `audit_status` tinyint NOT NULL DEFAULT '0' COMMENT '0待审核 1通过 2拒绝',
  `created_at` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `updated_at` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  `deleted_at` datetime DEFAULT NULL,
  PRIMARY KEY (`id`),
  KEY `idx_user_id` (`user_id`),
  KEY `idx_topic_id` (`topic_id`),
  KEY `idx_location` (`longitude`,`latitude`),
  KEY `idx_created_at` (`created_at`),
  KEY `idx_content_level` (`content_level`),
  KEY `idx_moment_created` (`created_at`,`content_level`),
  KEY `idx_moment_location` (`longitude`,`latitude`)
) ENGINE=InnoDB AUTO_INCREMENT=13 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='喵友圈动态表';

-- ----------------------------
-- Table structure for table ygm_moment_collect
-- ----------------------------
DROP TABLE IF EXISTS `ygm_moment_collect`;
CREATE TABLE `ygm_moment_collect` (
  `id` bigint unsigned NOT NULL AUTO_INCREMENT,
  `user_id` bigint unsigned NOT NULL,
  `moment_id` bigint unsigned NOT NULL,
  `created_at` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP,
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_user_moment` (`user_id`,`moment_id`),
  KEY `idx_moment_id` (`moment_id`)
) ENGINE=InnoDB AUTO_INCREMENT=4 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='动态收藏关系表';

-- ----------------------------
-- Table structure for table ygm_notification
-- ----------------------------
DROP TABLE IF EXISTS `ygm_notification`;
CREATE TABLE `ygm_notification` (
  `id` bigint unsigned NOT NULL AUTO_INCREMENT,
  `user_id` bigint unsigned NOT NULL,
  `type` tinyint NOT NULL COMMENT '1系统 2订单 3社交 4活动 5公益',
  `title` varchar(128) COLLATE utf8mb4_unicode_ci NOT NULL,
  `body` varchar(512) COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  `source_type` varchar(32) COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  `source_id` bigint unsigned DEFAULT NULL,
  `extra` json DEFAULT NULL,
  `is_read` tinyint NOT NULL DEFAULT '0',
  `created_at` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP,
  PRIMARY KEY (`id`),
  KEY `idx_user_read` (`user_id`,`is_read`),
  KEY `idx_source` (`source_type`,`source_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='通知表';

-- ----------------------------
-- Table structure for table ygm_order
-- ----------------------------
DROP TABLE IF EXISTS `ygm_order`;
CREATE TABLE `ygm_order` (
  `id` bigint unsigned NOT NULL AUTO_INCREMENT,
  `order_no` varchar(32) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '订单号',
  `order_type` tinyint NOT NULL COMMENT '1铲屎 2喂猫 3陪玩 4综合托管 5医疗陪护',
  `user_id` bigint unsigned NOT NULL COMMENT '铲屎官用户ID',
  `mjs_id` bigint unsigned DEFAULT NULL COMMENT '喵洁士ID',
  `address_id` bigint unsigned DEFAULT NULL COMMENT '服务地址ID（可由 address_info.id 冗余，兼容旧数据）',
  `address_info` json DEFAULT NULL COMMENT '服务地址快照JSON',
  `cat_count` tinyint NOT NULL DEFAULT '1',
  `cat_info` json DEFAULT NULL COMMENT '猫咪信息JSON',
  `service_start_time` datetime NOT NULL,
  `service_end_time` datetime NOT NULL,
  `service_duration` int DEFAULT NULL COMMENT '服务时长（分钟）',
  `service_days` tinyint NOT NULL DEFAULT '1',
  `special_requirements` varchar(512) COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  `original_price` decimal(10,2) NOT NULL COMMENT '原价',
  `discount_amount` decimal(10,2) NOT NULL DEFAULT '0.00',
  `pay_amount` decimal(10,2) NOT NULL COMMENT '实付金额',
  `pay_way` tinyint DEFAULT NULL COMMENT '1微信 2支付宝',
  `pay_time` datetime DEFAULT NULL,
  `pay_status` tinyint NOT NULL DEFAULT '0' COMMENT '0未支付 1已支付',
  `status` tinyint NOT NULL DEFAULT '0' COMMENT '0待分配 1待服务 2服务中 3待确认 4已完成 5已取消',
  `cancel_reason` varchar(256) COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  `assign_time` datetime DEFAULT NULL COMMENT '分配喵洁士时间',
  `start_time` datetime DEFAULT NULL COMMENT '实际开始时间',
  `complete_time` datetime DEFAULT NULL,
  `emergency_contact_id` bigint unsigned DEFAULT NULL,
  `platform_commission` decimal(10,2) DEFAULT NULL COMMENT '平台佣金',
  `cleaner_income` decimal(10,2) DEFAULT NULL COMMENT '喵洁士实得',
  `settle_status` tinyint NOT NULL DEFAULT '0' COMMENT '0未结算 1已结算',
  `settle_time` datetime DEFAULT NULL,
  `created_at` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `updated_at` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  `deleted_at` datetime DEFAULT NULL,
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_order_no` (`order_no`),
  KEY `idx_user_id` (`user_id`),
  KEY `idx_mjs_id` (`mjs_id`),
  KEY `idx_status` (`status`),
  KEY `idx_service_time` (`service_start_time`),
  KEY `idx_created_at` (`created_at`),
  KEY `idx_order_status` (`status`,`service_start_time`),
  KEY `idx_order_user` (`user_id`,`created_at`),
  KEY `idx_order_mjs` (`mjs_id`,`created_at`)
) ENGINE=InnoDB AUTO_INCREMENT=5 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='服务订单主表';

-- ----------------------------
-- Table structure for table ygm_order_record
-- ----------------------------
DROP TABLE IF EXISTS `ygm_order_record`;
CREATE TABLE `ygm_order_record` (
  `id` bigint unsigned NOT NULL AUTO_INCREMENT,
  `order_id` bigint unsigned NOT NULL,
  `record_type` tinyint NOT NULL COMMENT '1到达 2开始 3喂食 4铲屎 5陪玩 6异常 7离开',
  `content` varchar(512) COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  `photos` json DEFAULT NULL COMMENT '照片URL数组',
  `longitude` decimal(10,6) DEFAULT NULL COMMENT '打卡经度',
  `latitude` decimal(10,6) DEFAULT NULL COMMENT '打卡纬度',
  `is_abnormal` tinyint NOT NULL DEFAULT '0' COMMENT '0正常 1异常',
  `abnormal_type` tinyint DEFAULT NULL COMMENT '1门窗未关 2呕吐物 3水碗干涸 4其他',
  `created_at` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP,
  PRIMARY KEY (`id`),
  KEY `idx_order_id` (`order_id`),
  KEY `idx_record_type` (`record_type`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='服务记录表';

-- ----------------------------
-- Table structure for table ygm_order_video
-- ----------------------------
DROP TABLE IF EXISTS `ygm_order_video`;
CREATE TABLE `ygm_order_video` (
  `id` bigint unsigned NOT NULL AUTO_INCREMENT,
  `order_id` bigint unsigned NOT NULL,
  `video_url` varchar(512) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '视频URL（OSS）',
  `start_time` datetime NOT NULL COMMENT '录制开始时间',
  `end_time` datetime NOT NULL COMMENT '录制结束时间',
  `duration` int NOT NULL COMMENT '时长（秒）',
  `file_size` bigint DEFAULT NULL COMMENT '文件大小（字节）',
  `expire_at` datetime DEFAULT NULL COMMENT '视频过期时间（默认7天）',
  `ai_processed` tinyint NOT NULL DEFAULT '0' COMMENT '0待处理 1处理中 2已完成',
  `created_at` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP,
  PRIMARY KEY (`id`),
  KEY `idx_order_id` (`order_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='服务视频表';

-- ----------------------------
-- Table structure for table ygm_push_setting
-- ----------------------------
DROP TABLE IF EXISTS `ygm_push_setting`;
CREATE TABLE `ygm_push_setting` (
  `id` bigint unsigned NOT NULL AUTO_INCREMENT,
  `user_id` bigint unsigned NOT NULL,
  `order_notify` tinyint NOT NULL DEFAULT '1',
  `social_notify` tinyint NOT NULL DEFAULT '1',
  `marketing_notify` tinyint NOT NULL DEFAULT '0',
  `created_at` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `updated_at` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_user` (`user_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='推送开关';

-- ----------------------------
-- Table structure for table ygm_rescue_help_request
-- ----------------------------
DROP TABLE IF EXISTS `ygm_rescue_help_request`;
CREATE TABLE `ygm_rescue_help_request` (
  `id` bigint unsigned NOT NULL AUTO_INCREMENT,
  `user_id` bigint unsigned NOT NULL COMMENT '发布用户',
  `title` varchar(128) COLLATE utf8mb4_unicode_ci NOT NULL,
  `content` varchar(2000) COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  `contact` varchar(64) COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  `longitude` decimal(10,6) NOT NULL,
  `latitude` decimal(10,6) NOT NULL,
  `photos` json DEFAULT NULL,
  `urgency_level` tinyint NOT NULL DEFAULT '1' COMMENT '1一般 2较急 3紧急',
  `status` tinyint NOT NULL DEFAULT '0' COMMENT '0进行中 1已解决',
  `created_at` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `updated_at` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  `deleted_at` datetime DEFAULT NULL,
  PRIMARY KEY (`id`),
  KEY `idx_loc` (`longitude`,`latitude`),
  KEY `idx_status` (`status`,`deleted_at`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='救助地图-求助信息';

-- ----------------------------
-- Table structure for table ygm_service_note
-- ----------------------------
DROP TABLE IF EXISTS `ygm_service_note`;
CREATE TABLE `ygm_service_note` (
  `id` bigint unsigned NOT NULL AUTO_INCREMENT,
  `cleaner_id` bigint unsigned NOT NULL COMMENT '填写的喵洁士ID',
  `address_id` bigint unsigned NOT NULL COMMENT '关联地址ID',
  `note_type` tinyint NOT NULL COMMENT '1猫咪特性 2环境注意 3风险提示',
  `content` varchar(512) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '备注内容',
  `is_anonymous` tinyint NOT NULL DEFAULT '1' COMMENT '0实名 1匿名',
  `created_at` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP,
  PRIMARY KEY (`id`),
  KEY `idx_address_id` (`address_id`),
  KEY `idx_cleaner_id` (`cleaner_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='服务备注表（避雷针）';

-- ----------------------------
-- Table structure for table ygm_sys_config
-- ----------------------------
DROP TABLE IF EXISTS `ygm_sys_config`;
CREATE TABLE `ygm_sys_config` (
  `id` bigint unsigned NOT NULL AUTO_INCREMENT,
  `config_key` varchar(64) COLLATE utf8mb4_unicode_ci NOT NULL,
  `config_value` text COLLATE utf8mb4_unicode_ci NOT NULL,
  `description` varchar(256) COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  `created_at` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `updated_at` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_config_key` (`config_key`)
) ENGINE=InnoDB AUTO_INCREMENT=21 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='约个喵业务配置';

-- ----------------------------
-- Table structure for table ygm_tnr_donation
-- ----------------------------
DROP TABLE IF EXISTS `ygm_tnr_donation`;
CREATE TABLE `ygm_tnr_donation` (
  `id` bigint unsigned NOT NULL AUTO_INCREMENT,
  `user_id` bigint unsigned NOT NULL,
  `donation_type` tinyint NOT NULL COMMENT '1积分 2现金',
  `points_amount` int DEFAULT NULL,
  `cash_amount` decimal(10,2) DEFAULT NULL,
  `target_point_id` bigint unsigned DEFAULT NULL,
  `coupon_type` tinyint DEFAULT NULL,
  `status` tinyint NOT NULL DEFAULT '0' COMMENT '0待核销 1已核销',
  `hospital_id` bigint unsigned DEFAULT NULL,
  `created_at` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP,
  PRIMARY KEY (`id`),
  KEY `idx_user` (`user_id`),
  KEY `idx_point` (`target_point_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='TNR捐赠记录';

-- ----------------------------
-- Table structure for table ygm_topic
-- ----------------------------
DROP TABLE IF EXISTS `ygm_topic`;
CREATE TABLE `ygm_topic` (
  `id` bigint unsigned NOT NULL AUTO_INCREMENT,
  `topic_name` varchar(50) COLLATE utf8mb4_unicode_ci NOT NULL,
  `topic_icon` varchar(512) COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  `description` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  `is_hot` tinyint NOT NULL DEFAULT '0',
  `post_count` int NOT NULL DEFAULT '0',
  `created_at` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `updated_at` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  PRIMARY KEY (`id`),
  KEY `idx_is_hot` (`is_hot`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='话题表';

-- ----------------------------
-- Table structure for table ygm_user
-- ----------------------------
DROP TABLE IF EXISTS `ygm_user`;
CREATE TABLE `ygm_user` (
  `id` bigint unsigned NOT NULL AUTO_INCREMENT COMMENT '用户ID',
  `user_no` varchar(32) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '用户编号，如 U202604070001',
  `username` varchar(64) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '用户名（登录用）',
  `password` varchar(128) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '密码（BCrypt加密）',
  `phone` varchar(20) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '手机号',
  `nickname` varchar(64) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '昵称',
  `avatar` varchar(512) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '头像URL',
  `gender` tinyint NOT NULL DEFAULT '0' COMMENT '性别：0未知 1男 2女',
  `birthday` date DEFAULT NULL COMMENT '生日',
  `email` varchar(128) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '邮箱',
  `user_type` varchar(8) COLLATE utf8mb4_unicode_ci NOT NULL DEFAULT '1' COMMENT '用户类型：1铲屎官 2喵洁士 3双重身份',
  `status` tinyint NOT NULL DEFAULT '1' COMMENT '状态：0禁用 1正常 2黑名单',
  `emergency_contact_name` varchar(32) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '紧急联系人姓名',
  `emergency_contact_phone` varchar(20) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '紧急联系人电话',
  `point_balance` int NOT NULL DEFAULT '0' COMMENT '积分余额',
  `open_id` varchar(128) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '微信openid',
  `union_id` varchar(128) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '微信unionid',
  `last_login_time` datetime DEFAULT NULL COMMENT '最近登录时间',
  `last_login_ip` varchar(64) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '最近登录IP',
  `created_at` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `updated_at` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  `deleted_at` datetime DEFAULT NULL,
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_user_no` (`user_no`),
  UNIQUE KEY `uk_username` (`username`),
  UNIQUE KEY `uk_phone` (`phone`),
  KEY `idx_open_id` (`open_id`),
  KEY `idx_status` (`status`),
  KEY `idx_user_type` (`user_type`),
  KEY `idx_user_status` (`status`,`created_at`),
  KEY `idx_user_type_ct` (`user_type`,`created_at`)
) ENGINE=InnoDB AUTO_INCREMENT=2043929471072890882 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='用户主表';

-- ----------------------------
-- Table structure for table ygm_user_address
-- ----------------------------
DROP TABLE IF EXISTS `ygm_user_address`;
CREATE TABLE `ygm_user_address` (
  `id` bigint unsigned NOT NULL AUTO_INCREMENT,
  `user_id` bigint unsigned NOT NULL,
  `contact_name` varchar(32) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '联系人姓名',
  `contact_phone` varchar(20) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '联系人电话',
  `province` varchar(32) COLLATE utf8mb4_unicode_ci NOT NULL,
  `city` varchar(255) COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  `district` varchar(255) COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  `address` varchar(256) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '详细地址',
  `longitude` decimal(10,6) DEFAULT NULL COMMENT '经度',
  `latitude` decimal(10,6) DEFAULT NULL COMMENT '纬度',
  `house_type` tinyint DEFAULT NULL COMMENT '1公寓 2别墅 3平房',
  `door_pwd` varchar(256) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '门锁密码（AES加密）',
  `has_pet` tinyint NOT NULL DEFAULT '0' COMMENT '是否有宠物',
  `pet_count` tinyint NOT NULL DEFAULT '0',
  `remark` varchar(512) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '备注（如：猫怕生）',
  `is_default` tinyint NOT NULL DEFAULT '0' COMMENT '是否默认：0否 1是',
  `created_at` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `updated_at` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  `deleted_at` datetime DEFAULT NULL,
  PRIMARY KEY (`id`),
  KEY `idx_user_id` (`user_id`),
  KEY `idx_location` (`longitude`,`latitude`)
) ENGINE=InnoDB AUTO_INCREMENT=2 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='用户地址表';

-- ----------------------------
-- Table structure for table ygm_user_auth
-- ----------------------------
DROP TABLE IF EXISTS `ygm_user_auth`;
CREATE TABLE `ygm_user_auth` (
  `id` bigint unsigned NOT NULL AUTO_INCREMENT,
  `user_id` bigint unsigned NOT NULL COMMENT '用户ID',
  `real_name` varchar(32) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '真实姓名',
  `id_card` varchar(256) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '身份证号（AES加密）',
  `id_card_front` varchar(512) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '身份证正面URL',
  `id_card_back` varchar(512) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '身份证反面URL',
  `face_photo` varchar(512) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '人脸识别照片URL',
  `face_pass` tinyint NOT NULL DEFAULT '0' COMMENT '人脸识别：0未过 1已过',
  `no_crime_cert` varchar(512) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '无犯罪证明URL',
  `no_crime_status` tinyint NOT NULL DEFAULT '0' COMMENT '无犯罪核查：0待核查 1核查中 2已通过 3不通过',
  `auth_status` tinyint NOT NULL DEFAULT '0' COMMENT '认证状态：0待审核 1审核中 2已通过 3拒绝',
  `reject_reason` varchar(256) COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  `auth_time` datetime DEFAULT NULL COMMENT '认证通过时间',
  `reviewer_id` bigint unsigned DEFAULT NULL COMMENT '审核人ID',
  `created_at` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `updated_at` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_user_id` (`user_id`),
  KEY `idx_auth_status` (`auth_status`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='实名认证表';

-- ----------------------------
-- Table structure for table ygm_voice_analysis
-- ----------------------------
DROP TABLE IF EXISTS `ygm_voice_analysis`;
CREATE TABLE `ygm_voice_analysis` (
  `id` bigint unsigned NOT NULL AUTO_INCREMENT,
  `user_id` bigint unsigned NOT NULL,
  `cat_id` bigint unsigned DEFAULT NULL,
  `voice_url` varchar(512) COLLATE utf8mb4_unicode_ci NOT NULL,
  `analysis_result` varchar(512) COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  `confidence` varchar(16) COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  `emotion_tag` varchar(32) COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  `share_card_url` varchar(512) COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  `created_at` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP,
  PRIMARY KEY (`id`),
  KEY `idx_user_id` (`user_id`),
  KEY `idx_cat_id` (`cat_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='声音翻译记录表';

-- ----------------------------
-- Table structure for table ygm_withdraw
-- ----------------------------
DROP TABLE IF EXISTS `ygm_withdraw`;
CREATE TABLE `ygm_withdraw` (
  `id` bigint unsigned NOT NULL AUTO_INCREMENT,
  `cleaner_id` bigint unsigned NOT NULL,
  `amount` decimal(10,2) NOT NULL COMMENT '提现金额',
  `account_type` tinyint NOT NULL COMMENT '1微信 2支付宝 3银行卡',
  `account_info` varchar(256) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '账户信息（加密）',
  `status` tinyint NOT NULL DEFAULT '0' COMMENT '0处理中 1已打款 2已拒绝',
  `reject_reason` varchar(256) COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  `pay_time` datetime DEFAULT NULL,
  `created_at` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `updated_at` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  PRIMARY KEY (`id`),
  KEY `idx_cleaner_id` (`cleaner_id`),
  KEY `idx_status` (`status`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='提现申请表';

SET FOREIGN_KEY_CHECKS=1;

-- ----------------------------
-- Table structure for table ygm_mall_brand
-- ----------------------------
DROP TABLE IF EXISTS `ygm_mall_brand`;
CREATE TABLE `ygm_mall_brand` (
  `id` bigint unsigned NOT NULL AUTO_INCREMENT COMMENT '品牌ID',
  `brand_name` varchar(50) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '品牌名称',
  `brand_logo` varchar(255) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '品牌Logo',
  `brand_desc` varchar(500) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '品牌描述',
  `sort_order` int(11) DEFAULT '0' COMMENT '排序',
  `status` tinyint(1) DEFAULT '1' COMMENT '状态：0-禁用 1-启用',
  `created_at` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `updated_at` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `deleted_at` datetime DEFAULT NULL COMMENT '软删除时间',
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_brand_name` (`brand_name`),
  KEY `idx_status` (`status`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='商城品牌表';
