# API Contract: 流浪猫救助地图管理 (Rescue Map Admin)

**Base Path**: `/operation/rescue`
**Module**: ygm-operation

## Endpoints

### 1. List Feeding Points

**GET** `/operation/rescue/list`

**Permission**: `ygm:operation:rescue:list`

**Query Parameters**:

| Parameter | Type | Required | Description |
|-----------|------|----------|-------------|
| isNeutered | Integer | No | 是否已绝育 |
| urgencyLevel | Integer | No | 1一般 / 2较急 / 3紧急 |
| keyword | String | No | 位置名称/地址关键词 |
| pageNum | Integer | No | 页码，默认1 |
| pageSize | Integer | No | 每页条数，默认20 |

**Response**: `TableDataInfo<YgmFeedingPointVo>`

```json
{
  "total": 120,
  "rows": [
    {
      "id": 1,
      "userId": 2001,
      "locationName": "XX小区东门",
      "address": "北京市朝阳区XX路XX号",
      "longitude": 116.4074,
      "latitude": 39.9042,
      "serviceRadius": 500,
      "photos": ["https://cdn.example.com/point1.jpg"],
      "catCount": 5,
      "isNeutered": 1,
      "urgencyLevel": 2,
      "heatValue": 150,
      "createdAt": "2026-04-10 08:00:00"
    }
  ],
  "code": 200,
  "msg": "ok"
}
```

### 2. Get All Feeding Points for Map

**GET** `/operation/rescue/map`

**Permission**: `ygm:operation:rescue:list`

**Query Parameters**:

| Parameter | Type | Required | Description |
|-----------|------|----------|-------------|
| isNeutered | Integer | No | 是否已绝育 |
| urgencyLevel | Integer | No | 紧急程度筛选 |

**Response**: `R<List<YgmFeedingPointVo>>`

```json
{
  "code": 200,
  "msg": "ok",
  "data": [
    {
      "id": 1,
      "locationName": "XX小区东门",
      "address": "北京市朝阳区XX路XX号",
      "longitude": 116.4074,
      "latitude": 39.9042,
      "photos": ["https://cdn.example.com/point1.jpg"],
      "catCount": 5,
      "isNeutered": 1,
      "urgencyLevel": 2,
      "heatValue": 150
    }
  ]
}
```

### 3. Get Feeding Point Detail

**GET** `/operation/rescue/{id}`

**Permission**: `ygm:operation:rescue:query`

**Path Variables**:

| Parameter | Type | Required | Description |
|-----------|------|----------|-------------|
| id | Long | Yes | 投喂点ID |

**Response**: `R<YgmFeedingPointVo>`

```json
{
  "code": 200,
  "msg": "ok",
  "data": {
    "id": 1,
    "userId": 2001,
    "locationName": "XX小区东门",
    "address": "北京市朝阳区XX路XX号",
    "longitude": 116.4074,
    "latitude": 39.9042,
    "serviceRadius": 500,
    "photos": ["https://cdn.example.com/point1.jpg"],
    "catCount": 5,
    "isNeutered": 1,
    "urgencyLevel": 2,
    "heatValue": 150,
    "createdAt": "2026-04-10 08:00:00",
    "updatedAt": "2026-04-10 08:00:00"
  }
}
```

## Error Responses

| Code | Message | Scenario |
|------|---------|----------|
| 403 | 暂无权限 | 用户无对应权限 |
| 404 | 救助点不存在 | id 无效或已删除 |
