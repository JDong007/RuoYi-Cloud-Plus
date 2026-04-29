<template>
  <Page auto-content-height>
    <VbenVxeGrid ref="gridRef" v-bind="gridOptions">
      <template #status="{ row }">
        <Tag v-if="row.status === 0" color="orange">寻找中</Tag>
        <Tag v-else-if="row.status === 1" color="green">已找回</Tag>
        <Tag v-else-if="row.status === 2" color="default">已放弃</Tag>
        <Tag v-else>未知</Tag>
      </template>

      <template #action="{ row }">
        <Space>
          <a @click="handleDetail(row.id)">详情</a>
        </Space>
      </template>
    </VbenVxeGrid>

    <DetailDrawer ref="detailRef" />
  </Page>
</template>

<script lang="ts" setup>
import { ref } from 'vue';
import { Page } from '@vben/common-ui';
import { Space, Tag } from 'antdv-next';
import { useVbenVxeGrid } from '#/adapter/vxe-table';

import type { VxeGridProps } from '#/adapter/vxe-table';
import type { YgmLostCatVo } from '#/api/ygm/operation';
import { ygmLostCatList } from '#/api/ygm/operation';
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
        const res = await ygmLostCatList({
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
</script>
