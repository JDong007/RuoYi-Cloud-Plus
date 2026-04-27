<template>
  <BasicDrawer title="订单详情" v-bind="drawerProps">
    <Descriptions bordered :column="1" size="small">
      <DescriptionsItem label="ID">{{ detail?.id }}</DescriptionsItem>
      <DescriptionsItem label="订单号">{{ detail?.orderNo }}</DescriptionsItem>
      <DescriptionsItem label="用户ID">{{ detail?.userId }}</DescriptionsItem>
      <DescriptionsItem label="订单类型">{{ detail?.orderType ?? '-' }}</DescriptionsItem>
      <DescriptionsItem label="总金额">{{ detail?.totalAmount ?? '-' }}</DescriptionsItem>
      <DescriptionsItem label="公益金额">{{ detail?.charityAmount ?? '-' }}</DescriptionsItem>
      <DescriptionsItem label="订单状态">{{ detail?.status ?? '-' }}</DescriptionsItem>
      <DescriptionsItem label="支付状态">{{ detail?.payStatus ?? '-' }}</DescriptionsItem>
      <DescriptionsItem label="创建时间">{{ detail?.createdAt ?? '-' }}</DescriptionsItem>
      <DescriptionsItem label="更新时间">{{ detail?.updatedAt ?? '-' }}</DescriptionsItem>
    </Descriptions>

    <div style="margin-top: 16px">
      <h3 style="margin-bottom: 8px">订单明细</h3>
      <Table
        :columns="itemColumns"
        :data-source="detail?.items ?? []"
        :pagination="false"
        row-key="id"
        size="small"
      />
    </div>
  </BasicDrawer>
</template>

<script lang="ts" setup>
import { computed, ref } from 'vue';
import { BasicDrawer, useVbenDrawer } from '@vben/common-ui';
import { Descriptions, DescriptionsItem, Table } from 'ant-design-vue';

import type { YgmMallOrderVo } from '#/api/ygm/mall';
import { ygmMallOrderDetail } from '#/api/ygm/mall';

const detail = ref<YgmMallOrderVo>();

const itemColumns = [
  { title: 'ID', dataIndex: 'id', width: 80 },
  { title: '商品ID', dataIndex: 'productId', width: 120 },
  { title: 'SKU ID', dataIndex: 'skuId', width: 120 },
  { title: '数量', dataIndex: 'quantity', width: 80 },
  { title: '单价', dataIndex: 'salePrice', width: 120 },
  { title: '小计', dataIndex: 'totalAmount', width: 120 },
  { title: '公益金额', dataIndex: 'charityAmount', width: 120 },
];

const [Drawer, drawerApi] = useVbenDrawer({
  async onOpenChange(open, data?: { id: number }) {
    if (!open) return;
    if (!data?.id) return;
    detail.value = await ygmMallOrderDetail(data.id).send();
  },
});

const drawerProps = computed(() => Drawer);

defineExpose({ drawerApi });
</script>

