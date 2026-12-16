# `admin_item` 生成代码手动接入记录

本例使用芋道代码生成器下载的 `codegen-Item.zip`，演示一个独立的物品 CRUD。它用于学习生成器；商城模块现有的 SPU/SKU 与交易订单仍使用各自原有表和接口。

1. 在项目当前数据库执行 [`2026-12-17-admin-item-table.sql`](../sql/mysql/upgrade/2026-12-17-admin-item-table.sql)。本机开发环境的后端以 `local` profile 运行，连接 `127.0.0.1:3306/ruoyi-vue-pro-jdk8`。已有表时不会覆盖数据。
2. 在后台“基础设施 → 代码生成”导入 `admin_item`；“生成信息”选单表、管理后台、Vue3 Element Plus；模块名填 `infra`，业务名填 `item`，上级菜单选基础设施。保存后下载 ZIP。
3. ZIP 中 `yudao-module-infra/src/main/java/...` 与 `src/main/resources/...` 按原目录复制到仓库的 `ai-admin-module-infra/`；ZIP 中的 `yudao-ui-admin-vue3/src/views/infra/item/`、`src/api/infra/item/` 分别复制到本仓库的 `frontend/admin-vue3/src/views/infra/item/`、`src/api/infra/item/`。
4. 本项目的后端仍使用 `javax.*`，若生成的代码导入 `jakarta.annotation`、`jakarta.validation` 或 `jakarta.servlet`，参照同模块已有类改用对应 `javax.*`。ZIP 的 `ErrorCodeConstants_手动操作.java` 只是一条待办提示：将其错误码合并到现有 `ai-admin-module-infra/.../enums/ErrorCodeConstants.java`，赋予未使用编号。本次使用 `1_001_202_000`。
5. 检查生成的表单：本次将状态单选框的占位值换成整数 `0` 下架、`1` 上架，将价格和库存改为非负整数输入。其他表也应检查其字典、图片、必填和查询字段是否符合业务。
6. 在数据库执行 [`2026-12-17-admin-item-menu.sql`](../sql/mysql/upgrade/2026-12-17-admin-item-menu.sql)；脚本把菜单放在基础设施下，权限为 `infra:item:*`，可重复执行。其他数据库若基础设施菜单 ID 不为 `2`，先修改脚本中的父菜单 ID。普通管理员需在角色管理里授予新菜单及按钮权限；超级管理员可直接验证。
7. 后端在项目根目录执行 `F:\tools\apache-maven-3.9.11\bin\mvn.cmd -pl ai-admin-server -am -DskipTests=true package`，停掉占用旧 JAR 的后端再运行 `java -jar ai-admin-server/target/yudao-server.jar --spring.profiles.active=local`；前端目录执行 `pnpm build:local`（或运行已有的 Vite 开发服务器）。重新登录刷新菜单后，在“基础设施 → 物品管理”验证新增、查询、编辑、删除。

当前机器已完成导入、菜单写入、后端重新打包和启动；前端构建成功，浏览器登录及增删改查均已验证。测试记录已删除。此模块的库存字段只有普通 CRUD，不包含下单扣库存、金额计算或 App 接口。