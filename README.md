# AI-Admin

AI-Admin 是基于 [芋道 ruoyi-vue-pro](https://github.com/YunaiV/ruoyi-vue-pro) 单体版开发的后台管理项目。管理端使用 Vue 3 和 Element Plus，后端使用 Spring Boot，沿用原框架的登录、权限、分页、字典和异常处理能力。

## 功能

- 管理员登录与权限控制
- 人员管理与统计
- 商品、库存和订单管理
- 大模型配置与 App 对话代理接口
- 移动端 App 的登录、商品、订单和 AI 配置接口

## 项目结构

- `ai-admin-server/`：后端启动模块
- `ai-admin-module-*/`：系统与业务模块
- `frontend/admin-vue3/`：当前使用的管理后台
- `sql/`：数据库脚本
- `docs/AI-Admin-接入说明.md`：项目接口与接入说明

## 本地运行

数据库、接口路径及运行配置见 [AI-Admin 接入说明](docs/AI-Admin-接入说明.md)。管理端在 `frontend/admin-vue3` 目录安装依赖并运行 `pnpm dev`；后端从 `ai-admin-server` 启动。首次运行前按本地环境配置 MySQL、Redis 与管理端环境变量。

框架的完整安装、部署和代码生成说明请直接查看 [芋道官方文档](https://doc.iocoder.cn/) 与 [芋道官方网站](https://www.iocoder.cn/)。本仓库基于芋道开源项目开发；相关许可证见仓库内的 `LICENSE` 和对应模块的声明。
