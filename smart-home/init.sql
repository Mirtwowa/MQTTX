-- 创建数据库
CREATE DATABASE IF NOT EXISTS smart_home DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

USE smart_home;

-- 设备表
CREATE TABLE IF NOT EXISTS `device` (
    `id` BIGINT AUTO_INCREMENT PRIMARY KEY,
    `device_id` VARCHAR(50) NOT NULL UNIQUE COMMENT '设备ID',
    `sn_code` VARCHAR(100) NOT NULL COMMENT 'SN码',
    `device_type` VARCHAR(20) NOT NULL COMMENT '设备类型：空调、冰箱、洗衣机、灯光',
    `brand` VARCHAR(50) COMMENT '品牌',
    `name` VARCHAR(100) NOT NULL COMMENT '设备名称',
    `status` VARCHAR(20) DEFAULT 'offline' COMMENT '状态：online/offline',
    `create_time` DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `update_time` DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    INDEX idx_device_id (`device_id`),
    INDEX idx_device_type (`device_type`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='设备表';

-- 控制记录表
CREATE TABLE IF NOT EXISTS `control_record` (
    `id` BIGINT AUTO_INCREMENT PRIMARY KEY,
    `device_id` VARCHAR(50) NOT NULL COMMENT '设备ID',
    `command` VARCHAR(100) NOT NULL COMMENT '指令',
    `params` TEXT COMMENT '指令参数JSON',
    `status` VARCHAR(20) DEFAULT 'pending' COMMENT '状态：pending/success/failed',
    `result` TEXT COMMENT '执行结果',
    `create_time` DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `update_time` DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    INDEX idx_device_id (`device_id`),
    INDEX idx_status (`status`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='控制记录表';

-- 初始化4个设备
INSERT INTO `device` (`device_id`, `sn_code`, `device_type`, `brand`, `name`, `status`) VALUES
('ac001', 'SN-AC001-2024', '空调', '格力', '客厅空调', 'offline'),
('fr001', 'SN-FR001-2024', '冰箱', '海尔', '厨房冰箱', 'offline'),
('wa001', 'SN-WA001-2024', '洗衣机', '美的', '阳台洗衣机', 'offline'),
('li001', 'SN-LI001-2024', '灯光', '欧普', '客厅灯光', 'offline');
