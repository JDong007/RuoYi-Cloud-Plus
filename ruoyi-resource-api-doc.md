# RuoYi Cloud Plus - ruoyi-resource 模块 API 文档

## 模块概述

ruoyi-resource 模块提供资源管理功能，包括：
- 邮件服务
- 短信服务
- 对象存储服务（OSS）
- 对象存储配置管理

---

## 基础信息

- **模块路径**: `/resource`
- **认证方式**: Sa-Token (`@SaCheckPermission`)
- **响应格式**: 统一响应对象 `R<T>`
- **权限标识**: `system:xxx:xxx`

---

## 1. 邮件服务 API

### 1.1 发送邮箱验证码

**接口描述**: 发送邮箱验证码，用于登录验证等场景

**请求方式**: `GET`

**请求路径**: `/email/code`

**权限要求**: 无

**请求参数**:

| 参数名 | 类型 | 必填 | 说明 |
|--------|------|------|------|
| email | String | 是 | 邮箱地址 |

**请求示例**:
```
GET /email/code?email=test@example.com
```

**响应示例**:
```json
{
  "code": 200,
  "msg": "操作成功",
  "data": null
}
```

**功能特性**:
- 限流：同一邮箱 60 秒内只能发送 1 次
- 验证码有效期：默认 2 分钟（可配置）
- 验证码长度：4 位数字
- 需要系统开启邮件功能（mailProperties.enabled = true）

**错误响应**:
```json
{
  "code": 500,
  "msg": "当前系统没有开启邮箱功能！",
  "data": null
}
```

---

## 2. 短信服务 API

### 2.1 发送短信验证码

**接口描述**: 发送短信验证码，用于登录验证等场景

**请求方式**: `GET`

**请求路径**: `/sms/code`

**权限要求**: 无

**请求参数**:

| 参数名 | 类型 | 必填 | 说明 |
|--------|------|------|------|
| phonenumber | String | 是 | 手机号码 |

**请求示例**:
```
GET /sms/code?phonenumber=13800138000
```

**响应示例**:
```json
{
  "code": 200,
  "msg": "操作成功",
  "data": null
}
```

**功能特性**:
- 限流：同一手机号 60 秒内只能发送 1 次
- 验证码有效期：默认 2 分钟（可配置）
- 验证码长度：4 位数字
- 使用短信服务商：tx1（腾讯云短信）

**注意事项**:
- 需要配置短信模板 ID（代码中 `templateId` 需要自行处理）
- 短信服务需要先配置对应的短信服务商账号

---

## 3. 对象存储配置管理 API

### 3.1 查询对象存储配置列表

**接口描述**: 分页查询对象存储配置列表

**请求方式**: `GET`

**请求路径**: `/oss/config/list`

**权限要求**: `system:ossConfig:list`

**请求参数**:

| 参数名 | 类型 | 必填 | 说明 |
|--------|------|------|------|
| configKey | String | 否 | 配置key |
| status | String | 否 | 状态（0=是,1=否） |
| pageNum | Integer | 否 | 页码 |
| pageSize | Integer | 否 | 每页条数 |

**请求示例**:
```
GET /oss/config/list?pageNum=1&pageSize=10
```

**响应示例**:
```json
{
  "code": 200,
  "msg": "查询成功",
  "rows": [
    {
      "ossConfigId": 1,
      "configKey": "qiniu",
      "accessKey": "xxxxxxxx",
      "secretKey": "xxxxxxxx",
      "bucketName": "test-bucket",
      "prefix": "uploads/",
      "endpoint": "s3-cn-north-1.qiniucs.com",
      "domain": "cdn.example.com",
      "isHttps": "Y",
      "region": "cn-north-1",
      "status": "0",
      "ext1": "",
      "remark": "七牛云存储",
      "accessPolicy": "1"
    }
  ],
  "total": 1
}
```

### 3.2 获取对象存储配置详情

**接口描述**: 根据配置 ID 获取对象存储配置详细信息

**请求方式**: `GET`

**请求路径**: `/oss/config/{ossConfigId}`

**权限要求**: `system:ossConfig:list`

**请求参数**:

| 参数名 | 类型 | 必填 | 说明 |
|--------|------|------|------|
| ossConfigId | Long | 是 | OSS配置ID |

