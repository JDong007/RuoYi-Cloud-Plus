---
description: "Task list for 003-features-6-10-admin"
---

# Tasks: 功能六至十管理后台（查询能力）

**Input**: Design documents from `/specs/003-features-6-10-admin/`
**Prerequisites**: plan.md, spec.md, data-model.md, contracts/, quickstart.md

**Tests**: Not requested for this feature — tasks focus on implementation only.

**Organization**: Tasks are grouped by user story to enable independent implementation and testing of each story.

## Format: `[ID] [P?] [Story] Description`

- **[P]**: Can run in parallel (different files, no dependencies)
- **[Story]**: Which user story this task belongs to (e.g., US1, US2, US3, US4)
- Include exact file paths in descriptions

## Path Conventions

- **Backend**: `ruoyi-modules/ygm-system/ygm-operation/`
- **Frontend API**: `ruoyi-plus-vben5/apps/web-antd/src/api/ygm/operation.ts`
- **Frontend Views**: `ruoyi-plus-vben5/apps/web-antd/src/views/ygm/operation/`
- **Frontend Routes**: `ruoyi-plus-vben5/apps/web-antd/src/router/routes/modules/ygm-operation.ts`

---

## Phase 1: Setup (Shared Infrastructure)

**Purpose**: Create the `ygm-operation` Maven module and wire it into the build.

- [X] T001 Create `ygm-operation` module `pom.xml` at `ruoyi-modules/ygm-system/ygm-operation/pom.xml` (dependencies: `ruoyi-common-web`, `ruoyi-common-mybatis`, `ruoyi-common-security`)
- [X] T002 Register `ygm-operation` module in `ruoyi-modules/ygm-system/pom.xml` `<modules>` section
- [X] T003 Add `ygm-operation` dependency to `ruoyi-modules/ygm-system/ygm-admin/pom.xml`
- [X] T004 Create `ygm-operation` source directory structure: `src/main/java/org/dromara/ygm/operation/{controller,domain/{vo,bo},mapper,service/impl}` and `src/main/resources/mapper`

---

## Phase 2: Foundational (Blocking Prerequisites)

**Purpose**: Core domain objects, mappers, and XML that ALL user stories depend on.

**⚠️ CRITICAL**: No user story work can begin until this phase is complete.

- [X] T005 [P] Create `YgmEvaluation` entity at `ruoyi-modules/ygm-system/ygm-operation/src/main/java/org/dromara/ygm/operation/domain/YgmEvaluation.java`
- [X] T006 [P] Create `YgmLostCat` entity at `ruoyi-modules/ygm-system/ygm-operation/src/main/java/org/dromara/ygm/operation/domain/YgmLostCat.java`
- [X] T007 [P] Create `YgmLostCatClue` entity at `ruoyi-modules/ygm-system/ygm-operation/src/main/java/org/dromara/ygm/operation/domain/YgmLostCatClue.java`
- [X] T008 [P] Create `YgmAiScore` entity at `ruoyi-modules/ygm-system/ygm-operation/src/main/java/org/dromara/ygm/operation/domain/YgmAiScore.java`
- [X] T009 [P] Create `YgmFeedingPoint` entity at `ruoyi-modules/ygm-system/ygm-operation/src/main/java/org/dromara/ygm/operation/domain/YgmFeedingPoint.java`
- [X] T010 [P] Create VOs in `ruoyi-modules/ygm-system/ygm-operation/src/main/java/org/dromara/ygm/operation/domain/vo/`: `YgmEvaluationVo.java`, `YgmLostCatVo.java`, `YgmLostCatClueVo.java`, `YgmAiScoreVo.java`, `YgmFeedingPointVo.java`
- [X] T011 [P] Create BOs in `ruoyi-modules/ygm-system/ygm-operation/src/main/java/org/dromara/ygm/operation/domain/bo/`: `YgmEvaluationBo.java`, `YgmLostCatBo.java`, `YgmAiScoreBo.java`, `YgmFeedingPointBo.java`
- [X] T012 [P] Create Mapper interfaces in `ruoyi-modules/ygm-system/ygm-operation/src/main/java/org/dromara/ygm/operation/mapper/`: `YgmEvaluationMapper.java`, `YgmLostCatMapper.java`, `YgmLostCatClueMapper.java`, `YgmAiScoreMapper.java`, `YgmFeedingPointMapper.java`
- [X] T013 [P] Create Mapper XML files in `ruoyi-modules/ygm-system/ygm-operation/src/main/resources/mapper/`: `YgmEvaluationMapper.xml`, `YgmLostCatMapper.xml`, `YgmLostCatClueMapper.xml`, `YgmAiScoreMapper.xml`, `YgmFeedingPointMapper.xml`
- [X] T014 Verify backend compiles: `mvn clean compile -pl ruoyi-modules/ygm-system/ygm-operation -am`

