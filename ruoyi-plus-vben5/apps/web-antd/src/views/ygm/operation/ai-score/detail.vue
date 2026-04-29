<template>
  <Drawer title="AI评分详情" v-bind="drawerProps">
    <Descriptions bordered :column="2" size="small">
      <DescriptionsItem label="ID">{{ detail?.id }}</DescriptionsItem>
      <DescriptionsItem label="评分人">{{ detail?.userNickname ?? '-' }}</DescriptionsItem>
      <DescriptionsItem label="猫咪">{{ detail?.catName ?? '-' }}</DescriptionsItem>
      <DescriptionsItem label="综合得分">{{ detail?.overallScore ?? '-' }}</DescriptionsItem>
      <DescriptionsItem label="颜值分">{{ detail?.appearanceScore ?? '-' }}</DescriptionsItem>
      <DescriptionsItem label="可爱度">{{ detail?.cutenessScore ?? '-' }}</DescriptionsItem>
      <DescriptionsItem label="健康度">{{ detail?.healthScore ?? '-' }}</DescriptionsItem>
      <DescriptionsItem label="活跃度">{{ detail?.activityScore ?? '-' }}</DescriptionsItem>
      <DescriptionsItem label="品种排名">{{ detail?.breedRankHint ?? '-' }}</DescriptionsItem>
      <DescriptionsItem label="评分时间">{{ detail?.createdAt ?? '-' }}</DescriptionsItem>
    </Descriptions>

    <Descriptions bordered :column="1" size="small" class="mt-4">
      <DescriptionsItem label="对比结果">{{ detail?.compareResult ?? '-' }}</DescriptionsItem>
    </Descriptions>

    <div v-if="detail?.photoUrl" class="mt-4">
      <img :src="detail.photoUrl" class="max-h-60 rounded object-contain" />
    </div>
  </Drawer>
</template>

<script lang="ts" setup>
import { computed, ref } from 'vue';
import { useVbenDrawer } from '@vben/common-ui';
import { Descriptions, DescriptionsItem } from 'antdv-next';

import type { YgmAiScoreVo } from '#/api/ygm/operation';
import { ygmAiScoreDetail } from '#/api/ygm/operation';

const detail = ref<YgmAiScoreVo>();

const [Drawer, drawerApi] = useVbenDrawer({
  async onOpenChange(open, data?: { id: number }) {
    if (!open) return;
    if (!data?.id) return;
    detail.value = await ygmAiScoreDetail(data.id).send();
  },
});

const drawerProps = computed(() => Drawer);

defineExpose({ drawerApi });
</script>
