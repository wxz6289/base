CREATE DATABASE IF NOT EXISTS dianping
    DEFAULT CHARACTER SET utf8mb4
    DEFAULT COLLATE utf8mb4_unicode_ci;

USE dianping;

-- 用户表：以手机号作为唯一标识
CREATE TABLE IF NOT EXISTS tb_user (
    id          BIGINT       NOT NULL AUTO_INCREMENT COMMENT '用户ID',
    phone       VARCHAR(11)  NOT NULL COMMENT '手机号',
    nick_name   VARCHAR(50)  NOT NULL COMMENT '昵称',
    icon        VARCHAR(255)          DEFAULT NULL COMMENT '头像URL',
    status      TINYINT      NOT NULL DEFAULT 1 COMMENT '状态：0-禁用，1-正常',
    create_time DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    update_time DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    PRIMARY KEY (id),
    UNIQUE KEY uk_phone (phone),
    KEY idx_status (status)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='用户表';

-- 用户登录日志表
CREATE TABLE IF NOT EXISTS tb_user_login_log (
    id          BIGINT       NOT NULL AUTO_INCREMENT COMMENT '日志ID',
    user_id     BIGINT                DEFAULT NULL COMMENT '用户ID，登录失败时可能为空',
    phone       VARCHAR(11)  NOT NULL COMMENT '登录手机号',
    login_type  TINYINT      NOT NULL DEFAULT 1 COMMENT '登录方式：1-短信验证码',
    ip          VARCHAR(50)           DEFAULT NULL COMMENT '客户端IP',
    user_agent  VARCHAR(500)          DEFAULT NULL COMMENT 'User-Agent',
    status      TINYINT      NOT NULL COMMENT '登录结果：0-失败，1-成功',
    fail_reason VARCHAR(255)          DEFAULT NULL COMMENT '失败原因',
    login_time  DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '登录时间',
    PRIMARY KEY (id),
    KEY idx_user_id (user_id),
    KEY idx_phone (phone),
    KEY idx_login_time (login_time),
    KEY idx_status (status)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='用户登录日志表';