**请求示例**:
```
GET /oss/config/1
```

**响应示例**:
```json
{
  "code": 200,
  "msg": "查询成功",
  "data": {
    "ossConfigId": 1,
    "configKey": "qiniu",
    "accessKey": "xxxxxxxx",
    "secretKey": "xxxxxxxx",
    "bucketName": "test-bucket",
    "prefix": "uploads/",
    "endpoint": "s3-cn-north-1.qiniucs.com",
    "domain": "cdn.example.com",
    "isHttps": "Y",
    "region": "cn-north-1",
    "status": "0",
    "ext1": "",
    "remark": "七牛云存储",
    "accessPolicy": "1"
  }
}
```

### 3.3 新增对象存储配置

**接口描述**: 新增对象存储配置

**请求方式**: `POST`

**请求路径**: `/oss/config`

**权限要求**: `system:ossConfig:add`

**请求参数 (SysOssConfigBo)**:

| 参数名 | 类型 | 必填 | 说明 |
|--------|------|------|------|
| configKey | String | 是 | 配置key，长度2-100 |
| accessKey | String | 是 | accessKey，长度2-100 |
| secretKey | String | 是 | 秘钥，长度2-100 |
| bucketName | String | 是 | 桶名称，长度2-100 |
| prefix | String | 否 | 前缀 |
| endpoint | String | 是 | 访问站点，长度2-100 |
| domain | String | 否 | 自定义域名 |
| isHttps | String | 否 | 是否https（Y=是,N=否） |
| region | String | 否 | 域 |
| status | String | 否 | 是否默认（0=是,1=否） |
| ext1 | String | 否 | 扩展字段 |
| remark | String | 否 | 备注 |
| accessPolicy | String | 是 | 桶权限类型(0=private, 1=public, 2=custom) |

**请求示例**:
```json
POST /oss/config
Content-Type: application/json

{
  "configKey": "qiniu",
  "accessKey": "xxxxxxxx",
  "secretKey": "xxxxxxxx",
  "bucketName": "test-bucket",
  "prefix": "uploads/",
  "endpoint": "s3-cn-north-1.qiniucs.com",
  "domain": "cdn.example.com",
  "isHttps": "Y",
  "region": "cn-north-1",
  "status": "0",
  "accessPolicy": "1",
  "remark": "七牛云存储"
}
```

**响应示例**:
```json
{
  "code": 200,
  "msg": "操作成功",
  "data": null
}
```

### 3.4 修改对象存储配置

**接口描述**: 修改对象存储配置

**请求方式**: `PUT`

**请求路径**: `/oss/config`

**权限要求**: `system:ossConfig:edit`

**请求参数 (SysOssConfigBo)**:

| 参数名 | 类型 | 必填 | 说明 |
|--------|------|------|------|
| ossConfigId | Long | 是 | 主键ID（修改时必填） |
| configKey | String | 是 | 配置key |
| accessKey | String | 是 | accessKey |
| secretKey | String | 是 | 秘钥 |
| bucketName | String | 是 | 桶名称 |
| prefix | String | 否 | 前缀 |
| endpoint | String | 是 | 访问站点 |
| domain | String | 否 | 自定义域名 |
| isHttps | String | 否 | 是否https |
| region | String | 否 | 域 |
| status | String | 否 | 状态 |
| ext1 | String | 否 | 扩展字段 |
| remark | String | 否 | 备注 |
| accessPolicy | String | 是 | 桶权限类型 |

**请求示例**:
```json
PUT /oss/config
Content-Type: application/json

{
  "ossConfigId": 1,
  "configKey": "qiniu",
  "accessKey": "xxxxxxxx",
  "secretKey": "xxxxxxxx",
  "bucketName": "test-bucket",
  "prefix": "uploads/",
  "endpoint": "s3-cn-north-1.qiniucs.com",
  "domain": "cdn.example.com",
  "isHttps": "Y",
  "region": "cn-north-1",
  "status": "0",
  "accessPolicy": "1",
  "remark": "七牛云存储"
}
```

**响应示例**:
```json
{
  "code": 200,
  "msg": "操作成功",
  "data": null
}
```

