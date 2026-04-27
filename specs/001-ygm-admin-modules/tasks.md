---

description: "Tasks for admin modules 1-4 implementation"
---

# Tasks: 约个喵管理后台（模块1-4）

**Input**: Design documents from `/specs/001-ygm-admin-modules/`  
**Prerequisites**: plan.md (required), spec.md (required for user stories), research.md, data-model.md, contracts/, quickstart.md  

**Tests**: Tests are OPTIONAL. This feature spec did not request tests explicitly, so test tasks are omitted.  

**Organization**: Tasks are grouped by user story to enable independent implementation and testing of each story.  

## Format: `[ID] [P?] [Story] Description`

- **[P]**: Can run in parallel (different files, no dependencies)  
- **[Story]**: Which user story this task belongs to (e.g., US1, US2, US3)  
- Each task includes exact file paths.  

## Phase 1: Setup (Shared Infrastructure)

**Purpose**: Establish the required repo/module structure for ygm business domains and admin UI area.

- [x] T001 Add ygm module aggregator `ruoyi-modules/ygm-system/pom.xml`
- [x] T002 Update module list in `ruoyi-modules/pom.xml` to include `ygm-system`
- [x] T003 [P] Add child module `ruoyi-modules/ygm-system/ygm-user/pom.xml`
- [x] T004 [P] Add child module `ruoyi-modules/ygm-system/ygm-mjs/pom.xml`
- [x] T005 [P] Add child module `ruoyi-modules/ygm-system/ygm-mall/pom.xml`
- [x] T006 [P] Add child module `ruoyi-modules/ygm-system/ygm-social/pom.xml`
- [x] T007 [P] Add child module `ruoyi-modules/ygm-system/ygm-adoption/pom.xml`
- [x] T008 Add ygm user API contract module `ruoyi-api/ygm-api-user/pom.xml`
- [x] T009 Update module list in `ruoyi-api/pom.xml` to include `ygm-api-user`

---

## Phase 2: Foundational (Blocking Prerequisites)

**Purpose**: Shared foundations needed before any user story endpoints/pages can be completed.

**⚠️ CRITICAL**: No user story work should start until this phase is complete.

- [ ] T010 Confirm schema baseline `doc/ygm_cat_care.sql` matches current DB `ygm_cat_care` (update file if needed)
- [x] T011 Define common admin paging/filter request conventions for ygm endpoints in `ruoyi-modules/ygm-system/ygm-system-common/README.md` (or create `ruoyi-modules/ygm-system/README.md` if no common module is used)
- [x] T012 [P] Define ygm-user RPC contract types in `ruoyi-api/ygm-api-user/src/main/java/**` (DTO + service interface)
- [x] T013 Implement ygm-user RPC provider skeleton in `ruoyi-modules/ygm-system/ygm-user/src/main/java/**` (service implementation + exposure)
- [x] T014 Implement ygm-user RPC consumer wiring in `ruoyi-modules/ygm-system/ygm-mjs/src/main/java/**` (client adapter used by MJS services)
- [x] T015 [P] Create admin menu/routing entry placeholder for “约个喵 / ygm” in `ruoyi-plus-vben5/apps/web-antd/src/router/**`
- [x] T016 [P] Create ygm module page folder skeleton in `ruoyi-plus-vben5/apps/web-antd/src/views/ygm/` (users, mjs, mall, social, adoption)

**Checkpoint**: Foundation ready — user story implementation can now begin.

---

## Phase 3: User Story 1 - 管理员可管理“用户与喵洁士基础资料” (Priority: P1) 🎯 MVP

**Goal**: Admin can list/filter users and cleaners, view details, and update key status fields; cleaner views include linked user summary.

**Independent Test**:
- Users: filter by phone/status → open user detail
- Cleaners: filter → open cleaner detail (linked user summary visible) → update status/progress and verify list/detail consistency

### Backend (ygm-user)

- [x] T017 [P] [US1] Create ygm-user entity/model mapping for `ygm_user` in `ruoyi-modules/ygm-system/ygm-user/src/main/java/**/domain/**`
- [x] T018 [P] [US1] Create ygm-user mapper/repository for list/detail queries in `ruoyi-modules/ygm-system/ygm-user/src/main/java/**/mapper/**`
- [x] T019 [US1] Implement ygm-user admin service (list/detail/status update) in `ruoyi-modules/ygm-system/ygm-user/src/main/java/**/service/**`
- [x] T020 [US1] Implement ygm-user admin controller endpoints in `ruoyi-modules/ygm-system/ygm-user/src/main/java/**/controller/**`

### Backend (ygm-mjs)

