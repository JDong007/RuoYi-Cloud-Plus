<!--
Sync Impact Report

- Version change: 1.1.0 → 1.1.1
- Modified principles:
  - N/A (technology stack clarification only)
- Added sections: N/A
- Removed sections: N/A
- Templates requiring updates:
  - ✅ updated: .specify/templates/plan-template.md (added antdv-next to frontend dependencies)
  - ✅ updated: .specify/memory/constitution.md (clarified frontend UI library)
  - ✅ updated: .specify/templates/tasks-template.md (no change needed)
  - ✅ updated: .specify/templates/spec-template.md (kept generic; no constitution-coupled gates)
  - ✅ updated: .specify/templates/checklist-template.md (kept generic)
  - ✅ updated: .specify/templates/agent-file-template.md (kept generic)
- Deferred TODOs:
  - TODO(RATIFICATION_DATE): original adoption date is unknown in this repo snapshot
-->

# RuoYi-Cloud-Plus Constitution

## Core Principles

### I. Frontend/Backend Boundary Is a Contract
- The frontend project is **only** `ruoyi-plus-vben5/`; everything else in the repo is backend.
- Cross-boundary changes MUST be expressed as an explicit API contract change:
  - backend: controller/request/response/validation + API docs
  - frontend: typed client usage + UI adaptation
- The frontend MUST NOT reach into backend implementation details (DB schema, internal enums without mapping, etc.).
- When an API is changed, backward compatibility MUST be evaluated (see Principle V).

### II. Production-Safe Defaults (Security & Data Protection)
- All new endpoints MUST be protected by the project’s auth/permission model (Sa-Token/JWT) unless explicitly public.
- Input validation MUST be enforced at the boundary (request DTO validation); no “trusting frontend”.
- Sensitive data MUST be protected end-to-end:
  - storage: use existing encryption/desensitization mechanisms where applicable
  - logs: MUST NOT print secrets/tokens/plaintext sensitive fields
- Multi-tenant and data-scope behaviors MUST be preserved; changes MUST NOT silently bypass tenant/data-permission filters.

### III. Quality Gates Are Non-Negotiable
- Backend changes MUST compile and pass the module’s tests (if present) before merging.
- Frontend changes MUST pass typecheck/lint/build for the affected app/package before merging.
- Formatting is enforced by repository tooling; do not land large unformatted diffs.
- If a change risks runtime impact (auth, gateway, config, persistence), it MUST include a minimal verification path (see Section “Development Workflow & Quality Gates”).

### IV. Observability First (Logs, Metrics, Traces)
- New backend capabilities MUST be diagnosable in production:
  - structured logs at key state transitions and error boundaries
  - meaningful error codes/messages returned to callers (no “unknown error”)
- When integrating with messaging, gateway, or distributed calls, tracing context MUST be preserved where the stack supports it.
- Operational concerns (timeouts, retries, idempotency, rate limiting) MUST be considered for remote calls.

### V. Compatibility & Change Management
- Breaking API changes MUST be avoided by default. If unavoidable, the change MUST include:
  - migration plan (what changes, who updates first, rollout steps)
  - compatibility strategy (new endpoint/versioned field/feature flag)
- Database changes MUST be forward-compatible with existing deployments (avoid destructive operations without a rollback story).
- Database schema is currently tracked via `doc/ygm_cat_care.sql` and MUST be kept in sync with backend code:
  - Any schema change MUST update `doc/ygm_cat_care.sql` in the same change set.
  - If a change is risky or destructive, include an explicit rollback SQL snippet in the feature plan.
- Keep solutions as simple as possible: prefer extending existing modules/patterns over introducing new frameworks.

## Technology Stack & Architecture Constraints

### Backend (all directories except `ruoyi-plus-vben5/`)
- Java microservices based on **Spring Boot 3.5.x**, **Spring Cloud 2025.0.x**, **JDK 17**.
- Multi-module Maven project; prefer adding capabilities as modules/plugins consistent with existing structure.
- Persistence: MyBatis/MyBatis-Plus (and existing extensions). Prefer consistent patterns over custom ORM layers.
- Core infrastructure commonly present in this stack (use existing integration if applicable): Nacos, Gateway, Dubbo, Sentinel, Seata, Redis/Redisson, MQ, Prometheus/Grafana, SkyWalking.
- Database (current project): `ygm_cat_care` (schema export at `doc/ygm_cat_care.sql`)

### Frontend (`ruoyi-plus-vben5/`)
- Vben5 monorepo, **Vue 3 + TypeScript**, Node 20+ with **pnpm** and **turbo**.
- UI component library: **antdv-next** (the Vue 3 successor to `ant-design-vue`; NOT the legacy `ant-design-vue` v1/v3 branch).
- Primary app likely lives under `ruoyi-plus-vben5/apps/web-antd/` (do not assume other apps are deployed unless specified).

### Shared Constraints
- Prefer contract-driven integration: document request/response shapes and error handling.
- Do not introduce new foundational technologies without clear necessity and migration plan.

## Development Workflow & Quality Gates

### Workflow
- Changes SHOULD be small and reviewable: one concern per change set where practical.
- Frontend + backend changes for the same feature MUST be coordinated via the API contract.
- Keep configuration environment-aware (dev/prod profiles); avoid hardcoding endpoints/credentials.

### Minimal Verification (by impact)
- Frontend-only UI change: typecheck + lint + build for the affected app.
- Backend-only change without contract change: compile + module tests (if present) + local smoke path.
- API contract change: backend compile/tests + frontend compile/typecheck + at least one end-to-end request path.
- Gateway/auth/config/persistence changes: include a short “how to verify” checklist in the feature plan.

## Governance
<!-- Example: Constitution supersedes all other practices; Amendments require documentation, approval, migration plan -->

This constitution defines non-negotiable engineering rules for this repository.

### Amendment Procedure
- Any amendment MUST:
  - update `.specify/memory/constitution.md`
  - include a short rationale and impact notes in the Sync Impact Report section
  - update dependent templates in `.specify/templates/` when the constitution changes required gates/sections

### Versioning Policy
- The constitution uses semantic versioning \(MAJOR.MINOR.PATCH\):
  - **MAJOR**: incompatible governance/principle removals or redefinitions
  - **MINOR**: new principle/section, or materially expanded mandatory guidance
  - **PATCH**: clarifications/wording/typos without changing requirements

### Compliance Expectations
- Feature plans MUST include a “Constitution Check” section and list the relevant gates.
- Reviews MUST check for: boundary contract adherence, security defaults, quality gates, and observability.

**Version**: 1.1.1 | **Ratified**: TODO(RATIFICATION_DATE): unknown original adoption date | **Last Amended**: 2026-04-29
