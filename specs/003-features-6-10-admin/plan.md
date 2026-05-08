# Implementation Plan: 功能六至十管理后台（查询能力）

**Branch**: `003-features-6-10-admin` | **Date**: 2026-04-29 | **Spec**: [spec.md](spec.md)
**Input**: Feature specification from `/specs/003-features-6-10-admin/spec.md`

## Summary

为"约个喵"平台管理后台新增功能六至十的查询管理能力。本期仅实现列表查询与详情查看（不含增删改），包含：评价系统、寻猫启示、AI猫咪评分、流浪猫救助地图。功能九（AI助手）不在本期范围内。

技术方案：新建 `ygm-operation` Maven 子模块，统一管理上述四个功能的实体、Mapper、Service、AdminController；前端在 `ruoyi-plus-vben5` 管理后台新增对应菜单与页面。救助地图采用 OpenLayers 实现地理可视化。

## Technical Context

**Language/Version**: Java 17 (backend) + TypeScript (frontend)
**Primary Dependencies**: Spring Boot 3.5.x / Spring Cloud 2025.0.x (backend), Vue 3 + Vben5 + antdv-next (frontend)
**Storage**: Relational DB via MyBatis-Plus (project-standard); Redis (where needed)
**Testing**: Maven Surefire (backend) + Vitest/Playwright (frontend, where applicable)
**Target Platform**: Linux server (backend) + modern browsers (frontend)
**Project Type**: Web application (microservice backend + SPA admin frontend)
**Performance Goals**: 列表页 95% 加载 < 3s；地图标记初始渲染 95% < 5s；标记点击详情 < 1s
**Constraints**: 本期仅限查询（列表 + 详情），不含增删改；功能九排除；OpenLayers 用于地图
**Scale/Scope**: 后台管理查询功能，面向平台管理员，并发量低（内部运营使用）

## Constitution Check

*GATE: Must pass before Phase 0 research. Re-check after Phase 1 design.*

Gates (from `.specify/memory/constitution.md`):
- [x] Frontend/back boundary respected: frontend changes only in `ruoyi-plus-vben5/` and backend elsewhere
- [x] API contract clarity: request/response + validation + error mapping documented
- [x] Security defaults: protected endpoints by default; no sensitive data in logs
- [x] Quality gates: backend compiles/tests; frontend typecheck/lint/build for affected app
- [x] Observability: meaningful logs/errors for production diagnosis

## Project Structure

### Documentation (this feature)

```text
specs/003-features-6-10-admin/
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
pom.xml
ruoyi-modules/ygm-system/
├── pom.xml                    # add ygm-operation module
├── ygm-admin/
│   └── pom.xml                # add ygm-operation dependency
└── ygm-operation/             # NEW MODULE
    ├── pom.xml
    └── src/main/java/org/dromara/ygm/operation/
        ├── controller/
        │   ├── YgmEvaluationAdminController.java
        │   ├── YgmLostCatAdminController.java
        │   ├── YgmAiScoreAdminController.java
        │   └── YgmRescueMapAdminController.java
        ├── domain/
        │   ├── YgmEvaluation.java
        │   ├── YgmLostCat.java
        │   ├── YgmLostCatClue.java
        │   ├── YgmAiScore.java
        │   ├── YgmFeedingPoint.java
        │   └── vo/
        │       ├── YgmEvaluationVo.java
        │       ├── YgmLostCatVo.java
        │       ├── YgmAiScoreVo.java
        │       └── YgmFeedingPointVo.java
        ├── mapper/
        │   ├── YgmEvaluationMapper.java
        │   ├── YgmLostCatMapper.java
        │   ├── YgmLostCatClueMapper.java
        │   ├── YgmAiScoreMapper.java
        │   └── YgmFeedingPointMapper.java
        └── service/
            ├── IYgmEvaluationAdminService.java
            ├── IYgmLostCatAdminService.java
            ├── IYgmAiScoreAdminService.java
            ├── IYgmRescueMapAdminService.java
            └── impl/
                ├── YgmEvaluationAdminServiceImpl.java
                ├── YgmLostCatAdminServiceImpl.java
                ├── YgmAiScoreAdminServiceImpl.java
                └── YgmRescueMapAdminServiceImpl.java

# Frontend (Vben5 monorepo)
ruoyi-plus-vben5/
├── apps/web-antd/src/
│   ├── router/
│   │   └── ygm-operation.ts          # NEW: operation module routes
│   └── views/
│       └── ygm-operation/
│           ├── evaluation/
│           │   ├── index.vue
│           │   └── detail.vue
│           ├── lost-cat/
│           │   ├── index.vue
│           │   └── detail.vue
│           ├── ai-score/
│           │   ├── index.vue
│           │   └── detail.vue
│           └── rescue-map/
│               ├── index.vue
│               └── detail.vue
```

**Structure Decision**: 新建 `ygm-operation` 模块统一管理四个运营查询功能，避免为每个小功能单独创建模块导致碎片化。该模块遵循现有项目结构（controller/domain/mapper/service），AdminController 提供后台查询接口。前端在 `ruoyi-plus-vben5/apps/web-antd` 下新增 `ygm-operation` 视图目录。

## Complexity Tracking

> **No constitution violations identified.**

| Violation | Why Needed | Simpler Alternative Rejected Because |
|-----------|------------|-------------------------------------|
| N/A | N/A | N/A |
