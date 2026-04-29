<script setup lang="ts">
import type { VbenFormProps } from '@vben/common-ui';

import type { VxeGridProps } from '#/adapter/vxe-table';
import type { YgmAdoptionApplyVO } from '#/api/ygm/adoption';

import { Page, useVbenDrawer } from '@vben/common-ui';

import { Space, Tag } from 'antdv-next';

import { useVbenVxeGrid } from '#/adapter/vxe-table';
import { ygmAdoptionApplyList } from '#/api/ygm/adoption';

import { columns, querySchema } from './data';
import ApplyDetailDrawer from './detail.vue';

const formOptions: VbenFormProps = {
  schema: querySchema(),
  commonConfig: {
    labelWidth: 120,
    componentProps: {
      allowClear: true,
    },
  },
  wrapperClass: 'grid-cols-1 md:grid-cols-2 lg:grid-cols-3',
};

const gridOptions: VxeGridProps<YgmAdoptionApplyVO> = {
  columns,
  height: 'auto',
  pagerConfig: {},
  proxyConfig: {
    ajax: {
      query: async ({ page }, formValues = {}) => {
        return await ygmAdoptionApplyList({
          pageNum: page.currentPage,
          pageSize: page.pageSize,
          ...formValues,
        });
      },
    },
  },
  rowConfig: {
    keyField: 'id',
  },
  id: 'ygm-adoption-apply-index',
};

const [BasicTable, tableApi] = useVbenVxeGrid({
  formOptions,
  gridOptions,
});

const [ApplyDetail, applyDetailApi] = useVbenDrawer({
  connectedComponent: ApplyDetailDrawer,
});

function openDetail(row: YgmAdoptionApplyVO) {
  applyDetailApi.setData({ applyId: row.id });
  applyDetailApi.open();
}
</script>

<template>
  <Page :auto-content-height="true">
    <BasicTable table-title="领养治理-申请管理">
      <template #toolbar-tools>
        <Space>
          <a-button type="primary" @click="tableApi.query()">刷新</a-button>
        </Space>
      </template>

      <template #status="{ row }">
        <Tag v-if="row.status === 1" color="green">通过</Tag>
        <Tag v-else-if="row.status === 2" color="red">拒绝</Tag>
        <Tag v-else color="orange">待审</Tag>
      </template>

      <template #action="{ row }">
        <Space>
          <action-button v-access:code="['ygm:adoption:apply:query']" @click="openDetail(row)">
            详情
          </action-button>
        </Space>
      </template>
    </BasicTable>

    <ApplyDetail />
  </Page>
</template>
