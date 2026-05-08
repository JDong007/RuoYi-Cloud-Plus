# Feature Specification: 商城后台增删改功能

**Feature Branch**: `002-mall-crud`  
**Created**: 2026-04-29  
**Status**: Draft  
**Input**: User description: "商城需要添加增删改的功能。前端后端一起写。"

## User Scenarios & Testing *(mandatory)*

### User Story 1 - 商品信息管理 (Priority: P1)

管理员需要维护商城商品信息，包括新增商品、修改商品详情和删除下架商品。

**Why this priority**: 商品是商城的核心数据，没有商品信息维护能力，商城无法运营。

**Independent Test**: 管理员可以独立完成商品的增删改操作，并在前台看到对应变化。

**Acceptance Scenarios**:

1. **Given** 管理员在商品列表页面，**When** 点击"新增商品"并填写完整商品信息提交，**Then** 新商品出现在商品列表中
2. **Given** 管理员在商品列表页面，**When** 选择某个商品点击"编辑"并修改信息后提交，**Then** 商品信息更新并显示最新内容
3. **Given** 管理员在商品列表页面，**When** 选择某个商品点击"删除"并确认，**Then** 该商品从列表中移除（或标记为已删除）

---

### User Story 2 - 商品分类管理 (Priority: P2)

管理员需要组织商品分类结构，便于前台浏览和后台管理。

**Why this priority**: 分类是商品组织的基础，影响用户浏览体验，但可以在商品管理之后实现。

**Independent Test**: 管理员可以独立增删改分类，并将商品关联到不同分类。

**Acceptance Scenarios**:

1. **Given** 管理员在分类管理页面，**When** 点击"新增分类"并填写名称和上级分类后提交，**Then** 新分类出现在分类树中
2. **Given** 管理员在分类管理页面，**When** 编辑某个分类的名称或排序后提交，**Then** 分类信息更新
3. **Given** 管理员在分类管理页面，**When** 删除一个没有商品关联的分类，**Then** 该分类成功删除

---

### User Story 3 - 订单状态管理 (Priority: P3)

管理员需要处理用户订单，修改订单状态（如确认、发货、取消等）。

**Why this priority**: 订单管理是商城运营的重要环节，但相比商品管理优先级略低。

**Independent Test**: 管理员可以查看订单列表并修改订单状态。

**Acceptance Scenarios**:

1. **Given** 管理员在订单列表页面，**When** 选择某个订单并修改状态为"已发货"，**Then** 订单状态更新并记录操作日志

---

### Edge Cases

- 删除有关联商品的分类时如何处理？
- 删除商品时是否需要检查关联订单？
- 批量操作失败时的回滚机制
- 并发编辑时的数据冲突处理

## Requirements *(mandatory)*

### Functional Requirements

- **FR-001**: System MUST 允许管理员创建新商品，包含名称、价格、库存、分类、图片、描述等字段
- **FR-002**: System MUST 允许管理员编辑现有商品的所有信息
- **FR-003**: System MUST 允许管理员删除商品（支持软删除，删除后前台不可见但保留数据）
- **FR-004**: System MUST 允许管理员创建商品分类，支持多级分类结构
- **FR-005**: System MUST 允许管理员编辑分类信息（名称、排序、上级分类）
- **FR-006**: System MUST 允许管理员删除无商品关联的分类；有关联时禁止删除并提示
- **FR-007**: System MUST 支持批量操作：批量删除、批量上架/下架
- **FR-008**: System MUST 允许管理员创建品牌信息（名称、Logo、描述）
- **FR-009**: System MUST 允许管理员编辑和删除品牌信息
- **FR-010**: System MUST 允许管理员查看订单列表并修改订单状态（待支付/已支付/已发货/已完成/已取消）
- **FR-011**: System MUST 预留 SKU 扩展能力：当前版本商品为单规格，数据模型支持后续扩展多规格SKU

### Key Entities *(include if feature involves data)*

- **商品 (Product)**: 名称、价格、库存、分类ID、品牌ID、主图、详情图、描述、状态（上架/下架）
- **分类 (Category)**: 名称、父分类ID、排序、层级、状态
- **品牌 (Brand)**: 名称、Logo、描述、状态
- **订单 (Order)**: 订单号、用户信息、商品信息、金额、状态、时间
- **SKU (预留)**: 规格组合、价格、库存、图片 — 当前版本暂不实现，数据模型预留扩展

## Success Criteria *(mandatory)*

### Measurable Outcomes

- **SC-001**: 管理员可以在3分钟内完成单个商品的新增或编辑操作
- **SC-002**: 商品和分类的增删改操作响应时间不超过2秒
- **SC-003**: 删除操作必须有二次确认，误操作率低于1%
- **SC-004**: 前端表单验证覆盖所有必填字段，提交前拦截90%以上的输入错误

## Assumptions

- 用户具有管理员权限，已通过认证系统登录
- 操作在后台管理界面（admin）进行，非用户端
- 支持图片上传功能（商品主图和详情图）
- 分类支持多级树形结构
- 需要同时开发前端界面和后端API
