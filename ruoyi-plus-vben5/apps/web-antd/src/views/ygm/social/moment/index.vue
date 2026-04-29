<script setup lang="ts">
import type { VbenFormProps } from '@vben/common-ui';

import type { VxeGridProps } from '#/adapter/vxe-table';
import type { YgmMomentVO } from '#/api/ygm/social';

import { Page, useVbenDrawer } from '@vben/common-ui';

import { Space, Tag } from 'antdv-next';

import { useVbenVxeGrid } from '#/adapter/vxe-table';
import { ygmMomentList } from '#/api/ygm/social';

import { columns, querySchema } from './data';
import MomentDetailDrawer from './detail.vue';

const formOptions: VbenFormProps = {
  schema: querySchema(),
  commonConfig: {
    labelWidth: 90,
    componentProps: {
      allowClear: true,
    },
  },
  wrapperClass: 'grid-cols-1 md:grid-cols-2 lg:grid-cols-3',
};

const gridOptions: VxeGridProps<YgmMomentVO> = {
  columns,
  height: 'auto',
  pagerConfig: {},
  proxyConfig: {
    ajax: {
      query: async ({ page }, formValues = {}) => {
        return await ygmMomentList({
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
  id: 'ygm-moment-index',
};

const [BasicTable, tableApi] = useVbenVxeGrid({
  formOptions,
  gridOptions,
});

const [MomentDetail, momentDetailApi] = useVbenDrawer({
  connectedComponent: MomentDetailDrawer,
});

function openDetail(row: YgmMomentVO) {
  momentDetailApi.setData({
    momentId: row.id,
    onAudited: () => tableApi.query(),
  });
  momentDetailApi.open();
}
</script>

<template>
  <Page :auto-content-height="true">
    <BasicTable table-title="咪圈-动态治理">
      <template #toolbar-tools>
        <Space>
          <a-button type="primary" @click="tableApi.query()">刷新</a-button>
        </Space>
      </template>

      <template #auditStatus="{ row }">
        <Tag v-if="row.auditStatus === 1" color="green">通过</Tag>
        <Tag v-else-if="row.auditStatus === 2" color="red">驳回</Tag>
        <Tag v-else color="orange">待审</Tag>
      </template>

      <template #action="{ row }">
        <Space>
          <action-button v-access:code="['ygm:social:moment:query']" @click="openDetail(row)">
            详情/审核
          </action-button>
        </Space>
      </template>
    </BasicTable>

    <MomentDetail />
  </Page>
</template>
