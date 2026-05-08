# Data Model: 商城后台增删改功能

## Entity Definitions

### 商品 (YgmMallProduct)

| Field | Type | Nullable | Description |
|-------|------|----------|-------------|
| id | BIGINT | NO | PK，自增 |
| categoryId | BIGINT | YES | 分类ID |
| productName | VARCHAR | NO | 商品名称 |
| productDesc | VARCHAR | YES | 商品描述 |
| mainImage | VARCHAR | YES | 主图URL |
| merchantType | INT | YES | 商家类型 |
| isSubscription | INT | YES | 是否订阅 |
| subscriptionDiscount | DECIMAL | YES | 订阅折扣 |
| isGroupBuy | INT | YES | 是否团购 |
| groupBuyEndAt | DATETIME | YES | 团购截止时间 |
| salePrice | DECIMAL | YES | 售价 |
| stock | INT | YES | 库存 |
| salesCount | INT | YES | 销量 |
| status | INT | YES | 状态：0=下架，1=上架 |
| createdAt | DATETIME | YES | 创建时间 |
| updatedAt | DATETIME | YES | 更新时间 |
| deletedAt | DATETIME | YES | 软删除时间戳 |

**Validation Rules**:
- `productName`: NOT NULL, length 2-100
- `salePrice`: >= 0
- `stock`: >= 0

**Relationships**:
- N:1 with Category (categoryId)
- 1:N with SKU (预留，当前不实现)

---

### 分类 (YgmMallCategory)

| Field | Type | Nullable | Description |
|-------|------|----------|-------------|
| id | BIGINT | NO | PK，自增 |
| parentId | BIGINT | YES | 父分类ID，NULL=根分类 |
| categoryName | VARCHAR | NO | 分类名称 |
| categoryIcon | VARCHAR | YES | 分类图标URL |
| sortOrder | INT | YES | 排序号，升序 |
| createdAt | DATETIME | YES | 创建时间 |
| updatedAt | DATETIME | YES | 更新时间 |

**Validation Rules**:
- `categoryName`: NOT NULL, length 1-50
- `parentId`: 不能指向自身，不能形成循环引用

**Relationships**:
- 自引用：parentId → id
- 1:N with Product

**Business Rule**:
- 删除分类前必须校验：该分类下无商品关联

---

### 品牌 (YgmMallBrand) — 新增

| Field | Type | Nullable | Description |
|-------|------|----------|-------------|
| id | BIGINT | NO | PK，自增 |
| brandName | VARCHAR | NO | 品牌名称 |
| brandLogo | VARCHAR | YES | 品牌Logo URL |
| brandDesc | VARCHAR | YES | 品牌描述 |
| sortOrder | INT | YES | 排序号 |
| status | INT | YES | 状态：0=禁用，1=启用 |
| createdAt | DATETIME | YES | 创建时间 |
| updatedAt | DATETIME | YES | 更新时间 |
| deletedAt | DATETIME | YES | 软删除时间戳 |

**Validation Rules**:
- `brandName`: NOT NULL, length 1-50, unique

**Relationships**:
- 1:N with Product (预留：product 表需新增 brandId 字段用于后续关联)

---

### 订单 (YgmMallOrder)

| Field | Type | Nullable | Description |
|-------|------|----------|-------------|
| id | BIGINT | NO | PK，自增 |
| userId | BIGINT | NO | 用户ID |
| orderNo | VARCHAR | NO | 订单编号 |
| orderType | INT | YES | 订单类型 |
| totalAmount | DECIMAL | YES | 订单总金额 |
| charityAmount | DECIMAL | YES | 公益金额 |
| status | INT | YES | 订单状态 |
| payStatus | INT | YES | 支付状态 |
| createdAt | DATETIME | YES | 创建时间 |
| updatedAt | DATETIME | YES | 更新时间 |
| deletedAt | DATETIME | YES | 软删除时间戳 |

**Validation Rules**:
- `orderNo`: NOT NULL, unique
- `status`: 状态流转必须合法（见状态机）

**State Transitions**:
```
待支付 → 已支付 → 已发货 → 已完成
  ↓        ↓
已取消   已取消 (已支付后取消需退款流程，本版本暂不实现退款)
```

---

### SKU (YgmMallSku) — 预留，当前版本不实现CRUD

| Field | Type | Nullable | Description |
|-------|------|----------|-------------|
| id | BIGINT | NO | PK，自增 |
| productId | BIGINT | NO | 商品ID |
| skuName | VARCHAR | YES | SKU名称 |
| salePrice | DECIMAL | YES | SKU售价 |
| costPrice | DECIMAL | YES | 成本价 |
| stock | INT | YES | 库存 |
| skuAttrs | VARCHAR | YES | 规格属性JSON |
| createdAt | DATETIME | YES | 创建时间 |
| updatedAt | DATETIME | YES | 更新时间 |

**Note**: 表已存在，但当前版本不实现 SKU 管理功能。数据模型预留，后续版本扩展。
