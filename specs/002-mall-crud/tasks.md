# Tasks: 商城后台增删改功能

**Input**: Design documents from `/specs/002-mall-crud/`
**Prerequisites**: plan.md (required), spec.md (required for user stories), research.md, data-model.md, contracts/

**Organization**: Tasks are grouped by user story to enable independent implementation and testing of each story.

## Format: `[ID] [P?] [Story] Description`

- **[P]**: Can run in parallel (different files, no dependencies)
- **[Story]**: Which user story this task belongs to (e.g., US1, US2, US3)
- Include exact file paths in descriptions

## Path Conventions

- **This repository**:
  - **Backend**: `ruoyi-modules/ygm-system/ygm-mall/src/main/java/org/dromara/ygm/mall/`
  - **Frontend**: `ruoyi-plus-vben5/apps/web-antd/src/`
- Always include exact file paths in each task description.

---

## Phase 1: Setup (Shared Infrastructure)

**Purpose**: Database schema and brand module initialization

- [x] T001 Add `ygm_mall_brand` table SQL to `doc/ygm_cat_care.sql`
- [ ] T002 Execute brand table migration in local database

---

## Phase 2: Foundational (Blocking Prerequisites)

**Purpose**: Brand module backend (completely new, must exist before frontend integration)

**⚠️ CRITICAL**: Brand entity and service MUST be complete before any brand-related frontend work

- [x] T003 [P] Create `YgmMallBrand` entity in `ruoyi-modules/ygm-system/ygm-mall/src/main/java/org/dromara/ygm/mall/domain/YgmMallBrand.java`
- [x] T004 [P] Create `YgmMallBrandBo` in `ruoyi-modules/ygm-system/ygm-mall/src/main/java/org/dromara/ygm/mall/domain/bo/YgmMallBrandBo.java`
- [x] T005 [P] Create `YgmMallBrandVo` in `ruoyi-modules/ygm-system/ygm-mall/src/main/java/org/dromara/ygm/mall/domain/vo/YgmMallBrandVo.java`
- [x] T006 [P] Create `YgmMallBrandMapper` in `ruoyi-modules/ygm-system/ygm-mall/src/main/java/org/dromara/ygm/mall/mapper/YgmMallBrandMapper.java`
- [x] T007 Create `IYgmMallBrandAdminService` interface + `YgmMallBrandAdminServiceImpl` in `ruoyi-modules/ygm-system/ygm-mall/src/main/java/org/dromara/ygm/mall/service/`
- [x] T008 Create `YgmMallBrandAdminController` in `ruoyi-modules/ygm-system/ygm-mall/src/main/java/org/dromara/ygm/mall/controller/YgmMallBrandAdminController.java`

**Checkpoint**: Brand module backend is complete with list/detail/create/update/delete endpoints

---

## Phase 3: User Story 1 - 商品信息管理 (Priority: P1) 🎯 MVP

**Goal**: 管理员可以对商品进行完整的增删改操作，包括批量操作

**Independent Test**: 访问商品列表页，能新增商品、编辑商品、删除商品、批量修改状态

### Implementation for User Story 1

- [x] T009 [P] [US1] Add `insert`, `update`, `delete` methods to `IYgmMallProductAdminService` and `YgmMallProductAdminServiceImpl`
- [x] T010 [P] [US1] Add `create`, `update`, `delete` POST endpoints to `YgmMallProductAdminController`
- [x] T011 [P] [US1] Add batch delete and batch status change endpoints to `YgmMallProductAdminController`
- [x] T012 [P] [US1] Add product create/update/delete/batch APIs to `ruoyi-plus-vben5/apps/web-antd/src/api/ygm/mall.ts`
- [x] T013 [US1] Create product form drawer component `ruoyi-plus-vben5/apps/web-antd/src/views/ygm/mall/product/product-drawer.vue`
- [x] T014 [US1] Update `ruoyi-plus-vben5/apps/web-antd/src/views/ygm/mall/product/index.vue` with add/edit/delete/batch action buttons
- [x] T015 [US1] Update `ruoyi-plus-vben5/apps/web-antd/src/views/ygm/mall/product/detail.vue` to support edit mode