**Checkpoint**: Foundation ready — entities, mappers, VOs, BOs all compile. User story implementation can now begin in parallel.

---

## Phase 3: User Story 1 — 评价管理（功能六） (Priority: P1) 🎯 MVP

**Goal**: Admin can query and view evaluation (review) records for 喵洁士 services.

**Independent Test**: Call `GET /operation/evaluation/list` and `GET /operation/evaluation/{id}` with auth token; verify paginated list and full detail response.

### Backend

- [X] T015 [US1] Create `IYgmEvaluationAdminService.java` at `ruoyi-modules/ygm-system/ygm-operation/src/main/java/org/dromara/ygm/operation/service/IYgmEvaluationAdminService.java`
- [X] T016 [US1] Create `YgmEvaluationAdminServiceImpl.java` at `ruoyi-modules/ygm-system/ygm-operation/src/main/java/org/dromara/ygm/operation/service/impl/YgmEvaluationAdminServiceImpl.java` (implements list query with filters + detail by id)
- [X] T017 [US1] Create `YgmEvaluationAdminController.java` at `ruoyi-modules/ygm-system/ygm-operation/src/main/java/org/dromara/ygm/operation/controller/YgmEvaluationAdminController.java` (endpoints: `GET /operation/evaluation/list`, `GET /operation/evaluation/{id}`; permissions: `ygm:operation:evaluation:list`, `ygm:operation:evaluation:query`)

### Frontend

- [X] T018 [P] [US1] Create frontend API module `ruoyi-plus-vben5/apps/web-antd/src/api/ygm/operation.ts` with `ygmEvaluationList()` and `ygmEvaluationDetail()` functions (add alongside other operation APIs)
- [X] T019 [P] [US1] Create list page `ruoyi-plus-vben5/apps/web-antd/src/views/ygm/operation/evaluation/index.vue` with VxeGrid, filters (evaluatorType, overallRating range, orderId, time range), and pagination
- [X] T020 [US1] Create detail drawer `ruoyi-plus-vben5/apps/web-antd/src/views/ygm/operation/evaluation/detail.vue` showing full evaluation fields (dimensions, content, photos, reply, appeal)

**Checkpoint**: At this point, User Story 1 should be fully functional and testable independently. Admin can open 评价管理 → filter list → click detail.

---

## Phase 4: User Story 2 — 寻猫启示管理（功能七） (Priority: P2)

**Goal**: Admin can query and view lost-cat postings and their clues.

**Independent Test**: Call `GET /operation/lost-cat/list` and `GET /operation/lost-cat/{id}`; verify list filtering by status/keyword/time and detail includes clue list.

### Backend

- [X] T021 [US2] Create `IYgmLostCatAdminService.java` at `ruoyi-modules/ygm-system/ygm-operation/src/main/java/org/dromara/ygm/operation/service/IYgmLostCatAdminService.java`
- [X] T022 [US2] Create `YgmLostCatAdminServiceImpl.java` at `ruoyi-modules/ygm-system/ygm-operation/src/main/java/org/dromara/ygm/operation/service/impl/YgmLostCatAdminServiceImpl.java` (list query + detail with clues)
- [X] T023 [US2] Create `YgmLostCatAdminController.java` at `ruoyi-modules/ygm-system/ygm-operation/src/main/java/org/dromara/ygm/operation/controller/YgmLostCatAdminController.java` (endpoints: `GET /operation/lost-cat/list`, `GET /operation/lost-cat/{id}`; permissions: `ygm:operation:lostCat:list`, `ygm:operation:lostCat:query`)

### Frontend

- [X] T024 [P] [US2] Add `ygmLostCatList()` and `ygmLostCatDetail()` to `ruoyi-plus-vben5/apps/web-antd/src/api/ygm/operation.ts`
- [X] T025 [P] [US2] Create list page `ruoyi-plus-vben5/apps/web-antd/src/views/ygm/operation/lost-cat/index.vue` with filters (status, keyword, time range) and pagination
- [X] T026 [US2] Create detail drawer `ruoyi-plus-vben5/apps/web-antd/src/views/ygm/operation/lost-cat/detail.vue` showing lost cat info, photos, and clue list

