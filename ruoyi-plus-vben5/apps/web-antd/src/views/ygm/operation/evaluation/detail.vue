<template>
  <Drawer title="评价详情" v-bind="drawerProps">
    <Descriptions bordered :column="2" size="small">
      <DescriptionsItem label="ID">{{ detail?.id }}</DescriptionsItem>
      <DescriptionsItem label="订单ID">{{ detail?.orderId ?? '-' }}</DescriptionsItem>
      <DescriptionsItem label="评价人">{{ detail?.evaluatorNickname ?? '-' }}</DescriptionsItem>
      <DescriptionsItem label="被评价人">{{ detail?.evaluateeNickname ?? '-' }}</DescriptionsItem>
      <DescriptionsItem label="评价类型">{{ detail?.evaluatorType === 1 ? '铲屎官评喵洁士' : detail?.evaluatorType === 2 ? '喵洁士评铲屎官' : '-' }}</DescriptionsItem>
      <DescriptionsItem label="综合评分">{{ detail?.overallRating ?? '-' }}</DescriptionsItem>
      <DescriptionsItem label="服务质量">{{ detail?.serviceQuality ?? '-' }}</DescriptionsItem>
      <DescriptionsItem label="准时程度">{{ detail?.punctuality ?? '-' }}</DescriptionsItem>
      <DescriptionsItem label="专业程度">{{ detail?.professionalism ?? '-' }}</DescriptionsItem>
      <DescriptionsItem label="爱心程度">{{ detail?.careAttitude ?? '-' }}</DescriptionsItem>
      <DescriptionsItem label="视频记录">{{ detail?.videoRecord ?? '-' }}</DescriptionsItem>
      <DescriptionsItem label="沟通配合">{{ detail?.communication ?? '-' }}</DescriptionsItem>
      <DescriptionsItem label="环境整洁">{{ detail?.environment ?? '-' }}</DescriptionsItem>
      <DescriptionsItem label="描述准确">{{ detail?.descriptionMatch ?? '-' }}</DescriptionsItem>
      <DescriptionsItem label="是否友善">{{ detail?.friendliness ?? '-' }}</DescriptionsItem>
      <DescriptionsItem label="是否匿名">{{ detail?.isAnonymous === 1 ? '是' : '否' }}</DescriptionsItem>
      <DescriptionsItem label="评价时间">{{ detail?.createdAt ?? '-' }}</DescriptionsItem>
    </Descriptions>
    <Descriptions bordered :column="1" size="small" class="mt-4">
      <DescriptionsItem label="评价内容">{{ detail?.content ?? '-' }}</DescriptionsItem>
      <DescriptionsItem label="标签">{{ detail?.tags ?? '-' }}</DescriptionsItem>
      <DescriptionsItem label="回复内容">{{ detail?.replyContent ?? '-' }}</DescriptionsItem>
      <DescriptionsItem label="申诉理由">{{ detail?.appealReason ?? '-' }}</DescriptionsItem>
    </Descriptions>
  </Drawer>
</template>

<script lang="ts" setup>
import { computed, ref } from 'vue';
import { useVbenDrawer } from '@vben/common-ui';
import { Descriptions, DescriptionsItem } from 'antdv-next';

import type { YgmEvaluationVo } from '#/api/ygm/operation';
import { ygmEvaluationDetail } from '#/api/ygm/operation';

const detail = ref<YgmEvaluationVo>();

const [Drawer, drawerApi] = useVbenDrawer({
  async onOpenChange(open, data?: { id: number }) {
    if (!open) return;
    if (!data?.id) return;
    detail.value = await ygmEvaluationDetail(data.id).send();
  },
});

const drawerProps = computed(() => Drawer);

defineExpose({ drawerApi });
</script>
