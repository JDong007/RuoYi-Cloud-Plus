# Quickstart: 约个喵管理后台（模块1-4）

**Date**: 2026-04-27  
**Branch**: `001-ygm-admin-modules`  

## Prerequisites

- JDK 17
- Node.js (compatible with `ruoyi-plus-vben5` engines) + pnpm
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
  - 用户管理
  - 喵洁士管理
  - 商城（类目/商品/SKU/订单）
  - 咪圈治理
  - 领养治理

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