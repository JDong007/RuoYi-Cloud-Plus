# API Contract: 评价管理 (Evaluation Admin)

**Base Path**: `/operation/evaluation`
**Module**: ygm-operation

## Endpoints

### 1. List Evaluations

**GET** `/operation/evaluation/list`

**Permission**: `ygm:operation:evaluation:list`

**Query Parameters**:

| Parameter | Type | Required | Description |
|-----------|------|----------|-------------|
| evaluatorType | Integer | No | 1铲屎官评喵洁士 / 2喵洁士评铲屎官 |
| overallRatingMin | BigDecimal | No | 最低综合评分 |
| overallRatingMax | BigDecimal | No | 最高综合评分 |
| orderId | Long | No | 关联订单ID |
| startTime | String | No | 评价时间起 (yyyy-MM-dd HH:mm:ss) |
| endTime | String | No | 评价时间止 (yyyy-MM-dd HH:mm:ss) |
| pageNum | Integer | No | 页码，默认1 |
| pageSize | Integer | No | 每页条数，默认20 |

**Response**: `TableDataInfo<YgmEvaluationVo>`

```json
{
  "total": 100,
  "rows": [
    {
      "id": 1,
      "orderId": 1001,
      "evaluatorId": 2001,
      "evaluatorNickname": "铲屎官小王",
      "evaluateeId": 3001,
      "evaluateeNickname": "喵洁士小李",
      "evaluatorType": 1,
      "overallRating": 4.5,
      "content": "服务很好，猫咪很喜欢的样子~",
      "tags": ["超有耐心", "准时达人"],
      "photos": ["https://cdn.example.com/photo1.jpg"],
      "isAnonymous": 0,
      "createdAt": "2026-04-20 14:30:00"
    }
  ],
  "code": 200,
  "msg": "ok"
}
```

### 2. Get Evaluation Detail

**GET** `/operation/evaluation/{id}`

**Permission**: `ygm:operation:evaluation:query`

**Path Variables**:

| Parameter | Type | Required | Description |
|-----------|------|----------|-------------|
| id | Long | Yes | 评价ID |

**Response**: `R<YgmEvaluationVo>`

```json
{
  "code": 200,
  "msg": "ok",
  "data": {
    "id": 1,
    "orderId": 1001,
    "evaluatorId": 2001,
    "evaluatorNickname": "铲屎官小王",
    "evaluateeId": 3001,
    "evaluateeNickname": "喵洁士小李",
    "evaluatorType": 1,
    "serviceQuality": 5,
    "punctuality": 4,
    "professionalism": 5,
    "careAttitude": 5,
    "videoRecord": 4,
    "communication": 5,
    "environment": 4,
    "descriptionMatch": 5,
    "friendliness": 5,
    "overallRating": 4.5,
    "content": "服务很好，猫咪很喜欢的样子~",
    "tags": ["超有耐心", "准时达人"],
    "photos": ["https://cdn.example.com/photo1.jpg"],
    "isAnonymous": 0,
    "replyContent": "感谢您的认可！",
    "replyTime": "2026-04-20 15:00:00",
    "appealReason": null,
    "appealStatus": null,
    "createdAt": "2026-04-20 14:30:00",
    "updatedAt": "2026-04-20 15:00:00"
  }
}
```

## Error Responses

| Code | Message | Scenario |
|------|---------|----------|
| 403 | 暂无权限 | 用户无对应权限 |
| 404 | 评价不存在 | id 无效或已删除 |
