<template>
  <Page auto-content-height>
    <VbenVxeGrid ref="gridRef" v-bind="gridOptions">
      <template #evaluatorType="{ row }">
        <Tag v-if="row.evaluatorType === 1" color="blue">铲屎官评喵洁士</Tag>
        <Tag v-else-if="row.evaluatorType === 2" color="green">喵洁士评铲屎官</Tag>
        <Tag v-else>未知</Tag>
      </template>

      <template #isAnonymous="{ row }">
        <Tag v-if="row.isAnonymous === 1" color="orange">是</Tag>
        <Tag v-else>否</Tag>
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
import type { YgmEvaluationVo } from '#/api/ygm/operation';
import { ygmEvaluationList } from '#/api/ygm/operation';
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
        const res = await ygmEvaluationList({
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
