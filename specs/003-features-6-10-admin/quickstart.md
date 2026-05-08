# Quickstart: 功能六至十管理后台（查询能力）

**Date**: 2026-04-29
**Feature**: 003-features-6-10-admin

## Local Development Setup

### Prerequisites

- JDK 17+
- Maven 3.9+
- Node.js 20+ with pnpm
- MySQL 8.0+ (with `ygm_cat_care` database and existing schema)

### Backend Setup

1. **Register the new module**

   Add to `ruoyi-modules/ygm-system/pom.xml`:

   ```xml
   <modules>
       <!-- existing modules -->
       <module>ygm-operation</module>
   </modules>
   ```

2. **Add dependency to ygm-admin**

   Add to `ruoyi-modules/ygm-system/ygm-admin/pom.xml`:

   ```xml
   <dependency>
       <groupId>org.dromara</groupId>
       <artifactId>ygm-operation</artifactId>
       <version>${revision}</version>
   </dependency>
   ```

3. **Create module structure**

   ```bash
   mkdir -p ruoyi-modules/ygm-system/ygm-operation/src/main/java/org/dromara/ygm/operation/{controller,domain/{vo,bo},mapper,service/impl}
   mkdir -p ruoyi-modules/ygm-system/ygm-operation/src/main/resources/mapper
   ```

4. **Create module pom.xml**

   See plan.md for the full module POM structure.

5. **Build the backend**

   ```bash
   cd /Users/huangjingdong/Desktop/oneself/study/ygm/code/RuoYi-Cloud-Plus
   mvn clean compile -pl ruoyi-modules/ygm-system/ygm-operation -am
   ```

6. **Start the admin service**

   ```bash
   cd ruoyi-modules/ygm-system/ygm-admin
   mvn spring-boot:run
   ```

### Frontend Setup

1. **Install OpenLayers**

   ```bash
   cd ruoyi-plus-vben5
   pnpm add ol
   ```

2. **Add routes**

   Create `apps/web-antd/src/router/ygm-operation.ts` with the route definitions for the four modules.

3. **Add menu entries**

   Update the admin menu configuration to include:
   - 评价管理
   - 寻猫启示管理
   - AI评分管理
   - 救助地图

4. **Start the frontend dev server**

   ```bash
   cd ruoyi-plus-vben5/apps/web-antd
   pnpm dev
   ```

## Verification Steps

### Backend

1. Compile all modules successfully:
   ```bash
   mvn clean compile -pl ruoyi-modules/ygm-system/ygm-admin -am
   ```

2. Verify API endpoints are accessible (requires auth token):
   ```bash
   curl -H "Authorization: Bearer $TOKEN" \
        "http://localhost:8080/operation/evaluation/list?pageNum=1&pageSize=10"
   ```

### Frontend

1. Navigate to each admin menu and verify:
   - List pages load with pagination
   - Filters work correctly
   - Detail pages show complete information
   - Rescue map renders markers correctly

### Integration

1. End-to-end verification path:
   - Login to admin portal
   - Go to 评价管理 → verify list loads → click detail → verify info
   - Go to 寻猫启示管理 → verify list loads → click detail → verify clues
   - Go to AI评分管理 → verify list loads → click detail → verify scores
   - Go to 救助地图 → verify map loads → verify markers → click marker → verify popup

## Database Notes

No schema changes required. All tables already exist in `doc/ygm_cat_care.sql`:

- `ygm_evaluation`
- `ygm_lost_cat`
- `ygm_lost_cat_clue`
- `ygm_ai_score`
- `ygm_feeding_point`

## Troubleshooting

| Issue | Solution |
|-------|----------|
| Module not found | Check `ygm-system/pom.xml` includes `ygm-operation` module |
| Dependency injection fails | Verify `ygm-admin/pom.xml` has `ygm-operation` dependency |
| Mapper not found | Check `@MapperScan` in `YgmAdminApplication` includes new package |
| OpenLayers map blank | Verify tile source URL and network connectivity; check console for CORS errors |
| Permission denied | Ensure admin user has `ygm:operation:*` permissions configured |
