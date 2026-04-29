<template>
  <Drawer title="商品详情" v-bind="drawerProps">
    <Descriptions bordered :column="1" size="small">
      <DescriptionsItem label="ID">{{ detail?.id }}</DescriptionsItem>
      <DescriptionsItem label="类目ID">{{ detail?.categoryId }}</DescriptionsItem>
      <DescriptionsItem label="商品名称">{{ detail?.productName }}</DescriptionsItem>
      <DescriptionsItem label="售价">{{ detail?.salePrice ?? '-' }}</DescriptionsItem>
      <DescriptionsItem label="库存">{{ detail?.stock ?? '-' }}</DescriptionsItem>
      <DescriptionsItem label="销量">{{ detail?.salesCount ?? '-' }}</DescriptionsItem>
      <DescriptionsItem label="状态">{{ detail?.status ?? '-' }}</DescriptionsItem>
      <DescriptionsItem label="创建时间">{{ detail?.createdAt ?? '-' }}</DescriptionsItem>
      <DescriptionsItem label="更新时间">{{ detail?.updatedAt ?? '-' }}</DescriptionsItem>
    </Descriptions>
    <div class="mt-4 text-right">
      <a-button type="primary" v-access:code="['ygm:mall:product:edit']" @click="handleEdit">编辑</a-button>
    </div>
  </Drawer>
</template>

<script lang="ts" setup>
import { computed, ref } from 'vue';
import { useVbenDrawer } from '@vben/common-ui';
import { Descriptions, DescriptionsItem } from 'antdv-next';

import type { YgmMallProductVo } from '#/api/ygm/mall';
import { ygmMallProductDetail } from '#/api/ygm/mall';

const emit = defineEmits<{ edit: [id: number] }>();

const detail = ref<YgmMallProductVo>();

const [Drawer, drawerApi] = useVbenDrawer({
  async onOpenChange(open, data?: { id: number }) {
    if (!open) return;
    if (!data?.id) return;
    detail.value = await ygmMallProductDetail(data.id).send();
  },
});

const drawerProps = computed(() => Drawer);

function handleEdit() {
  if (detail.value?.id) {
    drawerApi.close();
    emit('edit', detail.value.id);
  }
}

defineExpose({ drawerApi });
</script>

