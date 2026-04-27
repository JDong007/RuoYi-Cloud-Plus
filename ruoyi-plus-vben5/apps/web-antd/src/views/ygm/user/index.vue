<script setup lang="ts">
import type { VbenFormProps } from '@vben/common-ui';

import type { VxeGridProps } from '#/adapter/vxe-table';
import type { YgmUserVO } from '#/api/ygm/user';

import { computed } from 'vue';

import { useAccess } from '@vben/access';
import { Page, useVbenDrawer } from '@vben/common-ui';

import { Space, Tag } from 'antdv-next';

import { useVbenVxeGrid } from '#/adapter/vxe-table';
import { ygmUserChangeStatus, ygmUserList } from '#/api/ygm/user';

import { columns, querySchema } from './data';
import UserDetailDrawer from './detail.vue';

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

const gridOptions: VxeGridProps<YgmUserVO> = {
  columns,
  height: 'auto',
  pagerConfig: {},
  proxyConfig: {
    ajax: {
      query: async ({ page }, formValues = {}) => {
        return await ygmUserList({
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
  id: 'ygm-user-index',
};

const [BasicTable, tableApi] = useVbenVxeGrid({
  formOptions,
  gridOptions,
});

const [UserDetail, userDetailApi] = useVbenDrawer({
  connectedComponent: UserDetailDrawer,
});

function openDetail(row: YgmUserVO) {
  userDetailApi.setData({ userId: row.id });
  userDetailApi.open();
}

async function setStatus(row: YgmUserVO, status: number) {
  await ygmUserChangeStatus({ userId: row.id, status });
  await tableApi.query();
}

const { hasAccessByCodes } = useAccess();
const canEdit = computed(() => hasAccessByCodes(['ygm:user:edit']));
</script>

<template>
  <Page :auto-content-height="true">
    <BasicTable table-title="约个喵-用户列表">
      <template #toolbar-tools>
        <Space>
          <a-button type="primary" @click="tableApi.query()">刷新</a-button>
        </Space>
      </template>

      <template #status="{ row }">
        <Tag v-if="row.status === 1" color="green">正常</Tag>
        <Tag v-else-if="row.status === 2" color="red">黑名单</Tag>
        <Tag v-else color="default">禁用</Tag>
      </template>

      <template #action="{ row }">
        <Space>
          <action-button v-access:code="['ygm:user:query']" @click="openDetail(row)">
            详情
          </action-button>
          <a-button
            v-if="canEdit"
            size="small"
            @click="setStatus(row, 1)"
          >
            设为正常
          </a-button>
          <a-button
            v-if="canEdit"
            danger
            size="small"
            @click="setStatus(row, 0)"
          >
            禁用
          </a-button>
          <a-button
            v-if="canEdit"
            danger
            size="small"
            @click="setStatus(row, 2)"
          >
            拉黑
          </a-button>
        </Space>
      </template>
    </BasicTable>
    <UserDetail />
  </Page>
</template>

