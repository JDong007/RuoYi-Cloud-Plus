<template>
  <Drawer title="寻猫启示详情" v-bind="drawerProps">
    <Descriptions bordered :column="2" size="small">
      <DescriptionsItem label="ID">{{ detail?.id }}</DescriptionsItem>
      <DescriptionsItem label="发布人">{{ detail?.publisherNickname ?? '-' }}</DescriptionsItem>
      <DescriptionsItem label="标题">{{ detail?.title ?? '-' }}</DescriptionsItem>
      <DescriptionsItem label="状态">{{ statusText }}</DescriptionsItem>
      <DescriptionsItem label="悬赏金额">{{ detail?.rewardAmount ?? '-' }}</DescriptionsItem>
      <DescriptionsItem label="发布时间">{{ detail?.createdAt ?? '-' }}</DescriptionsItem>
    </Descriptions>

    <Descriptions bordered :column="1" size="small" class="mt-4">
      <DescriptionsItem label="描述">{{ detail?.description ?? '-' }}</DescriptionsItem>
    </Descriptions>

    <div v-if="detail?.clues?.length" class="mt-4">
      <h4>线索记录 ({{ detail?.clueCount }}条)</h4>
      <Descriptions v-for="(clue, idx) in detail.clues" :key="clue.id" bordered :column="2" size="small" class="mt-2">
        <DescriptionsItem label="序号">{{ idx + 1 }}</DescriptionsItem>
        <DescriptionsItem label="提供者">{{ clue.providerNickname ?? '-' }}</DescriptionsItem>
        <DescriptionsItem label="内容">{{ clue.content ?? '-' }}</DescriptionsItem>
        <DescriptionsItem label="状态">{{ clue.status === 0 ? '待确认' : clue.status === 1 ? '有效' : '无效' }}</DescriptionsItem>
        <DescriptionsItem label="赏金发放">{{ clue.rewardPaid === 1 ? '已发放' : '未发放' }}</DescriptionsItem>
        <DescriptionsItem label="提交时间">{{ clue.createdAt ?? '-' }}</DescriptionsItem>
      </Descriptions>
    </div>
  </Drawer>
</template>

<script lang="ts" setup>
import { computed, ref } from 'vue';
import { useVbenDrawer } from '@vben/common-ui';
import { Descriptions, DescriptionsItem } from 'antdv-next';

import type { YgmLostCatVo } from '#/api/ygm/operation';
import { ygmLostCatDetail } from '#/api/ygm/operation';

const detail = ref<YgmLostCatVo>();

const statusText = computed(() => {
  const s = detail.value?.status;
  return s === 0 ? '寻找中' : s === 1 ? '已找回' : s === 2 ? '已放弃' : '-';
});

const [Drawer, drawerApi] = useVbenDrawer({
  async onOpenChange(open, data?: { id: number }) {
    if (!open) return;
    if (!data?.id) return;
    detail.value = await ygmLostCatDetail(data.id).send();
  },
});

const drawerProps = computed(() => Drawer);

defineExpose({ drawerApi });
</script>
