<script setup lang="ts">
import type { VbenFormProps } from '@vben/common-ui';

import type { VxeGridProps } from '#/adapter/vxe-table';
import type { YgmAdoptionVO } from '#/api/ygm/adoption';

import { Page, useVbenDrawer } from '@vben/common-ui';

import { Space, Tag } from 'antdv-next';

import { useVbenVxeGrid } from '#/adapter/vxe-table';
import { ygmAdoptionListingList } from '#/api/ygm/adoption';

import { columns, querySchema } from './data';
import ListingDetailDrawer from './detail.vue';

const formOptions: VbenFormProps = {
  schema: querySchema(),
  commonConfig: {
    labelWidth: 100,
    componentProps: {
      allowClear: true,
    },
  },
  wrapperClass: 'grid-cols-1 md:grid-cols-2 lg:grid-cols-3',
};

const gridOptions: VxeGridProps<YgmAdoptionVO> = {
  columns,
  height: 'auto',
  pagerConfig: {},
  proxyConfig: {
    ajax: {
      query: async ({ page }, formValues = {}) => {
        return await ygmAdoptionListingList({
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
  id: 'ygm-adoption-listing-index',
};

const [BasicTable, tableApi] = useVbenVxeGrid({
  formOptions,
  gridOptions,
});

const [ListingDetail, listingDetailApi] = useVbenDrawer({
  connectedComponent: ListingDetailDrawer,
});

function openDetail(row: YgmAdoptionVO) {
  listingDetailApi.setData({ adoptionId: row.id });
  listingDetailApi.open();
}
</script>

<template>
  <Page :auto-content-height="true">
    <BasicTable table-title="领养治理-送养信息">
      <template #toolbar-tools>
        <Space>
          <a-button type="primary" @click="tableApi.query()">刷新</a-button>
        </Space>
      </template>

      <template #status="{ row }">
        <Tag v-if="row.status === 1" color="blue">待领养</Tag>
        <Tag v-else-if="row.status === 2" color="green">已领养</Tag>
        <Tag v-else-if="row.status === 3" color="default">下架</Tag>
        <Tag v-else color="default">{{ row.status }}</Tag>
      </template>

      <template #auditStatus="{ row }">
        <Tag v-if="row.auditStatus === 1" color="green">通过</Tag>
        <Tag v-else-if="row.auditStatus === 2" color="red">拒绝</Tag>
        <Tag v-else color="orange">待审</Tag>
      </template>

      <template #action="{ row }">
        <Space>
          <action-button v-access:code="['ygm:adoption:listing:query']" @click="openDetail(row)">
            详情
          </action-button>
        </Space>
      </template>
    </BasicTable>

    <ListingDetail />
  </Page>
</template>
