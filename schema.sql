-- ----------------------------
-- 校园美食交流管理系统 数据库建表脚本
-- 数据库：campus_food_db
-- ----------------------------

CREATE DATABASE IF NOT EXISTS `campus_food_db` DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci;

USE `campus_food_db`;

-- 1. 系统用户表 (学生、教职工、管理员)
DROP TABLE IF EXISTS `sys_user`;

CREATE TABLE `sys_user` (
    `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键ID',
    `username` varchar(50) NOT NULL COMMENT '登录账号(学号/工号/用户名)',
    `password` varchar(100) NOT NULL COMMENT '密码',
    `realname` varchar(50) DEFAULT NULL COMMENT '真实姓名/昵称',
    `email` varchar(100) DEFAULT NULL COMMENT '邮箱',
    `phone` varchar(20) DEFAULT NULL COMMENT '手机号',
    `avatar` varchar(255) DEFAULT NULL COMMENT '头像URL',
    `role` tinyint(4) NOT NULL DEFAULT '0' COMMENT '角色: 0-普通用户(学生/教职工), 1-管理员',
    `status` tinyint(4) NOT NULL DEFAULT '0' COMMENT '状态: 0-正常, 1-禁用',
    `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '注册时间',
    `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    PRIMARY KEY (`id`),
    UNIQUE KEY `uk_username` (`username`)
) ENGINE = InnoDB DEFAULT CHARSET = utf8mb4 COMMENT = '系统用户表';

INSERT INTO
    `sys_user` (
        `username`,
        `password`,
        `realname`,
        `role`,
        `status`
    )
VALUES (
        'admin',
        '$2a$10$7JB720yubVSZvUI0rEqK/.VqGOZTH.ulu33dHOiBE8ByOhJIrdAu2',
        '超级管理员',
        1,
        0
    ),
    (
        'student1',
        '$2a$10$7JB720yubVSZvUI0rEqK/.VqGOZTH.ulu33dHOiBE8ByOhJIrdAu2',
        '张三',
        0,
        0
    );

-- 2. 分类表 (食堂分类、菜品分类、口味分类)
DROP TABLE IF EXISTS `sys_category`;

CREATE TABLE `sys_category` (
    `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键ID',
    `name` varchar(50) NOT NULL COMMENT '分类名称',
    `type` tinyint(4) NOT NULL COMMENT '分类类型: 0-食堂, 1-菜系, 2-口味',
    `sort` int(11) DEFAULT '0' COMMENT '排序',
    `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP,
    PRIMARY KEY (`id`)
) ENGINE = InnoDB DEFAULT CHARSET = utf8mb4 COMMENT = '分类字典表';

INSERT INTO
    `sys_category` (`name`, `type`, `sort`)
VALUES ('第一餐厅', 0, 1),
    ('第二餐厅', 0, 2),
    ('校外周边', 0, 3),
    ('川湘菜', 1, 1),
    ('快餐便当', 1, 2),
    ('面食粉类', 1, 3),
    ('甜品饮品', 1, 4),
    ('无辣不欢', 2, 1),
    ('清淡养生', 2, 2),
    ('甜食控', 2, 3);

-- 3. 美食帖子表
DROP TABLE IF EXISTS `food_post`;

CREATE TABLE `food_post` (
    `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键ID',
    `user_id` bigint(20) NOT NULL COMMENT '发布者ID',
    `title` varchar(100) NOT NULL COMMENT '标题/菜品名称',
    `content` text NOT NULL COMMENT '评价/描述内容',
    `images` varchar(1000) DEFAULT NULL COMMENT '图片URL列表(逗号分隔或JSON)',
    `price` decimal(10, 2) DEFAULT NULL COMMENT '价格',
    `score` decimal(2, 1) DEFAULT '5.0' COMMENT '评分(1.0-5.0)',
    `canteen_id` bigint(20) DEFAULT NULL COMMENT '食堂分类ID',
    `dish_id` bigint(20) DEFAULT NULL COMMENT '菜品分类ID',
    `flavor_id` bigint(20) DEFAULT NULL COMMENT '口味分类ID',
    `location` varchar(255) DEFAULT NULL COMMENT '具体位置',
    `status` tinyint(4) NOT NULL DEFAULT '1' COMMENT '状态: 0-待审核, 1-正常, 2-违规下架',
    `view_count` int(11) DEFAULT '0' COMMENT '浏览数',
    `like_count` int(11) DEFAULT '0' COMMENT '点赞数',
    `comment_count` int(11) DEFAULT '0' COMMENT '评论数',
    `collect_count` int(11) DEFAULT '0' COMMENT '收藏数',
    `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '发布时间',
    `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    PRIMARY KEY (`id`),
    KEY `idx_user_id` (`user_id`),
    KEY `idx_status` (`status`)
) ENGINE = InnoDB DEFAULT CHARSET = utf8mb4 COMMENT = '美食帖子表';