**Checkpoint**: User Stories 1 AND 2 should both work independently.

---

## Phase 5: User Story 3 — AI猫咪评分管理（功能八） (Priority: P3)

**Goal**: Admin can query and view AI cat score records.

**Independent Test**: Call `GET /operation/ai-score/list` and `GET /operation/ai-score/{id}`; verify filtering by user/cat/time and detail shows dimension scores.

### Backend

- [X] T027 [US3] Create `IYgmAiScoreAdminService.java` at `ruoyi-modules/ygm-system/ygm-operation/src/main/java/org/dromara/ygm/operation/service/IYgmAiScoreAdminService.java`
- [X] T028 [US3] Create `YgmAiScoreAdminServiceImpl.java` at `ruoyi-modules/ygm-system/ygm-operation/src/main/java/org/dromara/ygm/operation/service/impl/YgmAiScoreAdminServiceImpl.java`
- [X] T029 [US3] Create `YgmAiScoreAdminController.java` at `ruoyi-modules/ygm-system/ygm-operation/src/main/java/org/dromara/ygm/operation/controller/YgmAiScoreAdminController.java` (endpoints: `GET /operation/ai-score/list`, `GET /operation/ai-score/{id}`; permissions: `ygm:operation:aiScore:list`, `ygm:operation:aiScore:query`)

### Frontend

- [X] T030 [P] [US3] Add `ygmAiScoreList()` and `ygmAiScoreDetail()` to `ruoyi-plus-vben5/apps/web-antd/src/api/ygm/operation.ts`
- [X] T031 [P] [US3] Create list page `ruoyi-plus-vben5/apps/web-antd/src/views/ygm/operation/ai-score/index.vue` with filters (userId, catId, time range) and pagination
- [X] T032 [US3] Create detail drawer `ruoyi-plus-vben5/apps/web-antd/src/views/ygm/operation/ai-score/detail.vue` showing four dimension scores, report card, and compare result

**Checkpoint**: User Stories 1, 2, AND 3 should all work independently.

---

## Phase 6: User Story 4 — 流浪猫救助地图（功能十） (Priority: P4)

**Goal**: Admin can view rescue/feeding points on an interactive OpenLayers map and see details on click.

**Independent Test**: Call `GET /operation/rescue/list`, `GET /operation/rescue/map`, and `GET /operation/rescue/{id}`; verify map endpoint returns all points for OpenLayers rendering and detail popup works.

### Backend

- [X] T033 [US4] Create `IYgmRescueMapAdminService.java` at `ruoyi-modules/ygm-system/ygm-operation/src/main/java/org/dromara/ygm/operation/service/IYgmRescueMapAdminService.java`
- [X] T034 [US4] Create `YgmRescueMapAdminServiceImpl.java` at `ruoyi-modules/ygm-system/ygm-operation/src/main/java/org/dromara/ygm/operation/service/impl/YgmRescueMapAdminServiceImpl.java`
- [X] T035 [US4] Create `YgmRescueMapAdminController.java` at `ruoyi-modules/ygm-system/ygm-operation/src/main/java/org/dromara/ygm/operation/controller/YgmRescueMapAdminController.java` (endpoints: `GET /operation/rescue/list`, `GET /operation/rescue/map`, `GET /operation/rescue/{id}`; permissions: `ygm:operation:rescue:list`, `ygm:operation:rescue:query`)

### Frontend

- [X] T036 [P] [US4] Add `ygmRescueList()`, `ygmRescueMap()`, and `ygmRescueDetail()` to `ruoyi-plus-vben5/apps/web-antd/src/api/ygm/operation.ts`
- [X] T037 [P] [US4] Install OpenLayers dependency: `cd ruoyi-plus-vben5 && pnpm add ol`
- [X] T038 [US4] Create rescue map page `ruoyi-plus-vben5/apps/web-antd/src/views/ygm/operation/rescue-map/index.vue` with OpenLayers map, markers for all feeding points, popup on click, and list/map view toggle
- [X] T039 [US4] Create detail drawer `ruoyi-plus-vben5/apps/web-antd/src/views/ygm/operation/rescue-map/detail.vue` showing location, photos, cat count, neuter status, urgency level

