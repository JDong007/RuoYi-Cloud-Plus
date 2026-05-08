# Research: 约个喵管理后台（模块1-4）

**Date**: 2026-04-27  
**Feature**: `specs/001-ygm-admin-modules/spec.md`  

## Decisions

### 1) Backend module layout (new ygm-system parent)

**Decision**: Create a new parent module `ruoyi-modules/ygm-system/` (packaging `pom`) and register it in
`ruoyi-modules/pom.xml`. Under that, create separate business modules:

- `ruoyi-modules/ygm-system/ygm-user`
- `ruoyi-modules/ygm-system/ygm-mjs`
- `ruoyi-modules/ygm-system/ygm-mall`
- `ruoyi-modules/ygm-system/ygm-social`
- `ruoyi-modules/ygm-system/ygm-adoption`

**Rationale**: The existing repository already uses module aggregation under `ruoyi-modules/` (e.g.,
`ruoyi-system`, `ruoyi-gen`). Introducing a dedicated “ygm” parent keeps boundaries clear and reduces coupling.

**Alternatives considered**:

- Put everything into existing `ruoyi-system`: rejected (would entangle ygm business with platform/system module).
- Create a single `ygm` module with packages for all subdomains: rejected (harder ownership and dependency control).

### 2) Cross-module “user lookup” contract for ygm-mjs

**Decision**: Add a dedicated API module `ruoyi-api/ygm-api-user/` to host the user lookup contract used by
`ygm-mjs` (and potentially other ygm modules), then expose an RPC service implementation from `ygm-user`.

**Rationale**: The repository already separates “API contracts” into `ruoyi-api/`* modules and business
implementations into `ruoyi-modules/*`. A dedicated ygm user API avoids leaking internal `ygm-user` classes.

**Alternatives considered**:

- Reuse `ruoyi-api-system` `RemoteUserService`: rejected for ygm domain isolation (system user != ygm user table).
- Direct DB joins across modules: rejected (breaks module boundaries; violates contract discipline).

### 3) Data source of truth for schema

**Decision**: Treat `doc/ygm_cat_care.sql` as the schema baseline for this feature, and update it in the same
change set as any schema changes.

**Rationale**: This repo snapshot already includes a full schema export file and a created DB named
`ygm_cat_care`.

### 4) Admin API style (CRUD-first, list/detail/status)

**Decision**: Provide admin APIs focused on:

- list + filter + paging
- detail view
- limited status transitions (enable/disable/audit/publish)

**Rationale**: Matches admin workflows and keeps v1 scope aligned with P1–P3 stories.

### 5) Admin UI scope

**Decision**: Implement admin pages for the same operations as APIs (list/detail/status), without end-user
journeys (orders placing, posting content, etc.).

**Rationale**: This is the management console; user/cleaner apps are explicitly out of scope for this feature.

## Notes / Open items resolved

- The repository already has `ruoyi-api/`* modules for API contracts and `ruoyi-modules/*` for implementations.
- The schema file includes `ygm_user`, `ygm_cleaner_profile`, mall tables, social tables, adoption tables needed
for modules 1-4 admin management.