- [x] T021 [P] [US1] Create ygm-mjs entity/model mapping for `ygm_cleaner_profile` in `ruoyi-modules/ygm-system/ygm-mjs/src/main/java/**/domain/**`
- [x] T022 [P] [US1] Create ygm-mjs mapper/repository for list/detail queries in `ruoyi-modules/ygm-system/ygm-mjs/src/main/java/**/mapper/**`
- [x] T023 [US1] Implement ygm-mjs admin service (list/detail/status update) in `ruoyi-modules/ygm-system/ygm-mjs/src/main/java/**/service/**`
- [x] T024 [US1] Integrate linked user summary lookups via ygm-user RPC in `ruoyi-modules/ygm-system/ygm-mjs/src/main/java/**/service/**`
- [x] T025 [US1] Implement ygm-mjs admin controller endpoints in `ruoyi-modules/ygm-system/ygm-mjs/src/main/java/**/controller/**`

### Frontend (users + mjs pages)

- [x] T026 [P] [US1] Add API client methods for user admin endpoints in `ruoyi-plus-vben5/apps/web-antd/src/api/ygm/user.ts`
- [x] T027 [P] [US1] Add API client methods for mjs admin endpoints in `ruoyi-plus-vben5/apps/web-antd/src/api/ygm/mjs.ts`
- [x] T028 [US1] Build “用户管理” list + filters page in `ruoyi-plus-vben5/apps/web-antd/src/views/ygm/user/index.vue`
- [x] T029 [US1] Build “用户详情” page/drawer in `ruoyi-plus-vben5/apps/web-antd/src/views/ygm/user/detail.vue`
- [x] T030 [US1] Build “喵洁士管理” list + filters page in `ruoyi-plus-vben5/apps/web-antd/src/views/ygm/mjs/index.vue`
- [x] T031 [US1] Build “喵洁士详情” page/drawer (include linked user summary) in `ruoyi-plus-vben5/apps/web-antd/src/views/ygm/mjs/detail.vue`

**Checkpoint**: US1 works end-to-end for list/detail/status updates for users and cleaners.

---

## Phase 4: User Story 2 - 管理员可管理“商城基础数据与订单视图” (Priority: P2)

**Goal**: Admin can maintain categories/products/SKUs and view mall orders list/detail.

**Independent Test**:
- Create/edit a category
- View product detail including SKUs
- View order detail including items and user summary

### Backend (ygm-mall)

- [x] T032 [P] [US2] Create mall entities/mappers for `ygm_mall_category` in `ruoyi-modules/ygm-system/ygm-mall/src/main/java/**/domain/**` and `.../mapper/**`
- [x] T033 [P] [US2] Create mall entities/mappers for `ygm_mall_product` + `ygm_mall_sku` in `ruoyi-modules/ygm-system/ygm-mall/src/main/java/**/domain/**` and `.../mapper/**`
- [x] T034 [P] [US2] Create mall entities/mappers for `ygm_mall_order` + `ygm_mall_order_item` in `ruoyi-modules/ygm-system/ygm-mall/src/main/java/**/domain/**` and `.../mapper/**`
- [x] T035 [US2] Implement category admin service + controller in `ruoyi-modules/ygm-system/ygm-mall/src/main/java/**/service/**` and `.../controller/**`
- [x] T036 [US2] Implement product/SKU admin service + controller in `ruoyi-modules/ygm-system/ygm-mall/src/main/java/**/service/**` and `.../controller/**`
- [x] T037 [US2] Implement order view service + controller in `ruoyi-modules/ygm-system/ygm-mall/src/main/java/**/service/**` and `.../controller/**`

### Frontend (mall pages)

- [x] T038 [P] [US2] Add mall API client methods in `ruoyi-plus-vben5/apps/web-antd/src/api/ygm/mall.ts`
- [x] T039 [US2] Build “类目管理” page in `ruoyi-plus-vben5/apps/web-antd/src/views/ygm/mall/category/index.vue`
- [x] T040 [US2] Build “商品管理” list + detail (include SKU list) in `ruoyi-plus-vben5/apps/web-antd/src/views/ygm/mall/product/index.vue` and `.../detail.vue`
- [x] T041 [US2] Build “订单管理” list + detail (include items) in `ruoyi-plus-vben5/apps/web-antd/src/views/ygm/mall/order/index.vue` and `.../detail.vue`

**Checkpoint**: US2 works end-to-end for category/product/SKU maintenance and order list/detail views.

---

## Phase 5: User Story 3 - 管理员可治理“咪圈内容与领养流程信息” (Priority: P3)

**Goal**: Admin can list/view moments and approve/reject; admin can view adoption listings and applications.

**Independent Test**:
- View a moment and approve/reject with reason (reject requires reason)
- View adoption listing detail and application detail

### Backend (ygm-social)

