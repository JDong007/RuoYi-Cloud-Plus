<template>
  <Page auto-content-height>
    <VbenVxeGrid ref="gridRef" v-bind="gridOptions">
      <template #action="{ row }">
        <a @click="handleDetail(row.id)">详情</a>
      </template>
    </VbenVxeGrid>

    <DetailDrawer ref="detailRef" />
  </Page>
</template>

<script lang="ts" setup>
import { ref } from 'vue';
import { Page, useVbenVxeGrid } from '@vben/common-ui';

import { ygmMallCategoryList } from '#/api/ygm/mall';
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
        const res = await ygmMallCategoryList({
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
</script>