**Checkpoint**: All four user stories should now be independently functional.

---

## Phase 7: Polish & Cross-Cutting Concerns

**Purpose**: Wire frontend routes, menus, permissions, and verify the build.

- [X] T040 Create frontend route module `ruoyi-plus-vben5/apps/web-antd/src/router/routes/modules/ygm-operation.ts` with routes for evaluation, lost-cat, ai-score, rescue-map (or extend existing `ygm.ts`)
- [X] T041 Add admin menu entries for 评价管理, 寻猫启示管理, AI评分管理, 救助地图 (update menu configuration / SQL as required by project convention)
- [X] T042 Configure permission strings `ygm:operation:*` in the admin permission system (if static config/SQL is required)
- [X] T043 Verify backend full build: `mvn clean compile -pl ruoyi-modules/ygm-system/ygm-admin -am`
- [X] T044 Verify frontend build: `cd ruoyi-plus-vben5/apps/web-antd && pnpm build`
- [X] T045 Run quickstart.md validation steps (backend curl + frontend navigation smoke test)

---

## Dependencies & Execution Order

### Phase Dependencies

- **Setup (Phase 1)**: No dependencies — can start immediately
- **Foundational (Phase 2)**: Depends on Setup completion — BLOCKS all user stories
- **User Stories (Phase 3–6)**: All depend on Foundational phase completion
  - User stories can then proceed in parallel (if staffed)
  - Or sequentially in priority order (P1 → P2 → P3 → P4)
- **Polish (Phase 7)**: Depends on all desired user stories being complete

### User Story Dependencies

- **User Story 1 (P1)**: Can start after Foundational (Phase 2) — No dependencies on other stories
- **User Story 2 (P2)**: Can start after Foundational (Phase 2) — Independently testable
- **User Story 3 (P3)**: Can start after Foundational (Phase 2) — Independently testable
- **User Story 4 (P4)**: Can start after Foundational (Phase 2) — Independently testable

### Within Each User Story

- Service interface before service implementation
- Service implementation before controller
- Controller before frontend pages
- Frontend API can be written in parallel with backend as contracts are already defined

### Parallel Opportunities

- All Setup tasks (T001–T004) can run in parallel
- All entity/VO/BO/mapper creation tasks (T005–T013) can run in parallel (different files)
- Backend service + controller for each story can be developed in parallel across different stories
- Frontend API + list + detail pages for each story can be developed in parallel across different stories
- Frontend and backend for the same story can be developed in parallel because API contracts are locked

---

## Parallel Example: User Story 1

```bash
# Launch backend and frontend tasks together:
Task: "Create IYgmEvaluationAdminService.java"
Task: "Create YgmEvaluationAdminServiceImpl.java"
Task: "Create YgmEvaluationAdminController.java"
Task: "Add ygmEvaluationList / ygmEvaluationDetail to frontend API"
Task: "Create evaluation list page index.vue"
Task: "Create evaluation detail drawer detail.vue"
```

---

## Implementation Strategy

### MVP First (User Story 1 Only)

1. Complete Phase 1: Setup
2. Complete Phase 2: Foundational (CRITICAL — blocks all stories)
3. Complete Phase 3: User Story 1 (评价管理)
4. **STOP and VALIDATE**: Test evaluation list + detail independently
5. Deploy/demo if ready

### Incremental Delivery

1. Complete Setup + Foundational → Foundation ready
2. Add User Story 1 → Test independently → Deploy/Demo (MVP!)
3. Add User Story 2 → Test independently → Deploy/Demo
4. Add User Story 3 → Test independently → Deploy/Demo
5. Add User Story 4 → Test independently → Deploy/Demo
6. Each story adds value without breaking previous stories

### Parallel Team Strategy

With multiple developers:

1. Team completes Setup + Foundational together
2. Once Foundational is done:
   - Developer A: User Story 1 (Evaluation)
   - Developer B: User Story 2 (LostCat)
   - Developer C: User Story 3 (AiScore)
   - Developer D: User Story 4 (RescueMap)
3. Stories complete and integrate independently
4. Phase 7 (Polish) done by one developer after all stories are code-complete

---

## Notes

- [P] tasks = different files, no dependencies
- [Story] label maps task to specific user story for traceability
- Each user story should be independently completable and testable
- Commit after each task or logical group
- Stop at any checkpoint to validate story independently
- Avoid: vague tasks, same file conflicts, cross-story dependencies that break independence
