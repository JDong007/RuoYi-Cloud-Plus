# Quickstart: 商城后台增删改功能

## Prerequisites

- Java 17 + Maven
- Node 20+ + pnpm
- MySQL (with existing `ygm_cat_care` database)
- Nacos running (for service discovery)

## Backend Setup

### 1. Database Migration

Execute the following SQL to add the new brand table:

```sql
CREATE TABLE IF NOT EXISTS `ygm_mall_brand` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `brand_name` varchar(50) NOT NULL COMMENT '品牌名称',
  `brand_logo` varchar(255) DEFAULT NULL COMMENT '品牌Logo',
  `brand_desc` varchar(500) DEFAULT NULL COMMENT '品牌描述',
  `sort_order` int(11) DEFAULT '0' COMMENT '排序',
  `status` tinyint(1) DEFAULT '1' COMMENT '状态：0-禁用 1-启用',
  `created_at` datetime DEFAULT CURRENT_TIMESTAMP,
  `updated_at` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  `deleted_at` datetime DEFAULT NULL COMMENT '软删除时间',
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_brand_name` (`brand_name`),
  KEY `idx_status` (`status`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='商城品牌表';
```

Update `doc/ygm_cat_care.sql` with the new table definition.

### 2. Compile Backend

```bash
cd /Users/huangjingdong/Desktop/oneself/study/ygm/code/RuoYi-Cloud-Plus
mvn clean compile -pl ruoyi-modules/ygm-system/ygm-mall -am
```

### 3. Start Services

Start Nacos, Gateway, and the ygm-system module (or full stack).

## Frontend Setup

### 1. Install Dependencies

```bash
cd /Users/huangjingdong/Desktop/oneself/study/ygm/code/RuoYi-Cloud-Plus/ruoyi-plus-vben5
pnpm install
```

### 2. Type Check & Build

```bash
pnpm typecheck
pnpm build
```

### 3. Dev Server

```bash
pnpm dev
```

Access the admin panel at `http://localhost:3000` (or configured port).

## Verify Endpoints

After deployment, verify the new endpoints:

```bash
# Product CRUD
curl -X POST http://localhost:8080/ygm/mall/product/create \
  -H "Content-Type: application/json" \
  -H "Authorization: Bearer ${TOKEN}" \
  -d '{"categoryId":1,"productName":"测试商品","salePrice":99.99,"stock":100}'

# Category CRUD
curl -X POST http://localhost:8080/ygm/mall/category/create \
  -H "Content-Type: application/json" \
  -H "Authorization: Bearer ${TOKEN}" \
  -d '{"categoryName":"测试分类","sortOrder":1}'

# Brand CRUD
curl -X POST http://localhost:8080/ygm/mall/brand/create \
  -H "Content-Type: application/json" \
  -H "Authorization: Bearer ${TOKEN}" \
  -d '{"brandName":"测试品牌","status":1}'

# Order Status Update
curl -X POST http://localhost:8080/ygm/mall/order/updateStatus \
  -H "Content-Type: application/json" \
  -H "Authorization: Bearer ${TOKEN}" \
  -d '{"orderId":1,"status":2,"remark":"已发货"}'
```

## Troubleshooting

| Issue | Solution |
|-------|----------|
| 403 Forbidden | Check Sa-Token permissions in admin panel |
| 404 Not Found | Verify gateway route includes `/ygm/mall/**` |
| Validation Error | Check request body against API contract |
| Frontend build error | Run `pnpm clean` then `pnpm install` |
