# AI-Admin 接入说明

## 实施方式

本仓库基于芋道 `ruoyi-vue-pro`，复用原生 system 登录、RBAC、分页、字典、异常处理和 MyBatis-Plus。商品、订单、会员统计和 AI 能力直接启用上游模块，沿用上游 DO、Mapper、Service、Controller、权限码和 SQL，不另造重复表：

- `ai-admin-module-member`：会员用户和统计
- `ai-admin-module-mall`：商品、交易、营销和统计
- `ai-admin-module-ai1-springai`：模型供应商、模型、Agent、会话及 AI 调用
- `frontend/admin-vue3`：Vue3 + Element Plus 芋道管理端，包含商城与 AI 页面

商品 SPU/SKU、订单拆分、状态机及库存扣减复用商城模块的数据模型和事务服务。库存扣减依赖数据库条件更新/事务，避免在 Controller 层自行读改库存。

## 数据库

基础 MySQL 初始化脚本为 `sql/mysql/ruoyi-vue-pro.sql`。各业务模块实体和 Mapper 按芋道版本维护；单元测试所用建表片段位于相应模块 `src/test/resources/sql/create_tables.sql`，该片段仅用于测试，不能直接作为生产初始化脚本。AI 模块版本升级脚本位于 `sql/mysql/upgrade/`。部署到新库前需要按所用芋道版本的官方 SQL 包初始化已启用模块；系统菜单与权限码沿用芋道配置。

## 管理后台 API

统一使用芋道登录返回的 `Authorization: Bearer <token>`，分页和响应包装遵从芋道 `CommonResult`/`PageResult`。

| 功能 | 方法与路径 | 权限码示例 |
|---|---|---|
| 后台登录 | `POST /admin-api/system/auth/login` | 登录策略沿用 system |
| 商品分页 | `GET /admin-api/product/spu/page` | `product:spu:query` |
| 商品新建 | `POST /admin-api/product/spu/create` | `product:spu:create` |
| 商品详情 | `GET /admin-api/product/spu/get-detail` | `product:spu:query` |
| 订单分页 | `GET /admin-api/trade/order/page` | `trade:order:query` |
| 订单详情 | `GET /admin-api/trade/order/get-detail` | `trade:order:query` |
| 供应商配置 | `GET/POST /admin-api/ai1/model-provider/{page,create}` | `ai1:model-provider:*` |
| 模型配置 | `GET/POST/PUT/DELETE /admin-api/ai1/model/{page,create,update,delete}` | `ai1:model:*` |
| Agent 提示词 | `/admin-api/ai1/agent/*` | `ai1:agent:*` |
| 后台用户列表 | `GET /admin-api/system/user/page` | `system:user:query` |
| 人员统计汇总/新增趋势 | `GET /admin-api/statistics/member/summary`、`/analyse`、`/register-count-list` | `statistics:member:query` |
| 后台创建订单 | `POST /admin-api/trade/order/create-admin?userId={memberId}` | `trade:order:create` |

商品的分类、价格、库存、图片、描述、上下架等字段遵从芋道 SPU/SKU 模型；上下架使用商品状态接口。订单筛选和状态遵循商城交易订单模块。

## App API

App 端采用芋道会员 token/鉴权和标准响应格式：

| 功能 | 方法与路径 |
|---|---|
| App 登录 | `POST /app-api/member/auth/login`（也支持芋道会员短信等登录方式） |
| 商品列表 | `GET /app-api/product/spu/page` |
| 商品详情 | `GET /app-api/product/spu/get-detail` |
| 提交订单 | `POST /app-api/trade/order/create` |
| 查询个人订单 | `GET /app-api/trade/order/page` |
| 获取当前生效 AI 配置 | `GET /app-api/ai1/app/config`（仅模型公开参数，不含 API Key） |
| AI 对话代理 | `POST /app-api/ai1/app/chat`（传 Agent 编号和消息，密钥仅在服务端使用） |
| AI Agent 列表与会话 | `/app-api/ai1` 需按 App 接入策略实现并验证后开放 |

> AI 供应商 API Key 使用芋道 `EncryptTypeHandler` 加密落库，管理响应仅展示脱敏值；App 配置接口只返回当前默认对话模型的公开参数，对话接口以 App token 识别用户、验证公开可用的 Agent，并由后端代理调用模型。

## 启动与构建

1. 配置 `ai-admin-server/src/main/resources/application.yaml` 的数据库、Redis、租户和文件存储。
2. 开发环境使用 JDK 17+ 和 Maven；当前运行环境的 Java 11 无法验证 Spring AI 依赖的完整启动。
3. 在 `frontend/admin-vue3` 按其 README 安装 Node 依赖，将 `.env.example` 复制为 `.env` 并配置后端 API 地址后启动管理端。
4. 启动 `ai-admin-server` 后登录系统，按需分配 `product:*`、`trade:*`、`member:*`、`ai1:*` 权限。

管理端源代码为独立嵌入副本；上游版本和许可证信息见 `frontend/admin-vue3` 内文件。
