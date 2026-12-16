-- 教学用独立物品 CRUD 表；现有商城商品仍使用 product 模块的 SPU/SKU 表。
-- 已建表的本地库可重复执行。
CREATE TABLE IF NOT EXISTS `admin_item` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '物品编号',
  `name` varchar(100) NOT NULL COMMENT '名称',
  `category` varchar(64) NOT NULL COMMENT '分类',
  `price` int NOT NULL COMMENT '单价，单位：分',
  `stock` int NOT NULL DEFAULT 0 COMMENT '库存',
  `image_url` varchar(500) DEFAULT NULL COMMENT '图片地址',
  `description` text COMMENT '描述',
  `status` tinyint NOT NULL DEFAULT 0 COMMENT '状态：0下架，1上架',
  `creator` varchar(64) DEFAULT NULL COMMENT '创建者',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `updater` varchar(64) DEFAULT NULL COMMENT '更新者',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `deleted` bit(1) NOT NULL DEFAULT b'0' COMMENT '是否删除',
  `tenant_id` bigint NOT NULL DEFAULT 0 COMMENT '租户编号',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='物品表';