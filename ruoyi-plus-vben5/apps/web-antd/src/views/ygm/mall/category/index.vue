<script setup lang="ts">
import type { VbenFormProps } from '@vben/common-ui';
import type { Recordable } from '@vben/types';

import type { VxeGridProps } from '#/adapter/vxe-table';

import { nextTick } from 'vue';

import { Page, useVbenDrawer } from '@vben/common-ui';
import { $t } from '@vben/locales';

import { message, Popconfirm, Space } from 'antdv-next';

import { useVbenVxeGrid } from '#/adapter/vxe-table';
import { ygmMallCategoryDelete, ygmMallCategoryTree } from '#/api/ygm/mall';

import CategoryDrawer from './category-drawer.vue';
import { columns, querySchema } from './data';
import DetailDrawer from './detail.vue';

const formOptions: VbenFormProps = {
  commonConfig: {
    labelWidth: 80,
    componentProps: {
      allowClear: true,
    },
  },
  schema: querySchema,
  wrapperClass: 'grid-cols-1 md:grid-cols-2 lg:grid-cols-3',
};

const gridOptions: VxeGridProps = {
  columns,
  height: 'auto',
  keepSource: true,
  pagerConfig: {
    enabled: false,
  },
  proxyConfig: {
    ajax: {
      query: async (_, formValues = {}) => {
        const resp = await ygmMallCategoryTree(formValues).send();
        return { rows: resp };
      },
      querySuccess: () => {
        nextTick(() => {
          expandAll();
        });
      },
    },
  },
  scrollY: {
    enabled: false,
    gt: 0,
  },
  rowConfig: {
    keyField: 'id',
  },
  treeConfig: {
    parentField: 'parentId',
    rowField: 'id',
    transform: true,
  },
  id: 'ygm-mall-category-index',
};

const [BasicTable, tableApi] = useVbenVxeGrid({ formOptions, gridOptions });
const [CategoryDetail, detailApi] = useVbenDrawer({
  connectedComponent: DetailDrawer,
});
const [CategoryEdit, editApi] = useVbenDrawer({
  connectedComponent: CategoryDrawer,
});

function expandAll() {
  tableApi.grid?.setAllTreeExpand(true);
}

function collapseAll() {
  tableApi.grid?.setAllTreeExpand(false);
}

function handleDetail(id: number) {
  detailApi.setData({ id });
  detailApi.open();
}

function handleAdd(row?: Recordable<any>) {
  editApi.setData({ parentId: row?.id });
  editApi.open();
}

function handleSubAdd(row: Recordable<any>) {
  editApi.setData({ parentId: row.id });
  editApi.open();
}

async function handleEdit(row: Recordable<any>) {
  editApi.setData({ id: row.id });
  editApi.open();
}

async function handleDelete(row: Recordable<any>) {
  await ygmMallCategoryDelete([row.id]).send();
  message.success('删除成功');
  await tableApi.query();
}
</script>

<template>
  <Page :auto-content-height="true">
    <BasicTable table-title="类目管理">
      <template #toolbar-tools>
        <Space>
          <a-button @click="collapseAll">
            {{ $t('pages.common.collapse') }}
          </a-button>
          <a-button @click="expandAll">
            {{ $t('pages.common.expand') }}
          </a-button>
          <a-button
            type="primary"
            v-access:code="['ygm:mall:category:add']"
            @click="handleAdd"
          >
            {{ $t('pages.common.add') }}
          </a-button>
        </Space>
      </template>
      <template #action="{ row }">
        <Space>
          <action-button
            v-access:code="['ygm:mall:category:query']"
            @click.stop="handleDetail(row.id)"
          >
            详情
          </action-button>
          <action-button
            v-access:code="['ygm:mall:category:edit']"
            @click.stop="handleEdit(row)"
          >
            {{ $t('pages.common.edit') }}
          </action-button>
          <action-button
            variant="link"
            color="green"
            v-access:code="['ygm:mall:category:add']"
            @click.stop="handleSubAdd(row)"
          >
            新增子类目
          </action-button>
          <Popconfirm
            placement="left"
            title="确认删除？"
            @confirm="handleDelete(row)"
          >
            <action-button
              danger
              v-access:code="['ygm:mall:category:remove']"
              @click.stop=""
            >
              {{ $t('pages.common.delete') }}
            </action-button>
          </Popconfirm>
        </Space>
      </template>
    </BasicTable>
    <CategoryDetail @reload="tableApi.query()" />
    <CategoryEdit @reload="tableApi.query()" />
  </Page>
</template>
