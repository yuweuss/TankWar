-- TankWar 用户账号数据库初始化脚本 (MySQL 8.0+)
CREATE DATABASE IF NOT EXISTS `demo`
  DEFAULT CHARACTER SET utf8mb4
  DEFAULT COLLATE utf8mb4_unicode_ci;

USE `demo`;

CREATE TABLE IF NOT EXISTS `user` (
  `userid`   VARCHAR(64)  NOT NULL COMMENT '玩家账号',
  `password` VARCHAR(128) NOT NULL COMMENT '登录密码',
  PRIMARY KEY (`userid`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='坦克大战用户表';

-- 可选：插入默认测试账号 (账号: admin / 密码: 123456)
INSERT INTO `user` (`userid`, `password`)
VALUES ('admin', '123456')
ON DUPLICATE KEY UPDATE `password` = VALUES(`password`);