**Checkpoint**: At this point, User Story 1 should be fully functional and testable independently

---

## Phase 4: User Story 2 - 商品分类管理 (Priority: P2)

**Goal**: 管理员可以对商品分类进行增删改，支持多级分类

**Independent Test**: 访问分类列表页，能新增分类、编辑分类、删除无关联商品的分类

### Implementation for User Story 2

- [x] T016 [P] [US2] Add `insert`, `update`, `delete` methods to `IYgmMallCategoryAdminService` and `YgmMallCategoryAdminServiceImpl`
- [x] T017 [P] [US2] Add `create`, `update`, `delete` POST endpoints to `YgmMallCategoryAdminController`
- [x] T018 [P] [US2] Add category create/update/delete APIs to `ruoyi-plus-vben5/apps/web-antd/src/api/ygm/mall.ts`
- [x] T019 [US2] Create category form drawer component `ruoyi-plus-vben5/apps/web-antd/src/views/ygm/mall/category/category-drawer.vue`
- [x] T020 [US2] Update `ruoyi-plus-vben5/apps/web-antd/src/views/ygm/mall/category/index.vue` with add/edit/delete action buttons
- [x] T021 [US2] Update `ruoyi-plus-vben5/apps/web-antd/src/views/ygm/mall/category/detail.vue` to support edit mode

**Checkpoint**: At this point, User Stories 1 AND 2 should both work independently

---

## Phase 5: User Story 3 - 订单状态管理 (Priority: P3)

**Goal**: 管理员可以查看订单并修改订单状态

**Independent Test**: 访问订单列表页，能修改订单状态并看到状态变化

### Implementation for User Story 3

- [x] T022 [P] [US3] Add `updateStatus` method to `IYgmMallOrderAdminService` and `YgmMallOrderAdminServiceImpl` with state machine validation
- [x] T023 [P] [US3] Add `updateStatus` POST endpoint to `YgmMallOrderAdminController`
- [x] T024 [P] [US3] Add order updateStatus API to `ruoyi-plus-vben5/apps/web-antd/src/api/ygm/mall.ts`
- [x] T025 [US3] Create order status edit drawer `ruoyi-plus-vben5/apps/web-antd/src/views/ygm/mall/order/status-drawer.vue`
- [x] T026 [US3] Update `ruoyi-plus-vben5/apps/web-antd/src/views/ygm/mall/order/index.vue` with status edit action

**Checkpoint**: All user stories should now be independently functional

---

## Phase 6: Brand Management Frontend (Cross-Cutting)

**Purpose**: Brand module frontend views and routing

- [x] T027 [P] Add brand type definitions and APIs to `ruoyi-plus-vben5/apps/web-antd/src/api/ygm/mall.ts`
- [x] T028 [P] Create brand list page `ruoyi-plus-vben5/apps/web-antd/src/views/ygm/mall/brand/index.vue`
- [x] T029 [P] Create brand data config `ruoyi-plus-vben5/apps/web-antd/src/views/ygm/mall/brand/data.tsx`
- [x] T030 [P] Create brand detail drawer `ruoyi-plus-vben5/apps/web-antd/src/views/ygm/mall/brand/detail.vue`
- [x] T031 [P] Create brand form drawer `ruoyi-plus-vben5/apps/web-antd/src/views/ygm/mall/brand/brand-drawer.vue`
- [x] T032 Update `ruoyi-plus-vben5/apps/web-antd/src/router/routes/modules/ygm.ts` to add brand menu route

---

## Phase 7: Polish & Cross-Cutting Concerns

**Purpose**: Improvements that affect multiple user stories

