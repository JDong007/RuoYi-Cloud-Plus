<script lang="ts" setup>
import type { VxeGridProps } from '#/adapter/vxe-table';
import type { YgmMallProductVo } from '#/api/ygm/mall';

import { ref } from 'vue';
import { useRouter } from 'vue-router';

import { Page } from '@vben/common-ui';

import { message, Popconfirm, Space } from 'antdv-next';

import { useVbenVxeGrid } from '#/adapter/vxe-table';
import {
  ygmMallProductChangeStatus,
  ygmMallProductDelete,
  ygmMallProductList,
} from '#/api/ygm/mall';
import ApiSwitch from '#/components/global/api-switch.vue';

import { columns, querySchema } from './data';
import DetailDrawer from './detail.vue';

const router = useRouter();
const gridRef = ref();
const detailRef = ref<InstanceType<typeof DetailDrawer>>();

const gridOptions: VxeGridProps = {
  columns,
  pagerConfig: {},
  proxyConfig: {
    ajax: {
      query: async ({ page }, formValues = {}) => {
        const res = await ygmMallProductList({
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
  router.push('/ygm/mall/product/create');
}

function handleEdit(row: YgmMallProductVo) {
  router.push(`/ygm/mall/product/edit/${row.id}`);
}

function handleEditFromDetail(id: number) {
  router.push(`/ygm/mall/product/edit/${id}`);
}

async function handleDelete(row: YgmMallProductVo) {
  await ygmMallProductDelete([row.id]).send();
  message.success('删除成功');
  await gridApi.query();
}

async function handleStatus(productId: number, checked: boolean) {
  await ygmMallProductChangeStatus({ productId, status: checked ? 1 : 0 }).send();
  message.success('状态已更新');
  await gridApi.query();
}
</script>

<template>
  <Page auto-content-height>
    <VbenVxeGrid ref="gridRef" v-bind="gridOptions">
      <template #status="{ row }">
        <ApiSwitch
          :api="(checked) => handleStatus(row.id, checked)"
          :checked-value="1"
          :unchecked-value="0"
          :value="row.status"
          checked-children="上架"
          un-checked-children="下架"
        />
      </template>

      <template #toolbar-tools>
        <Space>
          <a-button type="primary" v-access:code="['ygm:mall:product:add']" @click="handleAdd">新增</a-button>
        </Space>
      </template>

      <template #action="{ row }">
        <Space>
          <a @click="handleDetail(row.id)">详情</a>
          <a v-access:code="['ygm:mall:product:edit']" @click="handleEdit(row)">编辑</a>
          <Popconfirm title="确认删除？" @confirm="handleDelete(row)">
            <a v-access:code="['ygm:mall:product:remove']" @click.stop="">删除</a>
          </Popconfirm>
        </Space>
      </template>
    </VbenVxeGrid>

    <DetailDrawer ref="detailRef" @edit="handleEditFromDetail" />
  </Page>
</template>

