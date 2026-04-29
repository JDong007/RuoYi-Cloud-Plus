# Research: 商城后台增删改功能

## Decision: 复用现有技术栈与模式

**Decision**: 不引入新技术，完全复用项目现有 Spring Boot + MyBatis-Plus + Vben5 + antdv-next 栈。

**Rationale**:
- 现有 mall 模块已具备完整的目录结构、实体定义、列表查询能力
- 软删除机制 (`deletedAt`) 已在 Product/Order 实体中实现
- 权限控制 (`@SaCheckPermission`) 和分页查询模式已统一
- 前端 Vben5 的 VxeGrid + 抽屉详情模式已运行良好，只需扩展表单组件

**Alternatives considered**:
- 引入通用 CRUD 生成器：拒绝，因为现有代码已高度定制化，生成器反而增加复杂度
- 提取公共 CRUD Service：拒绝，当前各模块差异较大，过早抽象收益低

## 关键技术点确认

### 后端模式
- **Controller**: 继承 `BaseController`，使用 `@SaCheckPermission` 控制权限
- **Service**: 接口 + Impl 实现，返回 `TableDataInfo<T>` 或 `R<Void>`
- **持久层**: MyBatis-Plus `BaseMapper` + `LambdaQueryWrapper`，软删除通过 `deletedAt IS NULL` 过滤
- **校验**: 前端 BO 字段校验 + 后端 `@Valid` 校验
- **批量操作**: 基于 MyBatis-Plus `update`/`delete` 的 `IN` 条件实现

### 前端模式
- **列表**: `VbenVxeGrid` + `proxyConfig` 自动分页
- **表单**: antdv-next `Form` + `Drawer` 抽屉组件
- **API**: alova `alovaInstance.Get/Post`，统一封装在 `api/ygm/mall.ts`
- **路由**: 动态路由，菜单项在 `src/router/routes/modules/ygm.ts` 中配置

### 新增品牌模块
- 需新建 `YgmMallBrand` 实体、表、Mapper、Service、Controller
- 前端需新建 `views/ygm/mall/brand/` 目录
