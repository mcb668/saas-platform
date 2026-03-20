# SaaS应用管理平台对接系统

## 项目概述

本项目是与远端SaaS系统进行对接的管理平台，提供OAuth2单点登录、用户信息管理、企业业务管理、带宽包管理、成员业务管理等功能。

## 技术栈

### 后端
- Java 17
- Spring Boot 3.2
- MyBatis Plus 3.5
- MySQL 8.0

### 前端
- Vue 3
- Element Plus
- Vite
- Pinia

## 项目结构

```
.
├── saas-platform-backend/     # 后端项目
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/com/saas/platform/
│   │   │   │   ├── config/          # 配置类
│   │   │   │   ├── controller/      # 控制器
│   │   │   │   ├── dto/             # 数据传输对象
│   │   │   │   ├── entity/          # 实体类
│   │   │   │   ├── exception/       # 异常处理
│   │   │   │   ├── mapper/          # MyBatis Mapper
│   │   │   │   ├── service/         # 服务层
│   │   │   │   └── util/            # 工具类
│   │   │   └── resources/
│   │   │       ├── application.yml  # 配置文件
│   │   │       └── init.sql         # 数据库初始化脚本
│   │   └── pom.xml
│   └── Dockerfile
├── saas-platform-frontend/    # 前端项目
│   ├── src/
│   │   ├── api/               # API接口
│   │   ├── assets/            # 静态资源
│   │   ├── components/        # 组件
│   │   ├── router/            # 路由
│   │   ├── stores/            # 状态管理
│   │   └── views/             # 页面
│   ├── package.json
│   └── Dockerfile
└── docker/                    # Docker部署
    ├── docker-compose.yml
    └── .env.example
```

## 接口列表

| 接口编码 | 接口名称 | 方法 | 路径 |
|---------|---------|------|------|
| SaaS1001 | OAuth2单点鉴权 | POST | /restful/services/oauth2/authorization |
| SaaS2001 | 获取用户基本信息 | GET | /restful/services/user/info |
| SaaS0001 | 企业业务开通与变更 | POST | /restful/services/enterprise/business |
| SaaS0002 | 带宽包业务 | POST | /restful/services/bandwidth/package |
| SaaS0003 | 成员业务开通 | POST | /restful/services/member/business |
| SaaS0004 | 成员业务状态变更 | POST | /restful/services/member/status/change |

## 快速开始

### 方式一：Docker Compose部署（推荐）

1. 进入docker目录
```bash
cd docker
```

2. 创建环境变量文件
```bash
cp .env.example .env
# 编辑.env文件，填入实际的配置信息
```

3. 启动服务
```bash
docker-compose up -d
```

4. 访问系统
- 前端：http://localhost
- 后端API：http://localhost:8080
- Swagger文档：http://localhost:8080/swagger-ui.html

### 方式二：本地开发

#### 后端启动

1. 确保已安装JDK 17和Maven
2. 创建MySQL数据库并执行初始化脚本
```bash
mysql -u root -p < saas-platform-backend/src/main/resources/init.sql
```

3. 修改配置文件`application.yml`中的数据库连接信息

4. 启动后端
```bash
cd saas-platform-backend
mvn spring-boot:run
```

#### 前端启动

1. 确保已安装Node.js 20+
```bash
cd saas-platform-frontend
pnpm install
pnpm dev
```

2. 访问前端开发服务器：http://localhost:3000

## 签名说明

接口请求签名生成规则：
1. 对`client_id`、`client_key`、`timestamp`按顺序拼接
2. 格式：`client_id=xxxclient_key=xxxtimestamp=xxx`
3. 使用MD5加密，结果转大写

## 加密说明

敏感字段使用AES-128-CBC加密：
- 加密模式：AES-128-CBC
- 密钥：32位十六进制字符串
- 偏移量：16位字符串

## 环境变量

| 变量名 | 说明 | 默认值 |
|--------|------|--------|
| MYSQL_HOST | MySQL主机地址 | localhost |
| MYSQL_PORT | MySQL端口 | 3306 |
| MYSQL_USER | MySQL用户名 | root |
| MYSQL_PASSWORD | MySQL密码 | root123 |
| SAAS_CLIENT_ID | SaaS客户端ID | 123456 |
| SAAS_CLIENT_KEY | SaaS客户端密钥 | - |
| SAAS_SECRET | AES加密密钥 | - |
| SAAS_IV | AES偏移量 | - |

## 许可证

MIT License
