# Research: 功能六至十管理后台（查询能力）

**Date**: 2026-04-29
**Feature**: 003-features-6-10-admin

## Decisions

### 1. Module Organization: Single `ygm-operation` Module

**Decision**: Create a single `ygm-operation` Maven submodule under `ruoyi-modules/ygm-system/` to host all four features' backend code.

**Rationale**:
- All four features (evaluation, lost-cat, ai-score, rescue-map) are currently query-only admin capabilities with no complex business logic.
- Creating four separate modules (ygm-evaluation, ygm-lostcat, ygm-ai, ygm-rescue) would lead to excessive module fragmentation; each would contain only a handful of files.
- Aligns with Constitution Principle V: "Keep solutions as simple as possible: prefer extending existing modules/patterns over introducing new frameworks."
- If any feature grows significantly in the future (e.g., gains full CRUD or independent deployment needs), it can be split out then.

**Alternatives considered**:
- Four separate modules: Rejected due to fragmentation and unnecessary pom.xml maintenance overhead.
- Place directly in `ygm-admin`: Rejected because `ygm-admin` is currently a pure aggregator/launch module with no business code; mixing business logic would break the existing pattern.

### 2. Map Library: OpenLayers

**Decision**: Use OpenLayers for the rescue map on the frontend.

**Rationale**:
- User explicitly specified OpenLayers.
- OpenLayers is a mature, feature-rich library suitable for marker display, clustering, and popup detail views.
- Vben5 (Vue 3 + TypeScript) can integrate OpenLayers via the `ol` npm package with a lightweight Vue wrapper or direct imperative usage in a component.

**Alternatives considered**:
- Leaflet: Lighter weight but user explicitly requested OpenLayers.
- AMap/Baidu Map: Vendor-specific and require API keys; OpenLayers is vendor-neutral.

### 3. Data Access Pattern: MyBatis-Plus

**Decision**: Use MyBatis-Plus with standard Mapper XML / Annotation patterns consistent with existing modules.

**Rationale**:
- Existing modules (ygm-mall, ygm-mjs, ygm-user) all use MyBatis-Plus.
- Constitution specifies: "Persistence: MyBatis/MyBatis-Plus (project-standard); prefer consistent patterns over custom ORM layers."
- Query-only features map naturally to `BaseMapper` with custom `selectVoPage` methods.

### 4. Cross-Module User Info Resolution

**Decision**: Use direct MyBatis-Plus queries with SQL JOINs to user-related tables where possible; fall back to lightweight RPC / local service calls only if user data spans services.

**Rationale**:
- All tables reside in the same database (`ygm_cat_care`) and same schema.
- The `ygm-admin` module already depends on `ygm-user`, so user-related mappers/services are accessible.
- For list views requiring user nicknames, a LEFT JOIN in the mapper XML is simpler and more performant than N+1 remote calls.

### 5. JSON Field Handling

**Decision**: Map MySQL JSON columns (`photos`, `tags`) to `String` or Jackson-deserialized `List<String>` in the entity, and expose them as `List<String>` in the Vo.

**Rationale**:
- Existing project uses `json` column types (e.g., `ygm_mall_product` has JSON fields).
- MyBatis-Plus with Jackson type handler can auto-serialize/deserialize JSON fields.
- Admin query views need to display photo lists; exposing them as `List<String>` is most convenient for the frontend.

## Open Questions Resolved

- **Q: Where should the new module be registered?**
  - A: Add `<module>ygm-operation</module>` to `ruoyi-modules/ygm-system/pom.xml`; add `ygm-operation` dependency to `ygm-admin/pom.xml`.

- **Q: Do we need new database tables?**
  - A: No. Tables (`ygm_evaluation`, `ygm_lost_cat`, `ygm_lost_cat_clue`, `ygm_ai_score`, `ygm_feeding_point`) already exist in `doc/ygm_cat_care.sql`.

- **Q: Should we use Records or traditional POJOs for Vo/Entity?**
  - A: Use traditional POJOs with getter/setter to match the existing project convention (observed in `YgmMallProductVo`, `YgmMallProduct`, etc.).
