# Feature Specification: 约个喵管理后台（模块1-4）

**Feature Branch**: `001-ygm-admin-modules`  
**Created**: 2026-04-27  
**Status**: Draft  
**Input**: User description: "先做管理后台模块1-4的接口与页面；拆分用户、喵洁士、商城、咪圈、领养等后台管理能力；喵洁士在展示/关联用户信息时需要跨模块读取用户主体资料。"

## User Scenarios & Testing *(mandatory)*

<!--
  IMPORTANT: User stories should be PRIORITIZED as user journeys ordered by importance.
  Each user story/journey must be INDEPENDENTLY TESTABLE - meaning if you implement just ONE of them,
  you should still have a viable MVP (Minimum Viable Product) that delivers value.
  
  Assign priorities (P1, P2, P3, etc.) to each story, where P1 is the most critical.
  Think of each story as a standalone slice of functionality that can be:
  - Developed independently
  - Tested independently
  - Deployed independently
  - Demonstrated to users independently
-->

### User Story 1 - 管理员可管理“用户与喵洁士基础资料” (Priority: P1)

作为平台管理员，我需要在管理后台对“铲屎官用户”和“喵洁士”进行基础信息的查询与管理，以便平台能够完成基础运营、审核与服务调度的前置工作。

**Why this priority**: 用户与服务者是所有后续订单/社交/领养/商城的主体，缺失会阻塞整体业务推进。

**Independent Test**: 管理员能在后台分别看到用户列表与喵洁士列表，查看详情，并对关键状态字段进行变更，变更结果可在列表与详情中一致呈现。

**Acceptance Scenarios**:

1. **Given** 系统已有若干用户数据，**When** 管理员进入“用户管理”并按手机号/状态筛选，**Then** 能得到符合条件的用户列表并可查看用户详情
2. **Given** 系统已有若干喵洁士资料且存在审核/状态字段，**When** 管理员进入“喵洁士管理”并查看某喵洁士详情，**Then** 能看到基础资料与关键审核/状态信息
3. **Given** 管理员在喵洁士详情页修改其状态（例如上线/休息、入驻进度等），**When** 提交保存，**Then** 列表与详情中的状态立即一致更新且有可理解的结果提示

---

### User Story 2 - 管理员可管理“商城基础数据与订单视图” (Priority: P2)

作为平台管理员，我需要在管理后台维护商城的基础数据（如类目、商品、SKU）并查看订单基础信息，以支撑平台的商品运营与交易监督。

**Why this priority**: 商城是核心变现链路之一，但可在用户与喵洁士管理打底后再推进。

**Independent Test**: 管理员能查看并维护至少一类基础商品数据（类目/商品/SKU）并能查看订单列表与订单详情的关键字段。

**Acceptance Scenarios**:

1. **Given** 系统无类目或类目很少，**When** 管理员新增/编辑商品类目并保存，**Then** 列表能看到新增/更新结果且排序可控
2. **Given** 系统已存在商品与SKU，**When** 管理员查看商品详情，**Then** 能看到商品基础信息与SKU明细
3. **Given** 系统已存在订单数据，**When** 管理员查看订单列表并进入某订单详情，**Then** 能看到订单号、金额、状态、下单用户、商品明细等关键信息

---

### User Story 3 - 管理员可治理“咪圈内容与领养流程信息” (Priority: P3)

作为平台管理员，我需要对“咪圈内容（动态/评论/话题）”和“领养（送养信息/申请/回访）”进行基础管理与审核，以保障社区内容质量与领养安全。

**Why this priority**: 社区与领养属于提升粘性与品牌温度的能力，可在核心业务跑通后逐步上线。

**Independent Test**: 管理员能查看咪圈内容列表与详情，并对审核/状态做变更；同时能查看送养信息与领养申请列表及关键状态。

**Acceptance Scenarios**:

1. **Given** 系统已存在咪圈动态，**When** 管理员查看动态列表并进入详情，**Then** 能看到内容、媒体、发布者、审核状态等信息
2. **Given** 管理员需要处理内容风险，**When** 管理员对动态审核状态进行变更（通过/拒绝），**Then** 该状态在列表与详情一致更新且记录可追溯
3. **Given** 系统已存在送养信息与申请，**When** 管理员查看送养信息与申请列表并进入详情，**Then** 能看到申请人、送养信息、当前状态与必要的备注信息

