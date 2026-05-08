<template>
  <Page auto-content-height>
    <VbenVxeGrid ref="gridRef" v-bind="gridOptions">
      <template #toolbar-tools>
        <Space>
          <a-button type="primary" v-access:code="['ygm:mall:brand:add']" @click="handleAdd">新增</a-button>
        </Space>
      </template>

      <template #action="{ row }">
        <Space>
          <a @click="handleDetail(row.id)">详情</a>
          <a v-access:code="['ygm:mall:brand:edit']" @click="handleEdit(row)">编辑</a>
          <Popconfirm title="确认删除？" @confirm="handleDelete(row)">
            <a v-access:code="['ygm:mall:brand:remove']" @click.stop="">删除</a>
          </Popconfirm>
        </Space>
      </template>
    </VbenVxeGrid>

    <DetailDrawer ref="detailRef" />
    <BrandDrawer ref="drawerRef" @reload="gridApi.query()" />
  </Page>
</template>

<script lang="ts" setup>
import { ref } from 'vue';
import { message, Popconfirm, Space } from 'antdv-next';
import { Page } from '@vben/common-ui';
import { useVbenVxeGrid } from '#/adapter/vxe-table';

import type { VxeGridProps } from '#/adapter/vxe-table';
import type { YgmMallBrandVo } from '#/api/ygm/mall';
import {
  ygmMallBrandDelete,
  ygmMallBrandList,
} from '#/api/ygm/mall';
import DetailDrawer from './detail.vue';
import BrandDrawer from './brand-drawer.vue';
import { columns, querySchema } from './data';

const gridRef = ref();
const detailRef = ref<InstanceType<typeof DetailDrawer>>();
const drawerRef = ref<InstanceType<typeof BrandDrawer>>();

const gridOptions: VxeGridProps = {
  columns,
  pagerConfig: {},
  proxyConfig: {
    ajax: {
      query: async ({ page }, formValues = {}) => {
        const res = await ygmMallBrandList({
          ...formValues,
          pageNum: page.currentPage,
          pageSize: page.pageSize,
        }).send();
        return { rows: res.rows, total: res.total };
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
  detailRef.value?.drawerApi.setData({ id });
  detailRef.value?.drawerApi.open();
}

function handleAdd() {
  drawerRef.value?.drawerApi.setData({});
  drawerRef.value?.drawerApi.open();
}

function handleEdit(row: YgmMallBrandVo) {
  drawerRef.value?.drawerApi.setData({ id: row.id });
  drawerRef.value?.drawerApi.open();
}

async function handleDelete(row: YgmMallBrandVo) {
  await ygmMallBrandDelete([row.id]).send();
  message.success('删除成功');
  await gridApi.query();
}
</script>
