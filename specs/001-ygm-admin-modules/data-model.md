# Data Model: 约个喵管理后台（模块1-4）

**Date**: 2026-04-27  
**Feature**: `specs/001-ygm-admin-modules/spec.md`  
**Schema baseline**: `doc/ygm_cat_care.sql`  

## Scope (entities used by admin modules 1-4)

This data model describes the core entities needed for admin list/detail/status workflows in:
`ygm-user`, `ygm-mjs`, `ygm-mall`, `ygm-social`, `ygm-adoption`.

## Entities

### User (`ygm_user`)

**Purpose**: Platform user base profile for admin management and for linking other business objects.

**Key fields**:

- `id` (PK)
- `user_no` (unique)
- `username` (unique)
- `phone` (unique)
- `nickname`, `avatar`
- `user_type` (1 owner / 2 cleaner / 3 both)
- `status` (0 disabled / 1 normal / 2 blacklist)
- `point_balance`
- `last_login_time`, `last_login_ip`
- `created_at`, `updated_at`, `deleted_at`

**Relationships**:

- 1 → many: `ygm_user` → `ygm_user_address`
- 1 → 1 (optional): `ygm_user` → `ygm_cleaner_profile` (by `ygm_cleaner_profile.user_id`)
- 1 → many: `ygm_user` → `ygm_moment` (by `ygm_moment.user_id`)
- 1 → many: `ygm_user` → `ygm_adoption` (by `ygm_adoption.user_id`)

### Cleaner Profile / MJS (`ygm_cleaner_profile`)

**Purpose**: Service provider profile managed by admins.

**Key fields**:

- `id` (PK)
- `user_id` (unique; links to `ygm_user.id`)
- `mjs_no` (unique)
- `level`, `level_name`
- `apply_status` (progress), `status` (online/rest)
- `deposit_amount`, `deposit_status`
- `insurance_status`
- `rating`, `good_rate`, `repurchase_rate`
- `created_at`, `updated_at`, `deleted_at`

**Relationships**:

- many → 1: `ygm_cleaner_profile.user_id` → `ygm_user.id`
- 1 → many: `ygm_cleaner_profile` → `ygm_cleaner_area`
- 1 → many: `ygm_cleaner_profile` → `ygm_cleaner_schedule`

### Mall Category (`ygm_mall_category`)

**Purpose**: Product category tree.

**Key fields**:

- `id` (PK)
- `parent_id`
- `category_name`, `category_icon`, `sort_order`
- `created_at`, `updated_at`

**Relationships**:

- many → 1 (tree): `parent_id` → `ygm_mall_category.id`
- 1 → many: category → products

### Mall Product (`ygm_mall_product`)

**Purpose**: Product master data.

**Key fields**:

- `id` (PK)
- `category_id` (FK target)
- `product_name`, `product_desc`, `main_image`
- `merchant_type` (self/POP)
- `is_subscription`, `subscription_discount`
- `is_group_buy`, `group_buy_end_at`
- `sale_price`, `stock`, `sales_count`
- `status` (0 off / 1 on)
- `created_at`, `updated_at`, `deleted_at`

**Relationships**:

- many → 1: `category_id` → `ygm_mall_category.id`
- 1 → many: product → SKU (`ygm_mall_sku.product_id`)

### Mall SKU (`ygm_mall_sku`)

**Purpose**: Sellable SKU with pricing and inventory.

**Key fields**:

- `id` (PK)
- `product_id`
- `sku_name`
- `sale_price`, `cost_price`, `stock`
- `sku_attrs` (JSON)
- `created_at`, `updated_at`

**Relationships**:

- many → 1: `product_id` → `ygm_mall_product.id`

### Mall Order (`ygm_mall_order`) + Order Item (`ygm_mall_order_item`)

**Purpose**: Admin order monitoring and audit.

**Order key fields**:

- `id` (PK)
- `order_no` (unique), `order_type`
- `user_id`
- `total_amount`, `charity_amount`
- `status`, `pay_status`
- shipping fields (carrier/tracking/nodes)
- `created_at`, `updated_at`, `deleted_at`

**Item key fields**:

- `id` (PK)
- `order_id`
- `sku_id`
- snapshot fields: `product_name`, `sku_name`, `main_image`, `unit_price`, `quantity`, `subtotal`

**Relationships**:

- many → 1: order.`user_id` → `ygm_user.id`
- 1 → many: items.`order_id` → order.`id`

### Social Moment (`ygm_moment`) + Comment (`ygm_comment`) + Topic (`ygm_topic`)

**Purpose**: Admin content governance.

**Moment key fields**:

- `id` (PK), `user_id`
- `content`, `content_type`, `media_urls`
- `topic_id`, `cat_id`
- `audit_status`, `content_level`
- counters: like/comment/collect/view
- `created_at`, `updated_at`, `deleted_at`

**Comment key fields**:

- `id` (PK)
- `moment_id`, `user_id`
- `parent_id`, `reply_to_user_id`
- `content`, `created_at`

**Topic key fields**:

- `id` (PK)
- `topic_name`, `topic_icon`, `description`
- `is_hot`, `post_count`
- `created_at`, `updated_at`

**Relationships**:

- many → 1: moment.`user_id` → `ygm_user.id`
- many → 1: comment.`user_id` → `ygm_user.id`
- many → 1: comment.`moment_id` → `ygm_moment.id`
- many → 1 (optional): moment.`topic_id` → `ygm_topic.id`

### Adoption (`ygm_adoption`) + Apply (`ygm_adoption_apply`) + Followup (`ygm_adoption_followup`)

**Purpose**: Admin review of adoption listings and applications.

**Adoption key fields**:

- `id` (PK), `user_id` (sender)
- cat info: `cat_name`, `breed`, `age_month`, `gender`, `health_status`, `neuter_status`
- `photos`, `description`, `adoption_requirements`
- `reward_amount`
- `status` (listing), `audit_status`
- `created_at`, `updated_at`, `deleted_at`

**Apply key fields**:

- `id` (PK)
- `adoption_id`
- `applicant_user_id`
- `housing_type`, `has_screen_windows`
- `home_visit_video`, `extra_info`
- `status`, `created_at`, `updated_at`

**Followup key fields**:

- `id` (PK)
- `adoption_id`, `apply_id`
- `followup_day` (30/90/180), `due_date`
- `remind_sent`, `content`, `completed_at`, `created_at`

**Relationships**:

- many → 1: adoption.`user_id` → `ygm_user.id`
- many → 1: apply.`adoption_id` → adoption.`id`
- many → 1: apply.`applicant_user_id` → `ygm_user.id`
- many → 1: followup.`adoption_id` → adoption.`id`
- many → 1 (optional): followup.`apply_id` → apply.`id`