- [ ] T042 [P] [US3] Create social entities/mappers for `ygm_moment` (+ optional `ygm_comment`) in `ruoyi-modules/ygm-system/ygm-social/src/main/java/**/domain/**` and `.../mapper/**`
- [ ] T043 [US3] Implement moment admin service (list/detail/audit) in `ruoyi-modules/ygm-system/ygm-social/src/main/java/**/service/**`
- [ ] T044 [US3] Implement moment admin controller in `ruoyi-modules/ygm-system/ygm-social/src/main/java/**/controller/**`

### Backend (ygm-adoption)

- [ ] T045 [P] [US3] Create adoption entities/mappers for `ygm_adoption` in `ruoyi-modules/ygm-system/ygm-adoption/src/main/java/**/domain/**` and `.../mapper/**`
- [ ] T046 [P] [US3] Create adoption entities/mappers for `ygm_adoption_apply` in `ruoyi-modules/ygm-system/ygm-adoption/src/main/java/**/domain/**` and `.../mapper/**`
- [ ] T047 [US3] Implement adoption admin services (listing list/detail; applications list/detail) in `ruoyi-modules/ygm-system/ygm-adoption/src/main/java/**/service/**`
- [ ] T048 [US3] Implement adoption admin controllers in `ruoyi-modules/ygm-system/ygm-adoption/src/main/java/**/controller/**`

### Frontend (social + adoption pages)

- [ ] T049 [P] [US3] Add social API client methods in `ruoyi-plus-vben5/apps/web-antd/src/api/ygm/social.ts`
- [ ] T050 [P] [US3] Add adoption API client methods in `ruoyi-plus-vben5/apps/web-antd/src/api/ygm/adoption.ts`
- [ ] T051 [US3] Build “咪圈治理” list + detail + audit action in `ruoyi-plus-vben5/apps/web-antd/src/views/ygm/social/moment/index.vue` and `.../detail.vue`
- [ ] T052 [US3] Build “领养治理-送养信息” list + detail in `ruoyi-plus-vben5/apps/web-antd/src/views/ygm/adoption/listing/index.vue` and `.../detail.vue`
- [ ] T053 [US3] Build “领养治理-申请管理” list + detail in `ruoyi-plus-vben5/apps/web-antd/src/views/ygm/adoption/apply/index.vue` and `.../detail.vue`

**Checkpoint**: US3 works end-to-end for social audit and adoption views.

---

## Phase N: Polish & Cross-Cutting Concerns

**Purpose**: Cross-cutting improvements and validation steps.

- [ ] T054 [P] Run backend compilation for affected modules and fix build issues (Maven at repo root)
- [ ] T055 [P] Run frontend typecheck/lint/build for `ruoyi-plus-vben5/apps/web-antd/` and fix issues
- [ ] T056 Ensure no sensitive data is logged in ygm modules (spot-check log statements)
- [ ] T057 Validate quickstart smoke checks in `specs/001-ygm-admin-modules/quickstart.md` and update doc if steps changed

---

## Dependencies & Execution Order

### Phase Dependencies

- **Setup (Phase 1)**: No dependencies — can start immediately
- **Foundational (Phase 2)**: Depends on Setup completion — BLOCKS all user stories
- **User Stories (Phase 3+)**: Depend on Foundational completion
  - Recommended execution: US1 → US2 → US3
- **Polish (Final Phase)**: Depends on desired user stories being complete

### User Story Dependencies

- **US1 (P1)**: Independent after Foundation; establishes user/cleaner management MVP
- **US2 (P2)**: Independent after Foundation; may reuse “user summary” patterns but should be testable alone
- **US3 (P3)**: Independent after Foundation; can be implemented in parallel with US2 after US1 is stable

### Parallel Opportunities

- Setup child modules (T003–T007) can be done in parallel
- Frontend skeleton tasks (T015–T016) can be done in parallel with backend RPC wiring (T012–T014)
- Within each story, API client files can be done in parallel with backend implementation

---

## Parallel Example: User Story 1

```bash
# Backend in parallel:
# - ygm-user admin endpoints
# - ygm-mjs admin endpoints
#
# Frontend in parallel:
# - api/ygm/user.ts + views/ygm/user/*
# - api/ygm/mjs.ts + views/ygm/mjs/*
```

---

## Implementation Strategy

### MVP First (User Story 1 Only)

1. Complete Phase 1: Setup
2. Complete Phase 2: Foundational (blocks all stories)
3. Complete Phase 3: US1
4. **STOP and VALIDATE**: run the US1 smoke checks from `quickstart.md`

### Incremental Delivery

1. Foundation ready
2. US1 → validate → demo
3. US2 → validate → demo
4. US3 → validate → demo

### Notes

- [P] tasks = different files, no dependencies
- Keep SQL baseline (`doc/ygm_cat_care.sql`) in sync with schema changes in the same change set
