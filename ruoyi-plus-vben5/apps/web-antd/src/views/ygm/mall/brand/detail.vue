<template>
  <Drawer title="品牌详情" v-bind="drawerProps">
    <Descriptions bordered :column="1" size="small">
      <DescriptionsItem label="ID">{{ detail?.id }}</DescriptionsItem>
      <DescriptionsItem label="品牌名称">{{ detail?.brandName }}</DescriptionsItem>
      <DescriptionsItem label="品牌Logo">{{ detail?.brandLogo ?? '-' }}</DescriptionsItem>
      <DescriptionsItem label="品牌描述">{{ detail?.brandDesc ?? '-' }}</DescriptionsItem>
      <DescriptionsItem label="排序">{{ detail?.sortOrder ?? '-' }}</DescriptionsItem>
      <DescriptionsItem label="状态">{{ detail?.status ?? '-' }}</DescriptionsItem>
      <DescriptionsItem label="创建时间">{{ detail?.createdAt ?? '-' }}</DescriptionsItem>
      <DescriptionsItem label="更新时间">{{ detail?.updatedAt ?? '-' }}</DescriptionsItem>
    </Descriptions>
  </Drawer>
</template>

<script lang="ts" setup>
import { computed, ref } from 'vue';
import { useVbenDrawer } from '@vben/common-ui';
import { Descriptions, DescriptionsItem } from 'antdv-next';

import type { YgmMallBrandVo } from '#/api/ygm/mall';
import { ygmMallBrandDetail } from '#/api/ygm/mall';

const detail = ref<YgmMallBrandVo>();

const [Drawer, drawerApi] = useVbenDrawer({
  async onOpenChange(open, data?: { id: number }) {
    if (!open) return;
    if (!data?.id) return;
    detail.value = await ygmMallBrandDetail(data.id).send();
  },
});

const drawerProps = computed(() => Drawer);

defineExpose({ drawerApi });
</script>
