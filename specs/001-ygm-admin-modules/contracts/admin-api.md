# Contracts: Admin APIs (约个喵模块1-4)

**Date**: 2026-04-27  
**Feature**: `specs/001-ygm-admin-modules/spec.md`  

This document defines the admin-facing API contract at a functional level:
endpoints, inputs, outputs, and error expectations. Concrete paths/names can be
aligned to existing platform conventions during implementation, but the shape
must remain stable across frontend/backend.

## Conventions

- **List endpoints**: support paging + filtering and return stable ordering.
- **Detail endpoints**: return full editable fields + readonly metadata.
- **Mutations**: return clear success/failure with a user-facing message.
- **Errors**: validation errors are explicit; forbidden operations return a clear reason.

## 1) 用户管理（ygm-user）

### List users

**Input**:

- filters: phone (exact/contains), status, user_type, created_at range
- paging: page_no, page_size

**Output (list item)**:

- id, user_no, phone, nickname, user_type, status, last_login_time, created_at

### Get user detail

**Input**: user_id

**Output**:

- base profile fields + extended fields used by admin (e.g. email, open_id presence flags)
- derived flags: has_cleaner_profile (boolean)

### Update user status

**Input**:

- user_id
- status: disabled / normal / blacklist
- reason (optional)

**Output**:

- updated status + effective time + operator trace id (if available)

## 2) 喵洁士管理（ygm-mjs）

### List cleaners

**Input**:

- filters: mjs_no, apply_status, status, level, rating range, user_id/phone
- paging: page_no, page_size

**Output (list item)**:

- cleaner_id, mjs_no, apply_status, status, level, rating, total_orders
- linked user summary: user_id, phone, nickname, user_status

### Get cleaner detail

**Input**: cleaner_id

**Output**:

- cleaner profile fields
- linked user summary (from user lookup contract)
- areas (optional), schedules (optional)

### Update cleaner status / progress

**Input**:

- cleaner_id
- status / apply_status updates (limited to allowed transitions)
- reason (optional)

**Output**:

- updated fields + message

## 3) 商城管理（ygm-mall）

### Category maintenance

- **List categories**
  - output: id, parent_id, name, icon, sort_order, created_at
- **Create/Edit category**
  - input: parent_id, name, icon, sort_order
  - output: updated category snapshot

### Product & SKU maintenance

- **List products**
  - filters: category_id, status, merchant_type, name contains
  - output: id, name, category, status, sale_price, stock, sales_count
- **Get product detail**
  - output: product + sku list
- **Create/Edit product**
  - input: product fields + sku set (create/update)
  - output: product snapshot
- **Update product status**
  - input: product_id, status
  - output: status snapshot

### Order views

- **List orders**
  - filters: order_no, status, pay_status, user_id/phone, created_at range
  - output: id, order_no, user_id, total_amount, status, pay_status, created_at
- **Get order detail**
  - output: order + items + user summary

## 4) 咪圈治理（ygm-social）

### List moments

**Input**:

- filters: audit_status, content_level, user_id, created_at range, keyword
- paging: page_no, page_size

**Output (list item)**:

- moment_id, user_id, content_type, audit_status, content_level
- counters: like/comment/collect/view
- created_at

### Get moment detail

**Input**: moment_id

**Output**:

- content + media urls
- user summary
- audit_status + audit history placeholder (if supported)

### Update moment audit status

**Input**:

- moment_id
- audit_status: approve / reject
- reason (required for reject)

**Output**:

- updated audit_status + message

## 5) 领养治理（ygm-adoption）

### List adoption listings

**Input**:

- filters: status, audit_status, user_id, created_at range, cat_name keyword
- paging: page_no, page_size

**Output (list item)**:

- adoption_id, user_id, cat_name, status, audit_status, created_at

### Get adoption detail

**Input**: adoption_id

**Output**:

- full listing fields + user summary

### List adoption applications

**Input**:

- filters: adoption_id, applicant_user_id, status, created_at range
- paging: page_no, page_size

**Output**:

- apply_id, adoption_id, applicant_user_id, status, created_at

### Get application detail

**Input**: apply_id

**Output**:

- application fields + adoption summary + applicant user summary