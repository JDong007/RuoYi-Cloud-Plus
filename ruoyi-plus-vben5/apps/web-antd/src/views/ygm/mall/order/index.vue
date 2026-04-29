<template>
  <Page auto-content-height>
    <VbenVxeGrid ref="gridRef" v-bind="gridOptions">
      <template #action="{ row }">
        <Space>
          <a @click="handleDetail(row.id)">详情</a>
          <a v-access:code="['ygm:mall:order:edit']" @click="handleChangeStatus(row)">修改状态</a>
        </Space>
      </template>
    </VbenVxeGrid>

    <DetailDrawer ref="detailRef" />
  </Page>
</template>

<script lang="ts" setup>
import { ref } from 'vue';
import { message, Space } from 'antdv-next';
import { Page } from '@vben/common-ui';
import { useVbenVxeGrid } from '#/adapter/vxe-table';

import type { VxeGridProps } from '#/adapter/vxe-table';
import type { YgmMallOrderVo } from '#/api/ygm/mall';
import { ygmMallOrderChangeStatus, ygmMallOrderList } from '#/api/ygm/mall';
import DetailDrawer from './detail.vue';
import { columns, querySchema } from './data';

const gridRef = ref();
const detailRef = ref<InstanceType<typeof DetailDrawer>>();

const gridOptions: VxeGridProps = {
  columns,
  pagerConfig: {},
  proxyConfig: {
    ajax: {
      query: async ({ page }, formValues = {}) => {
        const res = await ygmMallOrderList({
          ...formValues,
          pageNum: page.currentPage,
          pageSize: page.pageSize,
        }).send();
        return { result: res.rows, total: res.total };
      },
    },
  },
  rowConfig: {
    keyField: 'id',
  },
};

const [VbenVxeGrid, gridApi] = useVbenVxeGrid({
  formOptions: {
    schema: querySchema,
    showAdvancedButton: true,
  },
  gridOptions,
});

function handleDetail(id: number) {
  detailRef.value?.drawerApi.open(true, { id });
}

async function handleChangeStatus(row: YgmMallOrderVo) {
  const newStatus = row.status === 1 ? 0 : 1;
  await ygmMallOrderChangeStatus({ orderId: row.id, status: newStatus }).send();
  message.success('状态已更新');
  await gridApi.query();
}
</script>

