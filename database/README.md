# 数据库说明

`schema.sql` 是当前 Spring Boot 配置对应的数据库脚本，数据库名称为：

```text
xiaoyuanshiwuzhaoling_wang
```

导入方式：

```powershell
cmd /c "mysql -u root -p < schema.sql"
```

## 已处理内容

- 删除过期示例登录 Token
- 脱敏示例身份证号
- 脱敏示例手机号
- 保留演示账号、物品、公告、论坛和视频数据

原始历史 SQL 脚本保存在本机 `.local/original-database/`，该目录已加入 `.gitignore`，不会上传到 GitHub。
