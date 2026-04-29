# Data Model: 功能六至十管理后台（查询能力）

**Date**: 2026-04-29
**Feature**: 003-features-6-10-admin

## Entity Definitions

### YgmEvaluation (评价表)

Maps to `ygm_evaluation`.

| Field | Type | Nullable | Description |
|-------|------|----------|-------------|
| id | Long | NO | PK |
| orderId | Long | NO | 关联订单ID |
| evaluatorId | Long | NO | 评价人ID |
| evaluateeId | Long | NO | 被评价人ID |
| evaluatorType | Integer | NO | 1铲屎官评喵洁士 / 2喵洁士评铲屎官 |
| serviceQuality | Integer | YES | 服务质量分 |
| punctuality | Integer | YES | 准时程度分 |
| professionalism | Integer | YES | 专业程度分 |
| careAttitude | Integer | YES | 爱心程度分 |
| videoRecord | Integer | YES | 视频记录分 |
| communication | Integer | YES | 沟通配合度 |
| environment | Integer | YES | 环境整洁度 |
| descriptionMatch | Integer | YES | 描述准确度 |
| friendliness | Integer | YES | 是否友善 |
| overallRating | BigDecimal | NO | 综合评分 |
| content | String | YES | 评价内容 |
| tags | List<String> | YES | 标签(JSON) |
| photos | List<String> | YES | 照片(JSON) |
| isAnonymous | Integer | NO | 是否匿名 |
| replyContent | String | YES | 回复内容 |
| replyTime | LocalDateTime | YES | 回复时间 |
| appealReason | String | YES | 申诉理由 |
| appealStatus | Integer | YES | 申诉状态 |
| createdAt | LocalDateTime | NO | 创建时间 |
| updatedAt | LocalDateTime | NO | 更新时间 |
| deletedAt | LocalDateTime | YES | 删除时间(逻辑删除) |

**Relations**:
- evaluatorId -> ygm_user.id (评价人)
- evaluateeId -> ygm_user.id (被评价人)
- orderId -> ygm_order.id (关联订单)

### YgmLostCat (寻猫启示)

Maps to `ygm_lost_cat`.

| Field | Type | Nullable | Description |
|-------|------|----------|-------------|
| id | Long | NO | PK |
| userId | Long | NO | 发布用户ID |
| title | String | NO | 标题 |
| description | String | YES | 描述 |
| photos | List<String> | YES | 照片(JSON) |
| longitude | BigDecimal | YES | 经度 |
| latitude | BigDecimal | YES | 纬度 |
| rewardAmount | BigDecimal | YES | 悬赏金额 |
| status | Integer | NO | 0寻找中 / 1已找回 / 2已放弃 |
| winnerClueId | Long | YES | 有效线索ID |
| createdAt | LocalDateTime | NO | 创建时间 |
| updatedAt | LocalDateTime | NO | 更新时间 |
| deletedAt | LocalDateTime | YES | 删除时间(逻辑删除) |

**Relations**:
- userId -> ygm_user.id
- One-to-Many: ygm_lost_cat_clue (线索)

### YgmLostCatClue (寻猫线索)

Maps to `ygm_lost_cat_clue`.

| Field | Type | Nullable | Description |
|-------|------|----------|-------------|
| id | Long | NO | PK |
| lostCatId | Long | NO | 关联寻猫ID |
| userId | Long | NO | 线索提供者ID |
| content | String | NO | 线索内容 |
| photos | List<String> | YES | 照片(JSON) |
| rewardPaid | Integer | NO | 赏金是否发放 |
| status | Integer | NO | 0待确认 / 1有效 / 2无效 |
| createdAt | LocalDateTime | NO | 创建时间 |

**Relations**:
- lostCatId -> ygm_lost_cat.id
- userId -> ygm_user.id

### YgmAiScore (AI猫咪评分)

Maps to `ygm_ai_score`.

