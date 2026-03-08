-- 电影推荐系统数据库建表语句
-- 创建数据库
CREATE DATABASE IF NOT EXISTS movie_recommend CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE movie_recommend;

-- 用户表
CREATE TABLE `user` (
    `id` BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '用户ID',
    `username` VARCHAR(50) NOT NULL UNIQUE COMMENT '用户名',
    `password` VARCHAR(100) NOT NULL COMMENT '加密密码',
    `email` VARCHAR(100) UNIQUE COMMENT '邮箱',
    `phone` VARCHAR(20) UNIQUE COMMENT '手机号',
    `avatar` VARCHAR(255) DEFAULT '/default.png' COMMENT '头像URL',
    `gender` TINYINT DEFAULT 0 COMMENT '性别(0未知,1男,2女)',
    `birthday` DATE COMMENT '生日',
    `status` TINYINT DEFAULT 1 COMMENT '状态(1正常,0禁用)',
    `create_time` DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '注册时间',
    `update_time` DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='用户表';

-- 电影表
CREATE TABLE `movie` (
    `id` BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '电影ID',
    `title` VARCHAR(200) NOT NULL COMMENT '电影名称',
    `original_title` VARCHAR(200) COMMENT '原名',
    `poster` TEXT COMMENT '海报 URL',
    `director` VARCHAR(200) COMMENT '导演',
    `actors` TEXT COMMENT '演员列表，JSON格式或逗号分隔',
    `description` TEXT COMMENT '剧情简介',
    `release_date` DATE COMMENT '上映日期',
    `country` VARCHAR(100) COMMENT '国家/地区',
    `language` VARCHAR(50) COMMENT '语言',
    `duration` INT COMMENT '片长(分钟)',
    `rating` DECIMAL(3,1) DEFAULT 0 COMMENT '综合评分(基于用户评分计算)',
    `rating_count` INT DEFAULT 0 COMMENT '评分人数',
    `create_time` DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `update_time` DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='电影表';

-- 类型表
CREATE TABLE `genre` (
    `id` INT PRIMARY KEY AUTO_INCREMENT COMMENT '类型ID',
    `name` VARCHAR(50) NOT NULL UNIQUE COMMENT '类型名称'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='电影类型表';

-- 电影-类型关联表
CREATE TABLE `movie_genre` (
    `movie_id` BIGINT NOT NULL,
    `genre_id` INT NOT NULL,
    PRIMARY KEY (`movie_id`, `genre_id`),
    FOREIGN KEY (`movie_id`) REFERENCES `movie` (`id`) ON DELETE CASCADE,
    FOREIGN KEY (`genre_id`) REFERENCES `genre` (`id`) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='电影类型关联表';

-- 评分表
CREATE TABLE `rating` (
    `id` BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '评分ID',
    `user_id` BIGINT NOT NULL,
    `movie_id` BIGINT NOT NULL,
    `score` TINYINT NOT NULL COMMENT '评分(1-5)',
    `create_time` DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '评分时间',
    `update_time` DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    UNIQUE KEY `uk_user_movie` (`user_id`, `movie_id`), -- 一个用户对一部电影只能评一次
    FOREIGN KEY (`user_id`) REFERENCES `user` (`id`) ON DELETE CASCADE,
    FOREIGN KEY (`movie_id`) REFERENCES `movie` (`id`) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='电影评分表';

-- 评论表
CREATE TABLE `comment` (
    `id` BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '评论ID',
    `user_id` BIGINT NOT NULL,
    `movie_id` BIGINT NOT NULL,
    `content` TEXT NOT NULL COMMENT '评论内容',
    `like_count` INT DEFAULT 0 COMMENT '点赞数',
    `status` TINYINT DEFAULT 1 COMMENT '状态(1正常,0删除)',
    `create_time` DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '评论时间',
    `update_time` DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    FOREIGN KEY (`user_id`) REFERENCES `user` (`id`) ON DELETE CASCADE,
    FOREIGN KEY (`movie_id`) REFERENCES `movie` (`id`) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='电影评论表';

-- 收藏表
CREATE TABLE `favorite` (
    `id` BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '收藏ID',
    `user_id` BIGINT NOT NULL,
    `movie_id` BIGINT NOT NULL,
    `create_time` DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '收藏时间',
    UNIQUE KEY `uk_user_movie` (`user_id`, `movie_id`), -- 一个用户对一部电影只能收藏一次
    FOREIGN KEY (`user_id`) REFERENCES `user` (`id`) ON DELETE CASCADE,
    FOREIGN KEY (`movie_id`) REFERENCES `movie` (`id`) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='电影收藏表';

-- 管理员表
CREATE TABLE `admin` (
    `id` BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '管理员ID',
    `username` VARCHAR(50) NOT NULL UNIQUE COMMENT '管理员账号',
    `password` VARCHAR(100) NOT NULL COMMENT '加密密码',
    `role` VARCHAR(50) DEFAULT 'admin' COMMENT '角色',
    `last_login_ip` VARCHAR(50) COMMENT '最后登录IP',
    `last_login_time` DATETIME COMMENT '最后登录时间',
    `status` TINYINT DEFAULT 1 COMMENT '状态(1正常,0禁用)',
    `create_time` DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='管理员表';

-- 用户行为日志表（用于推荐算法分析点击/浏览行为）
CREATE TABLE `user_behavior` (
    `id` BIGINT PRIMARY KEY AUTO_INCREMENT,
    `user_id` BIGINT COMMENT '用户ID，可为空(未登录)',
    `movie_id` BIGINT NOT NULL,
    `behavior_type` TINYINT NOT NULL COMMENT '行为类型(1浏览,2评分,3收藏,4评论)',
    `create_time` DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '行为时间',
    FOREIGN KEY (`user_id`) REFERENCES `user` (`id`) ON DELETE SET NULL,
    FOREIGN KEY (`movie_id`) REFERENCES `movie` (`id`) ON DELETE CASCADE,
    INDEX `idx_user` (`user_id`),
    INDEX `idx_movie` (`movie_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='用户行为日志';

-- 插入基础数据
-- 插入电影类型
INSERT INTO `genre` (`name`) VALUES 
('动作'), ('喜剧'), ('爱情'), ('科幻'), ('恐怖'), 
('悬疑'), ('动画'), ('剧情'), ('犯罪'), ('奇幻');

-- 插入管理员账户（密码为admin123的BCrypt加密）
INSERT INTO `admin` (`username`, `password`, `role`) VALUES 
('admin', '$2a$10$N.zmdr9k7uOCQb0bta/OauRxaOKSr.QhqyD2R5FKvMQjmHoLkm5Sy', 'admin');