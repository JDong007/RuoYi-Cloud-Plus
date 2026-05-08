# Implementation Plan: [FEATURE]

**Branch**: `[###-feature-name]` | **Date**: [DATE] | **Spec**: [link]
**Input**: Feature specification from `/specs/[###-feature-name]/spec.md`

**Note**: This template is filled in by the `/speckit.plan` command. See `.specify/templates/plan-template.md` for the execution workflow.

## Summary

[Extract from feature spec: primary requirement + technical approach from research]

## Technical Context

<!--
  ACTION REQUIRED: Replace the content in this section with the technical details
  for the project. The structure here is presented in advisory capacity to guide
  the iteration process.
-->

**Language/Version**: Java 17 (backend) + TypeScript (frontend)  
**Primary Dependencies**: Spring Boot 3.5.x / Spring Cloud 2025.0.x (backend), Vue 3 + Vben5 + antdv-next (frontend)  
**Storage**: Relational DB via MyBatis-Plus (project-standard); Redis (where needed)  
**Testing**: Maven Surefire (backend) + Vitest/Playwright (frontend, where applicable)  
**Target Platform**: Linux server (backend) + modern browsers (frontend)
**Project Type**: Web application (microservice backend + SPA admin frontend)  
**Performance Goals**: [Fill feature-specific goals if relevant; otherwise N/A]  
**Constraints**: [Fill feature-specific constraints if relevant; otherwise N/A]  
**Scale/Scope**: [Fill feature-specific scope; otherwise N/A]

## Constitution Check

*GATE: Must pass before Phase 0 research. Re-check after Phase 1 design.*

Gates (from `.specify/memory/constitution.md`):
- Frontend/back boundary respected: frontend changes only in `ruoyi-plus-vben5/` and backend elsewhere
- API contract clarity: request/response + validation + error mapping documented
- Security defaults: protected endpoints by default; no sensitive data in logs
- Quality gates: backend compiles/tests; frontend typecheck/lint/build for affected app
- Observability: meaningful logs/errors for production diagnosis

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
<!--
  ACTION REQUIRED: Replace the placeholder tree below with the concrete layout
  for this feature. Delete unused options and expand the chosen structure with
  real paths (e.g., apps/admin, packages/something). The delivered plan must
  not include Option labels.
-->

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

## Complexity Tracking

> **Fill ONLY if Constitution Check has violations that must be justified**

| Violation | Why Needed | Simpler Alternative Rejected Because |
|-----------|------------|-------------------------------------|
| [e.g., 4th project] | [current need] | [why 3 projects insufficient] |
| [e.g., Repository pattern] | [specific problem] | [why direct DB access insufficient] |
