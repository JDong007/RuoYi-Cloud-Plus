# 约个喵（ygm）业务模块

本目录下为「约个喵」业务域的后端实现，按业务边界拆分为多个 Maven 子模块：

- `ygm-user`：用户域（`ygm_user` 等）
- `ygm-mjs`：喵洁士域（`ygm_cleaner_profile` 等）
- `ygm-mall`：商城域
- `ygm-social`：咪圈域
- `ygm-adoption`：领养域

## 约定

- 业务模块间 **禁止直接依赖数据库表/Mapper** 实现跨域读取。
- 跨模块读取用户信息统一通过 `ruoyi-api/ygm-api-user` 提供的 RPC 契约完成。
- 如有数据库结构变更，必须同步更新 `doc/ygm_cat_care.sql`。

