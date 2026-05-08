<template>
  <Drawer title="救助点详情" v-bind="drawerProps">
    <Descriptions bordered :column="2" size="small">
      <DescriptionsItem label="ID">{{ detail?.id }}</DescriptionsItem>
      <DescriptionsItem label="位置名称">{{ detail?.locationName ?? '-' }}</DescriptionsItem>
      <DescriptionsItem label="详细地址">{{ detail?.address ?? '-' }}</DescriptionsItem>
      <DescriptionsItem label="经度">{{ detail?.longitude ?? '-' }}</DescriptionsItem>
      <DescriptionsItem label="纬度">{{ detail?.latitude ?? '-' }}</DescriptionsItem>
      <DescriptionsItem label="服务半径">{{ detail?.serviceRadius ? detail.serviceRadius + 'm' : '-' }}</DescriptionsItem>
      <DescriptionsItem label="猫咪数量">{{ detail?.catCount ?? '-' }}</DescriptionsItem>
      <DescriptionsItem label="绝育状态">{{ detail?.isNeutered === 1 ? '已绝育' : '未绝育' }}</DescriptionsItem>
      <DescriptionsItem label="紧急程度">{{ urgencyText }}</DescriptionsItem>
      <DescriptionsItem label="热度值">{{ detail?.heatValue ?? '-' }}</DescriptionsItem>
      <DescriptionsItem label="创建时间">{{ detail?.createdAt ?? '-' }}</DescriptionsItem>
    </Descriptions>
  </Drawer>
</template>

<script lang="ts" setup>
import { computed, ref } from 'vue';
import { useVbenDrawer } from '@vben/common-ui';
import { Descriptions, DescriptionsItem } from 'antdv-next';

import type { YgmFeedingPointVo } from '#/api/ygm/operation';
import { ygmRescueDetail } from '#/api/ygm/operation';

const detail = ref<YgmFeedingPointVo>();

const urgencyText = computed(() => {
  const level = detail.value?.urgencyLevel;
  return level === 3 ? '紧急' : level === 2 ? '较急' : level === 1 ? '一般' : '-';
});

const [Drawer, drawerApi] = useVbenDrawer({
  async onOpenChange(open, data?: { id: number }) {
    if (!open) return;
    if (!data?.id) return;
    detail.value = await ygmRescueDetail(data.id).send();
  },
});

const drawerProps = computed(() => Drawer);

defineExpose({ drawerApi });
</script>
