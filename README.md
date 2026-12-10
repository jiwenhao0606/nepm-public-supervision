# 环保公众监督系统（NEPM）

> 基于 Spring Boot + Vue 3 + MySQL 的前后端分离项目，面向"公众发现—网格处置—管理统计"的环境监督闭环。

## 项目简介

系统把环境问题的发现、上报、派单、处置和数据统计串成一条完整链路，按角色拆成三个独立前端：

| 端 | 目录 | 默认端口 | 使用角色 | 主要功能 |
|---|---|---|---|---|
| 公众监督员端 | `nepweb/neps` | 8081 | 普通公众 | 注册、登录、选择所属网格、按 AQI 指标上报环境问题、查看自己的反馈记录 |
| 网格员端 | `nepweb/nepg` | 8083 | 网格员 | 登录、查看本网格待处理反馈、查看反馈详情并处置 |
| 系统管理员端 | `nepweb/nepm` | 8082 | 管理员 | 反馈列表/详情、反馈指派、统计报表（省份项统计、AQI 分布、AQI 趋势、其他统计）、天气看板 |

后端统一提供 REST 接口，三个前端通过 `axios` 调用同一套服务。

## 技术栈

**后端**

- Spring Boot 2.6.13（Java 8）
- MyBatis-Plus（`BaseMapper` + 注解 SQL）
- MySQL 8（`utf8mb4`）
- Swagger 2 / springfox + swagger-bootstrap-ui（在线接口文档）
- Lombok、fastjson2
- 豆包（火山方舟）大模型接口：AI 智能体根据公众的现场文字描述判断空气质量等级，并生成规范的反馈内容

**前端**

- Vue 3 + Vite
- Element Plus、ECharts / vue-echarts（统计图表）
- Vue Router、Pinia（管理员端）
- Axios（统一 `baseURL` 指向后端 `/nepm`）

## 系统结构

```mermaid
flowchart LR
    A[公众监督员端<br/>neps :8081] -->|上报反馈| S[Spring Boot 后端<br/>:8080/nepm]
    B[网格员端<br/>nepg :8083] -->|查询/处置| S
    C[系统管理员端<br/>nepm :8082] -->|指派/统计| S
    S --> DB[(MySQL<br/>nepm)]
    S --> AI[豆包大模型<br/>AQI 智能判定]
```

## 目录结构

```
.
├── nepmserver/                 # 后端 Spring Boot 工程
│   ├── src/main/java/com/neusoft/nepm/
│   │   ├── controller/         # 10 个 REST 控制器
│   │   ├── service/            # 业务接口与实现
│   │   ├── mapper/             # MyBatis-Plus Mapper
│   │   ├── po/                 # 实体类
│   │   ├── config/             # AI 配置
│   │   └── utils/              # 跨域、分页、Swagger、字符串校验
│   └── src/main/resources/application.yaml
├── nepweb/
│   ├── neps/                   # 公众监督员端（Vue 3）
│   ├── nepg/                   # 网格员端（Vue 3）
│   └── nepm/                   # 系统管理员端（Vue 3）
└── nep-sql/nep.sql             # 建库建表 + 初始数据
```

数据表共 8 张：`admins`、`supervisor`、`grid_member`、`grid_province`、`grid_city`、`aqi`、`aqi_feedback`、`statistics`。

## 快速开始

### 方式一：Docker 一键启动（推荐）

```bash
docker compose up -d --build
```

首次构建约 5–10 分钟（拉取 Maven 依赖与 npm 包），完成后直接访问：

| 端 | 地址 |
|---|---|
| 公众监督员端 | http://localhost:8081 |
| 管理员端 | http://localhost:8082 |
| 网格员端 | http://localhost:8083 |
| 后端接口 | http://localhost:8080/nepm |

数据库表结构与初始数据由容器首次启动时自动导入，无需手工建库。

### 方式二：本地手动启动

#### 1. 初始化数据库

```bash
mysql -u root -p -e "CREATE DATABASE IF NOT EXISTS nepm DEFAULT CHARSET utf8mb4;"
mysql -u root -p nepm < nep-sql/nep.sql
```

#### 2. 启动后端

数据库密码与 AI 密钥通过环境变量注入，仓库里不保存明文：

```bash
# Windows PowerShell
$env:NEPM_DB_PASSWORD="你的数据库密码"
$env:DOUBAO_API_KEY="你的方舟 API Key"
$env:DOUBAO_RESOURCE_ID="你的资源 ID"

cd nepmserver
mvn spring-boot:run
```

启动后接口地址为 `http://localhost:8080/nepm`，接口文档见 `http://localhost:8080/nepm/doc.html`。

#### 3. 启动三个前端

```bash
cd nepweb/neps && npm install && npm run dev   # 8081
cd nepweb/nepg && npm install && npm run dev   # 8083
cd nepweb/nepm && npm install && npm run dev   # 8082
```

### 初始账号

| 角色 | 账号 | 密码 |
|---|---|---|
| 系统管理员 | `admin` | `123` |

公众监督员可在注册页自行注册，网格员账号由管理员维护。

## 说明

- `application.yaml` 中的数据库口令与大模型密钥已改为环境变量占位，克隆后需自行配置。
- 项目为课程实践作品，重点在于完整跑通"上报—指派—处置—统计"的业务闭环与三端权限划分。

## 作者

纪文昊 · 哈尔滨华德学院 数据科学与信息工程学院 软件工程