- [x] T033 [P] Update permission strings in admin panel (ensure `ygm:mall:product:add/edit/remove`, `ygm:mall:category:add/edit/remove`, `ygm:mall:brand:*`, `ygm:mall:order:edit` exist)
- [x] T034 [P] Backend compile verification: `mvn clean compile -pl ruoyi-modules/ygm-system/ygm-mall -am`
- [x] T035 [P] Frontend typecheck + lint: `cd ruoyi-plus-vben5 && pnpm check && pnpm lint` — no new errors in mall CRUD files; failures are pre-existing in other modules
- [ ] T036 Run quickstart.md validation (test each new endpoint with curl)

---

## Dependencies & Execution Order

### Phase Dependencies

- **Setup (Phase 1)**: No dependencies - can start immediately
- **Foundational (Phase 2)**: Depends on Setup completion - BLOCKS brand frontend
- **User Stories (Phase 3+)**: Can start after Setup; do NOT depend on Foundational (brand is separate from product/category/order)
  - US1 (P1) can start immediately after Setup
  - US2 (P2) can start immediately after Setup
  - US3 (P3) can start immediately after Setup
- **Brand Frontend (Phase 6)**: Depends on Foundational (Phase 2) completion
- **Polish (Final Phase)**: Depends on all desired user stories and brand frontend being complete

### User Story Dependencies

- **User Story 1 (P1)**: Can start after Setup - No dependencies on other stories
- **User Story 2 (P2)**: Can start after Setup - No dependencies on other stories
- **User Story 3 (P3)**: Can start after Setup - No dependencies on other stories

### Within Each User Story

- Backend service methods before controller endpoints
- Backend APIs before frontend API wrappers
- Frontend API wrappers before UI components
- UI components before page integration

### Parallel Opportunities

- All Setup tasks marked [P] can run in parallel
- All Foundational tasks marked [P] can run in parallel (within Phase 2)
- Once Setup completes, all 3 user stories can start in parallel
- Within each user story, backend and frontend tasks marked [P] can run in parallel
- Brand frontend tasks (Phase 6) can run in parallel once Foundational is done

---

## Parallel Example: User Story 1

```bash
# Launch backend service + controller tasks together:
Task: "Add insert/update/delete methods to ProductAdminService"
Task: "Add create/update/delete endpoints to ProductAdminController"
Task: "Add batch APIs to ProductAdminController"

# Launch frontend API + component tasks together:
Task: "Add product CRUD APIs to mall.ts"
Task: "Create product form drawer component"

# After above complete:
Task: "Update product index.vue with action buttons"
```

---

## Implementation Strategy

### MVP First (User Story 1 Only)

1. Complete Phase 1: Setup
2. Complete Phase 2: Foundational (Brand backend)
3. Complete Phase 3: User Story 1 (Product CRUD)
4. **STOP and VALIDATE**: Test Product CRUD independently
5. Deploy/demo if ready

### Incremental Delivery

1. Complete Setup + US1 → Test independently → Deploy/Demo (MVP!)
2. Add US2 → Test independently → Deploy/Demo
3. Add US3 → Test independently → Deploy/Demo
4. Add Brand Frontend → Test independently → Deploy/Demo
5. Each story adds value without breaking previous stories

### Parallel Team Strategy

With multiple developers:

1. Developer A: Setup + Foundational (Brand backend)
2. Developer B: US1 (Product CRUD)
3. Developer C: US2 (Category CRUD)
4. Developer D: US3 (Order status)
5. Once Foundational done: Developer A takes Brand Frontend
6. All stories complete and integrate independently

---

## Notes

- [P] tasks = different files, no dependencies
- [Story] label maps task to specific user story for traceability
- Each user story should be independently completable and testable
- Commit after each task or logical group
- Stop at any checkpoint to validate story independently
- Avoid: vague tasks, same file conflicts, cross-story dependencies that break independence
