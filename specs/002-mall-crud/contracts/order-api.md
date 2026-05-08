# Order API Contract

**Base Path**: `/ygm/mall/order`

## Endpoints

### 1. List Orders (已有)
- **GET** `/list`
- **Permission**: `ygm:mall:order:list`
- **Query Params**: `orderNo`, `userId`, `status`, `payStatus`, `pageNum`, `pageSize`
- **Response**: `TableDataInfo<YgmMallOrderVo>`

### 2. Get Order Detail (已有)
- **GET** `/{id}`
- **Permission**: `ygm:mall:order:query`
- **Response**: `YgmMallOrderVo`

### 3. Update Order Status (新增)
- **POST** `/updateStatus`
- **Permission**: `ygm:mall:order:edit`
- **Request Body**:
  - `orderId`: Long (required)
  - `status`: Integer (required, 目标状态)
  - `remark`: String (optional, 操作备注)
- **Validation**: 状态流转必须合法（见状态机）
- **Response**: `R<Void>`

## State Machine

```
待支付(0) → 已支付(1) → 已发货(2) → 已完成(3)
   ↓              ↓
已取消(4)    已取消(4)
```

**Allowed transitions**:
- 0 → 1 (支付)
- 0 → 4 (取消)
- 1 → 2 (发货)
- 1 → 4 (取消，需备注)
- 2 → 3 (完成)

## Error Mapping

| Code | Message | Scenario |
|------|---------|----------|
| 400 | 参数错误 | 必填字段缺失 |
| 400 | 状态流转不合法 | 当前状态无法转换到目标状态 |
| 403 | 无权限 | 当前用户缺少操作权限 |
| 404 | 订单不存在 | ID 不存在 |
