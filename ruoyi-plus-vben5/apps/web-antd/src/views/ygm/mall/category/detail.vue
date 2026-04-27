<template>
  <BasicDrawer title="类目详情" v-bind="drawerProps">
    <Descriptions bordered :column="1" size="small">
      <DescriptionsItem label="ID">{{ detail?.id }}</DescriptionsItem>
      <DescriptionsItem label="父类目ID">{{ detail?.parentId ?? '-' }}</DescriptionsItem>
      <DescriptionsItem label="类目名称">{{ detail?.categoryName }}</DescriptionsItem>
      <DescriptionsItem label="排序">{{ detail?.sortOrder ?? '-' }}</DescriptionsItem>
      <DescriptionsItem label="创建时间">{{ detail?.createdAt ?? '-' }}</DescriptionsItem>
      <DescriptionsItem label="更新时间">{{ detail?.updatedAt ?? '-' }}</DescriptionsItem>
    </Descriptions>
  </BasicDrawer>
</template>

<script lang="ts" setup>
import { computed, ref } from 'vue';
import { BasicDrawer, useVbenDrawer } from '@vben/common-ui';
import { Descriptions, DescriptionsItem } from 'ant-design-vue';

import type { YgmMallCategoryVo } from '#/api/ygm/mall';
import { ygmMallCategoryDetail } from '#/api/ygm/mall';

const detail = ref<YgmMallCategoryVo>();

const [Drawer, drawerApi] = useVbenDrawer({
  async onOpenChange(open, data?: { id: number }) {
    if (!open) return;
    if (!data?.id) return;
    detail.value = await ygmMallCategoryDetail(data.id).send();
  },
});

const drawerProps = computed(() => Drawer);

defineExpose({ drawerApi });
</script>

