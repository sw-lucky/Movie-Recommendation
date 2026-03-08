-- 修改 movie 表的 poster 字段类型为 TEXT，支持存储 Base64 图片数据
ALTER TABLE movie MODIFY COLUMN poster TEXT COMMENT '海报 URL';