### 3.5 删除对象存储配置

**接口描述**: 删除对象存储配置

**请求方式**: `DELETE`

**请求路径**: `/oss/config/{ossConfigIds}`

**权限要求**: `system:ossConfig:remove`

**请求参数**:

| 参数名 | 类型 | 必填 | 说明 |
|--------|------|------|------|
| ossConfigIds | Long[] | 是 | OSS配置ID数组，逗号分隔 |

**请求示例**:
```
DELETE /oss/config/1,2,3
```

**响应示例**:
```json
{
  "code": 200,
  "msg": "操作成功",
  "data": null
}
```

### 3.6 修改对象存储状态

**接口描述**: 修改对象存储配置状态

**请求方式**: `PUT`

**请求路径**: `/oss/config/changeStatus`

**权限要求**: `system:ossConfig:edit`

**请求参数 (SysOssConfigBo)**:

| 参数名 | 类型 | 必填 | 说明 |
|--------|------|------|------|
| ossConfigId | Long | 是 | OSS配置ID |
| status | String | 是 | 状态（0=启用,1=禁用） |

**请求示例**:
```json
PUT /oss/config/changeStatus
Content-Type: application/json

{
  "ossConfigId": 1,
  "status": "0"
}
```

**响应示例**:
```json
{
  "code": 200,
  "msg": "操作成功",
  "data": null
}
```

---

## 4. 对象存储服务 API

### 4.1 查询OSS对象存储列表

**接口描述**: 分页查询OSS对象存储列表

**请求方式**: `GET`

**请求路径**: `/oss/list`

**权限要求**: `system:oss:list`

**请求参数**:

| 参数名 | 类型 | 必填 | 说明 |
|--------|------|------|------|
| fileName | String | 否 | 文件名 |
| originalName | String | 否 | 原名 |
| service | String | 否 | 服务商 |
| pageNum | Integer | 否 | 页码 |
| pageSize | Integer | 否 | 每页条数 |

**请求示例**:
```
GET /oss/list?pageNum=1&pageSize=10&service=qiniu
```

**响应示例**:
```json
{
  "code": 200,
  "msg": "查询成功",
  "rows": [
    {
      "ossId": 1,
      "fileName": "2024/04/15/test.jpg",
      "originalName": "test.jpg",
      "fileSuffix": ".jpg",
      "url": "https://cdn.example.com/uploads/2024/04/15/test.jpg",
      "ext1": "",
      "createTime": "2024-04-15 10:30:00",
      "createBy": 1,
      "createByName": "admin",
      "service": "qiniu"
    }
  ],
  "total": 1
}
```

### 4.2 根据ID串查询OSS对象

**接口描述**: 根据OSS对象ID数组查询OSS对象列表

**请求方式**: `GET`

**请求路径**: `/oss/listByIds/{ossIds}`

**权限要求**: `system:oss:query`

**请求参数**:

| 参数名 | 类型 | 必填 | 说明 |
|--------|------|------|------|
| ossIds | Long[] | 是 | OSS对象ID数组，逗号分隔 |

**请求示例**:
```
GET /oss/listByIds/1,2,3
```

**响应示例**:
```json
{
  "code": 200,
  "msg": "查询成功",
  "data": [
    {
      "ossId": 1,
      "fileName": "2024/04/15/test.jpg",
      "originalName": "test.jpg",
      "fileSuffix": ".jpg",
      "url": "https://cdn.example.com/uploads/2024/04/15/test.jpg",
      "ext1": "",
      "createTime": "2024-04-15 10:30:00",
      "createBy": 1,
      "createByName": "admin",
      "service": "qiniu"
    }
  ]
}
```

### 4.3 上传文件到OSS

**接口描述**: 上传文件到对象存储服务

**请求方式**: `POST`

**请求路径**: `/oss/upload`

**权限要求**: `system:oss:upload`

**请求参数**:

| 参数名 | 类型 | 必填 | 说明 |
|--------|------|------|------|
| file | MultipartFile | 是 | 上传的文件 |

**请求示例**:
```
POST /oss/upload
Content-Type: multipart/form-data

file: [binary data]
```