| Field | Type | Nullable | Description |
|-------|------|----------|-------------|
| id | Long | NO | PK |
| userId | Long | NO | 评分用户ID |
| catId | Long | YES | 猫咪ID |
| photoUrl | String | NO | 评分照片URL |
| appearanceScore | Integer | YES | 颜值分 |
| cutenessScore | Integer | YES | 可爱度分 |
| healthScore | Integer | YES | 健康度分 |
| activityScore | Integer | YES | 活跃度分 |
| overallScore | Integer | YES | 综合分 |
| breedRankHint | String | YES | 品种内排名提示 |
| reportCardUrl | String | YES | 报告卡URL |
| compareResult | String | YES | 对比结果 |
| createdAt | LocalDateTime | NO | 创建时间 |

**Relations**:
- userId -> ygm_user.id
- catId -> ygm_cat_profile.id

### YgmFeedingPoint (投喂点 / 救助点)

Maps to `ygm_feeding_point`.

| Field | Type | Nullable | Description |
|-------|------|----------|-------------|
| id | Long | NO | PK |
| userId | Long | NO | 上报用户ID |
| locationName | String | YES | 位置名称 |
| address | String | YES | 详细地址 |
| longitude | BigDecimal | NO | 经度 |
| latitude | BigDecimal | NO | 纬度 |
| serviceRadius | Integer | YES | 服务半径 |
| photos | List<String> | YES | 照片(JSON) |
| catCount | Integer | YES | 猫咪数量 |
| isNeutered | Integer | YES | 是否已绝育 |
| urgencyLevel | Integer | NO | 1一般 / 2较急 / 3紧急 |
| heatValue | Integer | NO | 热度值 |
| createdAt | LocalDateTime | NO | 创建时间 |
| updatedAt | LocalDateTime | NO | 更新时间 |
| deletedAt | LocalDateTime | YES | 删除时间(逻辑删除) |

**Relations**:
- userId -> ygm_user.id

## View Objects (Vo)

### YgmEvaluationVo

Extends entity fields plus:
- evaluatorNickname: String (评价人昵称)
- evaluateeNickname: String (被评价人昵称)
- orderNo: String (关联订单号)

### YgmLostCatVo

Extends entity fields plus:
- publisherNickname: String (发布人昵称)
- clueCount: Integer (线索数量)
- clues: List<YgmLostCatClueVo> (线索列表，详情时加载)

### YgmLostCatClueVo

Extends entity fields plus:
- providerNickname: String (提供者昵称)

### YgmAiScoreVo

Extends entity fields plus:
- userNickname: String (评分人昵称)
- catName: String (猫咪名称)

### YgmFeedingPointVo

Same as entity. For admin map/list views, all fields are directly from the table.

## Query Objects (Bo)

### YgmEvaluationBo

| Field | Type | Usage |
|-------|------|-------|
| evaluatorType | Integer | 评价类型筛选 |
| overallRatingMin | BigDecimal | 最低评分筛选 |
| overallRatingMax | BigDecimal | 最高评分筛选 |
| startTime | LocalDateTime | 评价时间起 |
| endTime | LocalDateTime | 评价时间止 |
| orderId | Long | 关联订单筛选 |

### YgmLostCatBo

| Field | Type | Usage |
|-------|------|-------|
| status | Integer | 状态筛选 |
| startTime | LocalDateTime | 发布时间起 |
| endTime | LocalDateTime | 发布时间止 |
| keyword | String | 标题关键词 |

### YgmAiScoreBo

| Field | Type | Usage |
|-------|------|-------|
| userId | Long | 评分人筛选 |
| catId | Long | 猫咪筛选 |
| startTime | LocalDateTime | 评分时间起 |
| endTime | LocalDateTime | 评分时间止 |

### YgmFeedingPointBo

| Field | Type | Usage |
|-------|------|-------|
| isNeutered | Integer | 绝育状态筛选 |
| urgencyLevel | Integer | 紧急程度筛选 |
| keyword | String | 位置名称/地址关键词 |
