# API Contract: 寻猫启示管理 (LostCat Admin)

**Base Path**: `/operation/lost-cat`
**Module**: ygm-operation

## Endpoints

### 1. List Lost Cats

**GET** `/operation/lost-cat/list`

**Permission**: `ygm:operation:lostCat:list`

**Query Parameters**:

| Parameter | Type | Required | Description |
|-----------|------|----------|-------------|
| status | Integer | No | 0寻找中 / 1已找回 / 2已放弃 |
| keyword | String | No | 标题关键词 |
| startTime | String | No | 发布时间起 (yyyy-MM-dd HH:mm:ss) |
| endTime | String | No | 发布时间止 (yyyy-MM-dd HH:mm:ss) |
| pageNum | Integer | No | 页码，默认1 |
| pageSize | Integer | No | 每页条数，默认20 |

**Response**: `TableDataInfo<YgmLostCatVo>`

```json
{
  "total": 50,
  "rows": [
    {
      "id": 1,
      "userId": 2001,
      "publisherNickname": "铲屎官小王",
      "title": "橘猫在朝阳区走失",
      "description": "3岁橘猫，公，已绝育...",
      "photos": ["https://cdn.example.com/cat1.jpg"],
      "longitude": 116.4074,
      "latitude": 39.9042,
      "rewardAmount": 500.00,
      "status": 0,
      "clueCount": 3,
      "createdAt": "2026-04-15 10:00:00"
    }
  ],
  "code": 200,
  "msg": "ok"
}
```

### 2. Get Lost Cat Detail

**GET** `/operation/lost-cat/{id}`

**Permission**: `ygm:operation:lostCat:query`

**Path Variables**:

| Parameter | Type | Required | Description |
|-----------|------|----------|-------------|
| id | Long | Yes | 寻猫启示ID |

**Response**: `R<YgmLostCatVo>`

```json
{
  "code": 200,
  "msg": "ok",
  "data": {
    "id": 1,
    "userId": 2001,
    "publisherNickname": "铲屎官小王",
    "title": "橘猫在朝阳区走失",
    "description": "3岁橘猫，公，已绝育...",
    "photos": ["https://cdn.example.com/cat1.jpg"],
    "longitude": 116.4074,
    "latitude": 39.9042,
    "rewardAmount": 500.00,
    "status": 0,
    "winnerClueId": null,
    "clueCount": 3,
    "clues": [
      {
        "id": 101,
        "lostCatId": 1,
        "userId": 3001,
        "providerNickname": "热心市民",
        "content": "在XX路口看到一只相似的橘猫",
        "photos": ["https://cdn.example.com/clue1.jpg"],
        "rewardPaid": 0,
        "status": 0,
        "createdAt": "2026-04-15 12:00:00"
      }
    ],
    "createdAt": "2026-04-15 10:00:00",
    "updatedAt": "2026-04-15 10:00:00"
  }
}
```

## Error Responses

| Code | Message | Scenario |
|------|---------|----------|
| 403 | 暂无权限 | 用户无对应权限 |
| 404 | 寻猫启示不存在 | id 无效或已删除 |