**响应示例**:
```json
{
  "code": 200,
  "msg": "上传成功",
  "data": {
    "url": "https://cdn.example.com/uploads/2024/04/15/test.jpg",
    "fileName": "2024/04/15/test.jpg",
    "ossId": "1"
  }
}
```

### 4.4 下载OSS文件

**接口描述**: 从对象存储服务下载文件

**请求方式**: `GET`

**请求路径**: `/oss/download/{ossId}`

**权限要求**: `system:oss:download`

**请求参数**:

| 参数名 | 类型 | 必填 | 说明 |
|--------|------|------|------|
| ossId | Long | 是 | OSS对象ID |

**请求示例**:
```
GET /oss/download/1
```

**响应**: 文件流（直接下载文件）

### 4.5 删除OSS对象

**接口描述**: 删除对象存储服务中的文件

**请求方式**: `DELETE`

**请求路径**: `/oss/{ossIds}`

**权限要求**: `system:oss:remove`

**请求参数**:

| 参数名 | 类型 | 必填 | 说明 |
|--------|------|------|------|
| ossIds | Long[] | 是 | OSS对象ID数组，逗号分隔 |

**请求示例**:
```
DELETE /oss/1,2,3
```

**响应示例**:
```json
{
  "code": 200,
  "msg": "操作成功",
  "data": null
}
```

---

## 数据模型

### SysOssConfigVo（对象存储配置视图对象）

| 字段名 | 类型 | 说明 |
|--------|------|------|
| ossConfigId | Long | 主键 |
| configKey | String | 配置key |
| accessKey | String | accessKey |
| secretKey | String | 秘钥 |
| bucketName | String | 桶名称 |
| prefix | String | 前缀 |
| endpoint | String | 访问站点 |
| domain | String | 自定义域名 |
| isHttps | String | 是否https（Y=是,N=否） |
| region | String | 域 |
| status | String | 是否默认（0=是,1=否） |
| ext1 | String | 扩展字段 |
| remark | String | 备注 |
| accessPolicy | String | 桶权限类型(0=private, 1=public, 2=custom) |

### SysOssVo（OSS对象存储视图对象）

| 字段名 | 类型 | 说明 |
|--------|------|------|
| ossId | Long | 对象存储主键 |
| fileName | String | 文件名 |
| originalName | String | 原名 |
| fileSuffix | String | 文件后缀名 |
| url | String | URL地址 |
| ext1 | String | 扩展字段 |
| createTime | Date | 创建时间 |
| createBy | Long | 上传人ID |
| createByName | String | 上传人名称 |
| service | String | 服务商 |

### SysOssUploadVo（上传响应对象）

| 字段名 | 类型 | 说明 |
|--------|------|------|
| url | String | URL地址 |
| fileName | String | 文件名 |
| ossId | String | 对象存储主键 |

---

## 权限标识说明

| 权限标识 | 说明 |
|----------|------|
| system:ossConfig:list | 查询对象存储配置 |
| system:ossConfig:add | 新增对象存储配置 |
| system:ossConfig:edit | 修改对象存储配置 |
| system:ossConfig:remove | 删除对象存储配置 |
| system:oss:list | 查询OSS对象存储 |
| system:oss:query | 查询OSS对象详情 |
| system:oss:upload | 上传文件到OSS |
| system:oss:download | 下载OSS文件 |
| system:oss:remove | 删除OSS对象 |

---

## 注意事项

1. **文件上传大小限制**: 根据系统配置，默认限制 10MB
2. **文件类型限制**: 支持常见文件格式（图片、文档、压缩包等）
3. **限流保护**: 邮箱和短信验证码都有限流机制，防止滥用
4. **权限验证**: 大部分接口需要对应的权限才能访问
5. **日志记录**: 所有增删改操作都会记录操作日志
6. **防重复提交**: 状态修改接口使用 `@RepeatSubmit` 注解防止重复提交
7. **多存储服务商**: 支持多种云存储服务商（七牛云、阿里云、腾讯云等）

---

## 支持的存储服务商

ruoyi-resource 模块支持以下对象存储服务商：

- 阿里云 OSS
- 腾讯云 COS
- 七牛云
- MinIO
- 其他兼容 S3 协议的存储服务

具体配置请参考各服务商的配置参数说明。
