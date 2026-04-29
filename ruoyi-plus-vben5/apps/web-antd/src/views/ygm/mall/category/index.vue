<template>
  <Page auto-content-height>
    <VbenVxeGrid ref="gridRef" v-bind="gridOptions">
      <template #toolbar-tools>
        <Space>
          <a-button type="primary" v-access:code="['ygm:mall:category:add']" @click="handleAdd">新增</a-button>
        </Space>
      </template>

      <template #action="{ row }">
        <Space>
          <a @click="handleDetail(row.id)">详情</a>
          <a v-access:code="['ygm:mall:category:edit']" @click="handleEdit(row)">编辑</a>
          <Popconfirm title="确认删除？" @confirm="handleDelete(row)">
            <a v-access:code="['ygm:mall:category:remove']" @click.stop="">删除</a>
          </Popconfirm>
        </Space>
      </template>
    </VbenVxeGrid>

    <DetailDrawer ref="detailRef" />
    <CategoryDrawer ref="drawerRef" @reload="gridApi.query()" />
  </Page>
</template>

<script lang="ts" setup>
import { ref } from 'vue';
import { message, Popconfirm, Space } from 'antdv-next';
import { Page } from '@vben/common-ui';
import { useVbenVxeGrid } from '#/adapter/vxe-table';

import type { VxeGridProps } from '#/adapter/vxe-table';
import type { YgmMallCategoryVo } from '#/api/ygm/mall';
import {
  ygmMallCategoryDelete,
  ygmMallCategoryList,
} from '#/api/ygm/mall';
import DetailDrawer from './detail.vue';
import CategoryDrawer from './category-drawer.vue';
import { columns, querySchema } from './data';

const gridRef = ref();
const detailRef = ref<InstanceType<typeof DetailDrawer>>();
const drawerRef = ref<InstanceType<typeof CategoryDrawer>>();

const gridOptions: VxeGridProps = {
  columns,
  pagerConfig: {},
  proxyConfig: {
    ajax: {
      query: async ({ page }, formValues = {}) => {
        const res = await ygmMallCategoryList({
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

function handleAdd() {
  drawerRef.value?.drawerApi.setData({});
  drawerRef.value?.drawerApi.open();
}

function handleEdit(row: YgmMallCategoryVo) {
  drawerRef.value?.drawerApi.setData({ id: row.id });
  drawerRef.value?.drawerApi.open();
}

async function handleDelete(row: YgmMallCategoryVo) {
  await ygmMallCategoryDelete([row.id]).send();
  message.success('删除成功');
  await gridApi.query();
}
</script>

