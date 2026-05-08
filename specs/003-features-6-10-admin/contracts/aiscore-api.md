# API Contract: AI猫咪评分管理 (AiScore Admin)

**Base Path**: `/operation/ai-score`
**Module**: ygm-operation

## Endpoints

### 1. List AI Scores

**GET** `/operation/ai-score/list`

**Permission**: `ygm:operation:aiScore:list`

**Query Parameters**:

| Parameter | Type | Required | Description |
|-----------|------|----------|-------------|
| userId | Long | No | 评分用户ID |
| catId | Long | No | 猫咪ID |
| startTime | String | No | 评分时间起 (yyyy-MM-dd HH:mm:ss) |
| endTime | String | No | 评分时间止 (yyyy-MM-dd HH:mm:ss) |
| pageNum | Integer | No | 页码，默认1 |
| pageSize | Integer | No | 每页条数，默认20 |

**Response**: `TableDataInfo<YgmAiScoreVo>`

```json
{
  "total": 80,
  "rows": [
    {
      "id": 1,
      "userId": 2001,
      "userNickname": "铲屎官小王",
      "catId": 1001,
      "catName": "咪咪",
      "photoUrl": "https://cdn.example.com/cat-photo.jpg",
      "overallScore": 85,
      "breedRankHint": "前10%",
      "createdAt": "2026-04-18 09:00:00"
    }
  ],
  "code": 200,
  "msg": "ok"
}
```

### 2. Get AI Score Detail

**GET** `/operation/ai-score/{id}`

**Permission**: `ygm:operation:aiScore:query`

**Path Variables**:

| Parameter | Type | Required | Description |
|-----------|------|----------|-------------|
| id | Long | Yes | 评分记录ID |

**Response**: `R<YgmAiScoreVo>`

```json
{
  "code": 200,
  "msg": "ok",
  "data": {
    "id": 1,
    "userId": 2001,
    "userNickname": "铲屎官小王",
    "catId": 1001,
    "catName": "咪咪",
    "photoUrl": "https://cdn.example.com/cat-photo.jpg",
    "appearanceScore": 88,
    "cutenessScore": 90,
    "healthScore": 82,
    "activityScore": 80,
    "overallScore": 85,
    "breedRankHint": "前10%",
    "reportCardUrl": "https://cdn.example.com/report-1.jpg",
    "compareResult": null,
    "createdAt": "2026-04-18 09:00:00"
  }
}
```

## Error Responses

| Code | Message | Scenario |
|------|---------|----------|
| 403 | 暂无权限 | 用户无对应权限 |
| 404 | 评分记录不存在 | id 无效 |