---

本期范围仅覆盖模块 1-4 对应的后台管理能力，后续模块按同样方式新增用户故事与验收场景。

### Edge Cases

- 数据为空：列表为空时应展示明确的空态，不误导为加载失败
- 权限不足：非授权管理员访问页面或执行操作时应被拒绝并提示原因
- 关键关联缺失：喵洁士关联的用户不存在/不可用时，应给出可处理提示（例如“关联用户不可用”）
- 状态并发：同一条记录被多人同时修改时，系统应避免出现“看似成功但实际未更新”的结果
- 输入异常：筛选条件非法（过长、格式错误）时应返回可理解的提示

## Requirements *(mandatory)*

<!--
  ACTION REQUIRED: The content in this section represents placeholders.
  Fill them out with the right functional requirements.
-->

### Functional Requirements

#### 用户与喵洁士（P1）
- **FR-001**: 系统 MUST 提供“用户管理”后台能力，支持按手机号/状态等条件查询用户列表并查看用户详情
- **FR-002**: 系统 MUST 提供“喵洁士管理”后台能力，支持查询列表、查看详情，并对喵洁士关键状态字段进行维护
- **FR-003**: 系统 MUST 在喵洁士数据中可关联到对应用户主体信息，并在关联不可用时给出明确提示

#### 商城（P2）
- **FR-004**: 系统 MUST 支持商品类目维护（新增/编辑/查询）
- **FR-005**: 系统 MUST 支持商品与SKU的基础信息查看与维护
- **FR-006**: 系统 MUST 支持后台查看订单列表与订单详情的关键字段（订单号、金额、状态、用户、商品明细）

### Key Entities *(include if feature involves data)*

- **用户（User）**: 平台主体账号，包含手机号、昵称、状态、类型等基础信息
- **喵洁士（Cleaner/MJS）**: 服务者资料，包含入驻进度/审核状态、服务能力标签、等级、保证金/保险状态等
- **商品类目（Category）**: 商城分类体系
- **商品（Product）**: 商品主数据，包含名称、描述、主图、状态等
- **SKU（Sku）**: 商品销售规格，包含价格、库存、规格属性等
- **商城订单（Mall Order）**: 交易订单主数据与明细快照
- **咪圈动态（Moment）**: 社区内容主体，包含内容、媒体、审核状态等
- **领养送养信息（Adoption）**: 送养发布信息
- **领养申请（Adoption Apply）**: 对送养信息的申请与审核状态
- **回访记录（Followup）**: 领养后回访任务与完成情况

## Success Criteria *(mandatory)*

<!--
  ACTION REQUIRED: Define measurable success criteria.
  These must be technology-agnostic and measurable.
-->

### Measurable Outcomes

- **SC-001**: 管理员在 3 分钟内完成“用户列表筛选 → 查看某用户详情”的完整操作路径
- **SC-002**: 管理员在 5 分钟内完成“喵洁士列表筛选 → 查看详情 → 修改状态并保存”的完整操作路径
- **SC-003**: 对于“用户管理/喵洁士管理/商城/咪圈/领养”模块的核心列表页，首次进入时 95% 的加载在 3 秒内完成（以管理后台真实网络环境验收）
- **SC-004**: 管理员对内容/状态的变更操作，提交成功后 100% 可在列表与详情一致反映，且不会出现“成功提示但数据未变更”的情况

## Assumptions

<!--
  ACTION REQUIRED: The content in this section represents placeholders.
  Fill them out with the right assumptions based on reasonable defaults
  chosen when the feature description did not specify certain details.
-->

- 管理后台用户为“平台管理员”，已经具备登录能力与访问权限体系
- 本期仅覆盖模块 1-4 的后台管理能力；不包含用户端/喵洁士端的 App/小程序产品交互
- 数据库 `ygm_cat_care` 已存在且基础表结构以 `doc/ygm_cat_care.sql` 为准
- 喵洁士相关能力需要读取/展示用户主体信息，默认存在跨模块的用户资料访问能力
