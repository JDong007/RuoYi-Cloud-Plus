<script setup lang="ts">
import type { VbenFormProps } from '@vben/common-ui';

import type { VxeGridProps } from '#/adapter/vxe-table';
import type { YgmCleanerVO } from '#/api/ygm/mjs';

import { computed } from 'vue';

import { useAccess } from '@vben/access';
import { Page, useVbenDrawer } from '@vben/common-ui';

import { Space, Tag } from 'antdv-next';

import { useVbenVxeGrid } from '#/adapter/vxe-table';
import {
  ygmCleanerChangeStatus,
  ygmCleanerList,
} from '#/api/ygm/mjs';

import { columns, querySchema } from './data';
import CleanerDetailDrawer from './detail.vue';

const formOptions: VbenFormProps = {
  schema: querySchema(),
  commonConfig: {
    labelWidth: 80,
    componentProps: {
      allowClear: true,
    },
  },
  wrapperClass: 'grid-cols-1 md:grid-cols-2 lg:grid-cols-3',
};

const gridOptions: VxeGridProps<YgmCleanerVO> = {
  columns,
  height: 'auto',
  pagerConfig: {},
  proxyConfig: {
    ajax: {
      query: async ({ page }, formValues = {}) => {
        return await ygmCleanerList({
          pageNum: page.currentPage,
          pageSize: page.pageSize,
          ...formValues,
        });
      },
    },
  },
  rowConfig: {
    keyField: 'cleanerId',
  },
  id: 'ygm-mjs-index',
};

const [BasicTable, tableApi] = useVbenVxeGrid({
  formOptions,
  gridOptions,
});

const [CleanerDetail, cleanerDetailApi] = useVbenDrawer({
  connectedComponent: CleanerDetailDrawer,
});

function openDetail(row: YgmCleanerVO) {
  cleanerDetailApi.setData({ cleanerId: row.cleanerId });
  cleanerDetailApi.open();
}

async function setStatus(row: YgmCleanerVO, status: number) {
  await ygmCleanerChangeStatus({ cleanerId: row.cleanerId, status });
  await tableApi.query();
}

const { hasAccessByCodes } = useAccess();
const canEdit = computed(() => hasAccessByCodes(['ygm:mjs:edit']));
</script>

<template>
  <Page :auto-content-height="true">
    <BasicTable table-title="约个喵-喵洁士列表">
      <template #toolbar-tools>
        <Space>
          <a-button type="primary" @click="tableApi.query()">刷新</a-button>
        </Space>
      </template>

      <template #status="{ row }">
        <Tag v-if="row.status === 1" color="green">接单中</Tag>
        <Tag v-else color="default">休息</Tag>
      </template>

      <template #action="{ row }">
        <Space>
          <action-button v-access:code="['ygm:mjs:query']" @click="openDetail(row)">
            详情
          </action-button>
          <a-button v-if="canEdit" size="small" @click="setStatus(row, 1)">
            接单中
          </a-button>
          <a-button v-if="canEdit" size="small" @click="setStatus(row, 0)">
            休息
          </a-button>
        </Space>
      </template>
    </BasicTable>
    <CleanerDetail />
  </Page>
</template>

