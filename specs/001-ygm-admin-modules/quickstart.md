# Quickstart: 约个喵管理后台（模块1-4）

**Date**: 2026-04-27  
**Branch**: `001-ygm-admin-modules`  

## Prerequisites

- JDK 17（或更高；与项目 `java.version` 一致即可）
- **Apache Maven 3.6.3+**（根工程使用 `maven-compiler-plugin` 3.14.x，低于 3.6.3 的 Maven 会在编译阶段失败）
- Node.js（满足 `ruoyi-plus-vben5/package.json` 的 `engines`）+ **pnpm**（建议 8+）
- A MySQL instance with database `ygm_cat_care`

## Database

1. Create database: `ygm_cat_care`
2. Import schema baseline from `doc/ygm_cat_care.sql`

## Backend (admin APIs)

The backend is a multi-module Maven project. For this feature, the “约个喵” business modules live under
`ruoyi-modules/ygm-system/` and are expected to be started in a way consistent with the existing platform
quickstart (registry/config center, gateway, and the target module service).

Minimal validation path after implementation:

- Start the service(s) providing:
  - user management APIs
  - cleaner management APIs
  - mall admin APIs
  - social/adoption admin APIs
- Verify list/detail/status update operations for a small set of seeded rows.

## Frontend (admin pages)

Frontend lives in `ruoyi-plus-vben5/`. After implementation:

1. Install deps with pnpm at `ruoyi-plus-vben5/`
2. Start the admin app (typically `apps/web-antd`)
3. Navigate to the “约个喵 / ygm” section:
  - 用户管理（`/ygm/user`）
  - 喵洁士管理（`/ygm/mjs`）
  - 商城（类目/商品/订单；`/ygm/mall/...`）
  - 咪圈治理 → 动态治理（`/ygm/social/moment`）
  - 领养治理 → 送养信息（`/ygm/adoption/listing`）、领养申请（`/ygm/adoption/apply`）

后端需为上述页面配置菜单与 **Sa-Token 权限字**（例如 `ygm:social:moment:*`、`ygm:adoption:listing:*`、`ygm:adoption:apply:*`），否则前端 `v-access` 可能隐藏按钮。

## End-to-end smoke checks

- Users:
  - filter list by phone/status
  - open detail
- Cleaners:
  - open detail and confirm linked user summary shows
  - update a status/progress field and confirm list+detail update consistently
- Mall:
  - create/edit category
  - view product detail with SKUs
  - view order detail with items
- Social:
  - approve/reject a moment with a reason for rejection
- Adoption:
  - view listing detail and application detail