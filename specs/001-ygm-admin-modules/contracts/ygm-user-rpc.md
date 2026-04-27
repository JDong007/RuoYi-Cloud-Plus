# Contracts: ygm-user RPC (for cross-module lookups)

**Date**: 2026-04-27  
**Feature**: `specs/001-ygm-admin-modules/spec.md`  

## Purpose

Provide a stable, domain-owned contract for querying “约个喵用户” information from other ygm modules
(notably `ygm-mjs`) without direct database coupling.

## Operations

### Get user summary by id

**Input**:
- user_id

**Output**:
- user_id
- phone (masked for display where appropriate)
- nickname
- status
- user_type

### Batch get user summaries

**Input**:
- user_ids (list)

**Output**:
- list of user summaries in the same shape as above

### Get user summary by phone

**Input**:
- phone

**Output**:
- user summary

## Error expectations

- If user does not exist: return a “not found” error that callers can display as “关联用户不存在/不可用”.
- If caller lacks permission: return “forbidden” with a clear reason (admin vs internal calls differ).
