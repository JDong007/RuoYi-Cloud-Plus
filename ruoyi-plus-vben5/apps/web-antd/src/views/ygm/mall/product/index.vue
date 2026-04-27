<template>
  <Page auto-content-height>
    <VbenVxeGrid ref="gridRef" v-bind="gridOptions">
      <template #status="{ row }">
        <ApiSwitch
          :api="(checked) => handleStatus(row.id, checked)"
          :checked-value="1"
          :unchecked-value="0"
          :value="row.status"
          checked-children="上架"
          un-checked-children="下架"
        />
      </template>

      <template #action="{ row }">
        <a @click="handleDetail(row.id)">详情</a>
      </template>
    </VbenVxeGrid>

    <DetailDrawer ref="detailRef" />
  </Page>
</template>

<script lang="ts" setup>
import { ref } from 'vue';
import { message } from 'ant-design-vue';
import { ApiSwitch, Page, useVbenVxeGrid } from '@vben/common-ui';

import { ygmMallProductChangeStatus, ygmMallProductList } from '#/api/ygm/mall';
import DetailDrawer from './detail.vue';
import { columns, querySchema } from './data';

const gridRef = ref();
const detailRef = ref<InstanceType<typeof DetailDrawer>>();

const [VbenVxeGrid, gridApi] = useVbenVxeGrid({
  columns,
  formOptions: {
    schema: querySchema,
    showAdvancedButton: true,
  },
  proxyConfig: {
    ajax: {
      query: async ({ page, form }) => {
        const res = await ygmMallProductList({
          ...form,
          pageNum: page.currentPage,
          pageSize: page.pageSize,
        }).send();
        return { result: res.rows, total: res.total };
      },
    },
  },
});

function handleDetail(id: number) {
  detailRef.value?.drawerApi.open(true, { id });
}

async function handleStatus(productId: number, checked: boolean) {
  await ygmMallProductChangeStatus({ productId, status: checked ? 1 : 0 }).send();
  message.success('状态已更新');
  await gridApi.query();
}
</script>

