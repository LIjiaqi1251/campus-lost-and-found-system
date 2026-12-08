# 校园失物招领网站

一个包含 H5 用户端、Vue 管理端和 Spring Boot 后端的校园失物招领系统，支持失物登记、拾物登记、物品挂失、留言评论、论坛、公告、宣传视频和后台管理。

## 技术栈

- 后端：Java 8、Spring Boot 2.2.2、MyBatis-Plus、MySQL
- 管理端：Vue 2、Element UI、Vue CLI 4
- 用户端：HTML、Layui、jQuery、Bootstrap
- 数据库：MySQL 5.7 或 8.0

## 项目结构

```text
校园失物招领网站/
├── backend/
│   ├── src/main/java/
│   ├── src/main/resources/
│   │   ├── application.yml
│   │   ├── front/         H5 用户端页面
│   │   ├── mapper/        MyBatis 映射文件
│   │   └── static/upload/ 演示图片和视频
│   └── pom.xml
├── admin/
│   ├── src/               Vue 管理端源码
│   ├── public/
│   ├── package.json
│   └── vue.config.js
├── database/
│   └── schema.sql         脱敏后的数据库结构及演示数据
├── .env.example
├── .gitattributes
├── .gitignore
└── README.md
```

## 功能模块

- 用户注册、登录和个人中心
- 失物招领信息发布、查询和详情
- 物品挂失信息发布
- 留言与回复
- 校园论坛
- 公告管理
- 宣传视频
- 文件上传
- 管理员数据维护和统计

## 运行环境

建议使用以下版本，较新的 Node.js 与当前 `node-sass` 版本可能不兼容：

```text
JDK 8
Maven 3.6+
MySQL 5.7 或 8.0
Node.js 16
npm 8
```

## 1. 初始化数据库

先启动 MySQL，然后导入：

```powershell
cmd /c "mysql -u root -p < database\schema.sql"
```

数据库名称：

```text
xiaoyuanshiwuzhaoling_wang
```

脚本包含演示账号和测试数据。演示管理员账号为：

```text
用户名：admin
密码：admin
```

该账号仅用于本地课程演示，部署到公开环境前必须修改密码。

## 2. 配置数据库连接

后端通过环境变量读取数据库配置，不在源码中保存密码。

PowerShell 示例：

```powershell
$env:DB_URL="jdbc:mysql://127.0.0.1:3306/xiaoyuanshiwuzhaoling_wang?useUnicode=true&characterEncoding=utf-8&useJDBCCompliantTimezoneShift=true&useLegacyDatetimeCode=false&serverTimezone=GMT%2B8"
$env:DB_USERNAME="root"
$env:DB_PASSWORD="你的MySQL密码"
```

变量说明：

| 变量 | 说明 |
| --- | --- |
| `DB_URL` | MySQL JDBC 连接地址 |
| `DB_USERNAME` | MySQL 用户名 |
| `DB_PASSWORD` | MySQL 密码 |

## 3. 启动后端

```powershell
cd backend
mvn spring-boot:run
```

启动后访问：

```text
http://localhost:8080/xiaoyuansiwuzhaoling/front/index.html
```

后端接口前缀：

```text
http://localhost:8080/xiaoyuansiwuzhaoling
```

## 4. 启动 Vue 管理端

另开一个 PowerShell 窗口：

```powershell
cd admin
npm install
npm run serve
```

管理端地址：

```text
http://localhost:8081
```

开发服务器会把 `/xiaoyuansiwuzhaoling` 请求代理到后端 `8080` 端口。

如需修改后端地址，可复制 `admin/.env.example` 为 `admin/.env.local`，再修改：

```text
VUE_APP_API_BASE_URL=http://localhost:8080/xiaoyuansiwuzhaoling/
```

## 构建

后端打包：

```powershell
cd backend
mvn clean package
```

管理端打包：

```powershell
cd admin
npm run build
```

## 安全说明

- 数据库密码使用环境变量，不提交到仓库。
- `.env`、`.idea`、`node_modules`、`target` 和本机原始脚本均已忽略。
- 公开部署前应修改演示管理员密码，并检查文件上传权限、跨域策略和接口鉴权。
- 数据库演示数据已去除登录 Token，并对示例身份证号和手机号进行了脱敏。
- 项目使用的是课程开发阶段的旧版依赖，正式生产部署前建议升级 Spring Boot、Shiro、Fastjson 和相关前端依赖。

## GitHub 上传

当前目录已经按独立仓库结构整理。创建空仓库后，可通过 GitHub Desktop 发布，或使用：

```powershell
git init -b main
git add .
git commit -m "Initial commit: Campus lost and found system"
git remote add origin https://github.com/<你的账号>/<仓库名>.git
git push -u origin main
```