-- 4. 评论表
DROP TABLE IF EXISTS `post_comment`;

CREATE TABLE `post_comment` (
    `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键ID',
    `post_id` bigint(20) NOT NULL COMMENT '帖子ID',
    `user_id` bigint(20) NOT NULL COMMENT '评论者ID',
    `content` varchar(500) NOT NULL COMMENT '评论内容',
    `parent_id` bigint(20) DEFAULT '0' COMMENT '父评论ID(默认为0,表示顶级评论)',
    `reply_to_user_id` bigint(20) DEFAULT NULL COMMENT '回复目标用户ID',
    `status` tinyint(4) NOT NULL DEFAULT '0' COMMENT '状态: 0-正常, 1-涉嫌违规删除',
    `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '评论时间',
    PRIMARY KEY (`id`),
    KEY `idx_post_id` (`post_id`),
    KEY `idx_user_id` (`user_id`)
) ENGINE = InnoDB DEFAULT CHARSET = utf8mb4 COMMENT = '帖子评论表';

-- 5. 用户互动表 (点赞、收藏)
DROP TABLE IF EXISTS `user_interaction`;

CREATE TABLE `user_interaction` (
    `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
    `user_id` bigint(20) NOT NULL COMMENT '用户ID',
    `target_id` bigint(20) NOT NULL COMMENT '目标ID(帖子ID)',
    `type` tinyint(4) NOT NULL COMMENT '互动类型: 0-点赞, 1-收藏',
    `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '互动时间',
    PRIMARY KEY (`id`),
    UNIQUE KEY `uk_user_target_type` (
        `user_id`,
        `target_id`,
        `type`
    )
) ENGINE = InnoDB DEFAULT CHARSET = utf8mb4 COMMENT = '用户互动记录表';

-- 6. 系统公告表
DROP TABLE IF EXISTS `sys_notice`;

CREATE TABLE `sys_notice` (
    `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键ID',
    `title` varchar(100) NOT NULL COMMENT '公告标题',
    `content` text NOT NULL COMMENT '公告内容(富文本)',
    `type` tinyint(4) NOT NULL DEFAULT '0' COMMENT '类型: 0-普通通知, 1-美食节/优惠活动, 2-首页轮播图',
    `image` varchar(255) DEFAULT NULL COMMENT '封面/轮播图URL',
    `status` tinyint(4) NOT NULL DEFAULT '1' COMMENT '状态: 0-隐藏, 1-显示',
    `sort` int(11) DEFAULT '0' COMMENT '排序(轮播图用)',
    `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP,
    `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    PRIMARY KEY (`id`)
) ENGINE = InnoDB DEFAULT CHARSET = utf8mb4 COMMENT = '系统公告表';

INSERT INTO
    `sys_notice` (`title`, `content`, `type`, `image`, `status`, `sort`)
VALUES (
        '本周食堂新品推荐',
        '第一餐厅推出新品套餐，欢迎同学们查看并分享评价。',
        2,
        '/demo/banner-new.svg',
        1,
        1
    ),
    (
        '校园美食节活动',
        '校园美食节期间开放特色窗口和优惠活动。',
        2,
        '/demo/banner-festival.svg',
        1,
        2
    ),
    (
        '就餐高峰错峰提醒',
        '中午高峰期建议错峰就餐，减少排队等待时间。',
        0,
        NULL,
        1,
        3
    );
