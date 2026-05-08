# Implementation Plan: 约个喵管理后台（模块1-4）

**Branch**: `001-ygm-admin-modules` | **Date**: 2026-04-27 | **Spec**: `specs/001-ygm-admin-modules/spec.md`
**Input**: Feature specification from `/specs/001-ygm-admin-modules/spec.md`

**Note**: This template is filled in by the `/speckit.plan` command. See `.specify/templates/plan-template.md` for the execution workflow.

## Summary

Deliver admin backend APIs + admin UI pages for modules 1-4:

- P1: User management + Cleaner (喵洁士) management with cross-module user lookups
- P2: Mall basic data maintenance + order views
- P3: Social content governance + Adoption governance views

Implementation approach:

- Backend: add `ruoyi-modules/ygm-system/` as new module aggregator, then add child modules:
`ygm-user`, `ygm-mjs`, `ygm-mall`, `ygm-social`, `ygm-adoption`
- Shared API: add `ruoyi-api/ygm-api-user/` for Dubbo-style cross-module user queries used by `ygm-mjs`
- Frontend: implement admin pages in `ruoyi-plus-vben5/apps/web-antd/` aligned to existing routing/menu conventions

## Technical Context

**Language/Version**: Java 17 (backend) + TypeScript (frontend)  
**Primary Dependencies**: Spring Boot 3.5.x / Spring Cloud 2025.0.x (backend), Vue 3 + Vben5 (frontend)  
**Storage**: Relational DB via MyBatis-Plus (project-standard); Redis (where needed)  
**Testing**: Maven Surefire (backend) + Vitest/Playwright (frontend, where applicable)  
**Target Platform**: Linux server (backend) + modern browsers (frontend)
**Project Type**: Web application (microservice backend + SPA admin frontend)  
**Performance Goals**: [Fill feature-specific goals if relevant; otherwise N/A]  
**Constraints**: Database is `ygm_cat_care`; schema baseline is `doc/ygm_cat_care.sql`  
**Scale/Scope**: Admin-only scope for modules 1-4; user/cleaner apps are out of scope for this feature

## Constitution Check

*GATE: Must pass before Phase 0 research. Re-check after Phase 1 design.*

Gates (from `.specify/memory/constitution.md`):

- Frontend/back boundary respected: frontend changes only in `ruoyi-plus-vben5/` and backend elsewhere
- API contract clarity: request/response + validation + error mapping documented
- Security defaults: protected endpoints by default; no sensitive data in logs
- Quality gates: backend compiles/tests; frontend typecheck/lint/build for affected app
- Observability: meaningful logs/errors for production diagnosis
- DB change discipline: schema changes must update `doc/ygm_cat_care.sql` in same change set

## Project Structure

### Documentation (this feature)

```text
specs/[###-feature]/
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
ruoyi-auth/
ruoyi-gateway/          # Spring Cloud Gateway
ruoyi-gateway-mvc/      # MVC gateway variant (if used)
ruoyi-modules/          # business modules (system/gen/job/workflow/resource/...)
ruoyi-common/           # shared libs/boms/starters
ruoyi-api/              # shared API contracts
ruoyi-visual/           # nacos/monitor/seata/snailjob/etc
ruoyi-example/          # demos/tests/examples

# Frontend (Vben5 monorepo)
ruoyi-plus-vben5/
├── apps/
│   └── web-antd/        # primary SPA (most changes land here)
└── packages/            # shared packages used by apps
```

**Structure Decision**: [Document the selected structure and reference the real
directories captured above]

Structure Decision:

- Backend business modules for “约个喵” live under `ruoyi-modules/ygm-system/` as a dedicated parent module.
- Cross-module user lookup contract for `ygm-mjs` is provided via `ruoyi-api/ygm-api-user/` and consumed over RPC.
- Admin UI lives in `ruoyi-plus-vben5/apps/web-antd/` with module pages grouped under an “ygm” area.

## Complexity Tracking

> **Fill ONLY if Constitution Check has violations that must be justified**


| Violation                  | Why Needed         | Simpler Alternative Rejected Because |
| -------------------------- | ------------------ | ------------------------------------ |
| [e.g., 4th project]        | [current need]     | [why 3 projects insufficient]        |
| [e.g., Repository pattern] | [specific problem] | [why direct DB access insufficient]  |


