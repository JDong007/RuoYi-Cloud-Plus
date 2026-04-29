# Category API Contract

**Base Path**: `/ygm/mall/category`

## Endpoints

### 1. List Categories (已有)
- **GET** `/list`
- **Permission**: `ygm:mall:category:list`
- **Query Params**: `parentId`, `categoryName`, `pageNum`, `pageSize`
- **Response**: `TableDataInfo<YgmMallCategoryVo>`

### 2. Get Category Detail (已有)
- **GET** `/{id}`
- **Permission**: `ygm:mall:category:query`
- **Response**: `YgmMallCategoryVo`

### 3. Create Category (新增)
- **POST** `/create`
- **Permission**: `ygm:mall:category:add`
- **Request Body**: `YgmMallCategoryBo`
  - `parentId`: Long (nullable, 根分类传 null)
  - `categoryName`: String (required, 1-50 chars)
  - `categoryIcon`: String
  - `sortOrder`: Integer
- **Response**: `R<Void>`

### 4. Update Category (新增)
- **POST** `/update`
- **Permission**: `ygm:mall:category:edit`
- **Request Body**: `YgmMallCategoryBo` (with `id`)
- **Validation**: 不能将 parentId 设为自身或子节点（防循环）
- **Response**: `R<Void>`

### 5. Delete Category (新增)
- **POST** `/delete`
- **Permission**: `ygm:mall:category:remove`
- **Request Body**: `{ ids: Long[] }`
- **Business Rule**: 若分类下存在商品，返回错误并提示先移除商品
- **Response**: `R<Void>`

## Error Mapping

| Code | Message | Scenario |
|------|---------|----------|
| 400 | 参数错误 | 必填字段缺失或格式错误 |
| 400 | 分类下存在商品，无法删除 | 删除时校验失败 |
| 400 | 不能将分类设为自身的子分类 | 循环引用 |
| 403 | 无权限 | 当前用户缺少操作权限 |
| 404 | 分类不存在 | ID 不存在 |
