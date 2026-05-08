# Implementation Plan: 商城后台增删改功能

**Branch**: `002-mall-crud` | **Date**: 2026-04-29 | **Spec**: [specs/002-mall-crud/spec.md](specs/002-mall-crud/spec.md)
**Input**: Feature specification from `/specs/002-mall-crud/spec.md`

**Note**: This template is filled in by the `/speckit.plan` command. See `.specify/templates/plan-template.md` for the execution workflow.

## Summary

为商城后台管理系统补充完整的增删改能力，覆盖商品、分类、品牌、订单四大模块。当前系统已具备列表查询和详情查看能力，本计划聚焦补齐新增、编辑、删除、批量操作等核心管理功能，同时新增品牌管理模块。

## Technical Context

**Language/Version**: Java 17 (backend) + TypeScript (frontend)
**Primary Dependencies**: Spring Boot 3.5.x / Spring Cloud 2025.0.x (backend), Vue 3 + Vben5 + antdv-next (frontend)
**Storage**: Relational DB via MyBatis-Plus (project-standard); Redis (where needed)
**Testing**: Maven Surefire (backend) + Vitest/Playwright (frontend, where applicable)
**Target Platform**: Linux server (backend) + modern browsers (frontend)
**Project Type**: Web application (microservice backend + SPA admin frontend)
**Performance Goals**: 单条增删改操作响应时间 < 2s; 批量操作 < 5s (100条)
**Constraints**: 需兼容现有软删除机制 (deletedAt); 分类删除需校验关联商品; 订单状态流转需记录日志
**Scale/Scope**: 后台管理功能，预期并发量中等（管理员级别）

## Constitution Check

*GATE: Must pass before Phase 0 research. Re-check after Phase 1 design.*

Gates (from `.specify/memory/constitution.md`):
- Frontend/back boundary respected: frontend changes only in `ruoyi-plus-vben5/` and backend elsewhere ✅
- API contract clarity: request/response + validation + error mapping documented ✅ (contracts/ 将在 Phase 1 产出)
- Security defaults: protected endpoints by default; no sensitive data in logs ✅ (沿用 Sa-Token 权限注解)
- Quality gates: backend compiles/tests; frontend typecheck/lint/build for affected app ✅
- Observability: meaningful logs/errors for production diagnosis ✅ (沿用 ServiceException 模式)

## Project Structure

### Documentation (this feature)

```text
specs/002-mall-crud/
├── plan.md              # This file (/speckit.plan command output)
├── research.md          # Phase 0 output (/speckit.plan command)
├── data-model.md        # Phase 1 output (/speckit.plan command)
├── quickstart.md        # Phase 1 output (/speckit.plan command)
├── contracts/           # Phase 1 output (/speckit.plan command)
└── tasks.md             # Phase 2 output (/speckit.tasks command - NOT created by /speckit.plan)
```

### Source Code (repository root)

```text
# Backend (Maven multi-module at repository root)
ruoyi-modules/ygm-system/ygm-mall/
├── src/main/java/org/dromara/ygm/mall/
│   ├── controller/           # Admin controllers (增删改接口)
│   ├── service/              # Service interfaces + implementations
│   ├── domain/               # Entity / BO / VO
│   ├── mapper/               # MyBatis-Plus mappers
│   └── mapper/xml/           # XML mappers (if needed)

# Frontend (Vben5 monorepo)
ruoyi-plus-vben5/apps/web-antd/
├── src/api/ygm/mall.ts       # API client (alova)
├── src/views/ygm/mall/
│   ├── product/              # 商品列表 + 详情抽屉 + 表单
│   ├── category/             # 分类列表 + 详情抽屉 + 表单
│   ├── brand/                # 品牌列表 + 详情抽屉 + 表单 (新增)
│   └── order/                # 订单列表 + 详情抽屉 + 状态修改
└── src/router/routes/modules/ygm.ts  # 路由配置
```

**Structure Decision**: 复用现有 ygm-mall 模块和 web-antd mall 视图目录结构，在此基础上扩展 CRUD 接口和表单组件。品牌模块为全新功能，需新建 brand/ 目录。

## Complexity Tracking

> **Fill ONLY if Constitution Check has violations that must be justified**

| Violation | Why Needed | Simpler Alternative Rejected Because |
|-----------|------------|-------------------------------------|
| N/A | N/A | N/A |
