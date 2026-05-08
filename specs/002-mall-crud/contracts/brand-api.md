# Brand API Contract

**Base Path**: `/ygm/mall/brand`

## Endpoints

### 1. List Brands
- **GET** `/list`
- **Permission**: `ygm:mall:brand:list`
- **Query Params**: `brandName`, `status`, `pageNum`, `pageSize`
- **Response**: `TableDataInfo<YgmMallBrandVo>`

### 2. Get Brand Detail
- **GET** `/{id}`
- **Permission**: `ygm:mall:brand:query`
- **Response**: `YgmMallBrandVo`

### 3. Create Brand
- **POST** `/create`
- **Permission**: `ygm:mall:brand:add`
- **Request Body**: `YgmMallBrandBo`
  - `brandName`: String (required, 1-50 chars, unique)
  - `brandLogo`: String
  - `brandDesc`: String
  - `sortOrder`: Integer
  - `status`: Integer (0 or 1)
- **Response**: `R<Void>`

### 4. Update Brand
- **POST** `/update`
- **Permission**: `ygm:mall:brand:edit`
- **Request Body**: `YgmMallBrandBo` (with `id`)
- **Response**: `R<Void>`

### 5. Delete Brand
- **POST** `/delete`
- **Permission**: `ygm:mall:brand:remove`
- **Request Body**: `{ ids: Long[] }`
- **Behavior**: Soft delete (set `deletedAt`)
- **Response**: `R<Void>`

## Error Mapping

| Code | Message | Scenario |
|------|---------|----------|
| 400 | 参数错误 | 必填字段缺失或格式错误 |
| 400 | 品牌名称已存在 | 唯一性校验失败 |
| 403 | 无权限 | 当前用户缺少操作权限 |
| 404 | 品牌不存在 | ID 不存在或已删除 |
