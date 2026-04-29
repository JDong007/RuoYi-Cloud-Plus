# Product API Contract

**Base Path**: `/ygm/mall/product`

## Endpoints

### 1. List Products (已有)
- **GET** `/list`
- **Permission**: `ygm:mall:product:list`
- **Query Params**: `categoryId`, `productName`, `status`, `pageNum`, `pageSize`
- **Response**: `TableDataInfo<YgmMallProductVo>`

### 2. Get Product Detail (已有)
- **GET** `/{id}`
- **Permission**: `ygm:mall:product:query`
- **Response**: `YgmMallProductVo`

### 3. Create Product (新增)
- **POST** `/create`
- **Permission**: `ygm:mall:product:add`
- **Request Body**: `YgmMallProductBo`
  - `categoryId`: Long (required)
  - `productName`: String (required, 2-100 chars)
  - `productDesc`: String
  - `mainImage`: String
  - `salePrice`: BigDecimal (>= 0)
  - `stock`: Integer (>= 0)
  - `status`: Integer (0 or 1)
- **Response**: `R<Void>` — success or validation error

### 4. Update Product (新增)
- **POST** `/update`
- **Permission**: `ygm:mall:product:edit`
- **Request Body**: `YgmMallProductBo` (with `id`)
- **Response**: `R<Void>`

### 5. Delete Product (新增)
- **POST** `/delete`
- **Permission**: `ygm:mall:product:remove`
- **Request Body**: `{ ids: Long[] }`
- **Behavior**: Soft delete (set `deletedAt`)
- **Response**: `R<Void>`

### 6. Batch Change Status (已有 + 扩展)
- **POST** `/changeStatus`
- **Permission**: `ygm:mall:product:edit`
- **Request Body**: `YgmMallProductStatusBo`
  - `productIds`: Long[] (扩展为批量)
  - `status`: Integer
- **Response**: `R<Void>`

## Error Mapping

| Code | Message | Scenario |
|------|---------|----------|
| 400 | 参数错误 | 必填字段缺失或格式错误 |
| 403 | 无权限 | 当前用户缺少操作权限 |
| 404 | 商品不存在 | 查询/更新/删除时 ID 不存在或已删除 |
| 500 | 系统错误 | 数据库异常等 |
