<script setup lang="ts">
import type { ID } from '#/api/common';

import { computed, ref } from 'vue';

import { useVbenDrawer } from '@vben/common-ui';

import { Descriptions, DescriptionsItem, Tag } from 'antdv-next';

import { ygmAdoptionListingDetail } from '#/api/ygm/adoption';

const record = ref<any>();
const title = computed(() => '送养详情');

const [BasicDrawer, drawerApi] = useVbenDrawer({
  async onOpenChange(isOpen) {
    if (!isOpen) return;
    drawerApi.drawerLoading(true);
    try {
      const { adoptionId } = drawerApi.getData() as { adoptionId: ID };
      record.value = await ygmAdoptionListingDetail(adoptionId);
    } finally {
      drawerApi.drawerLoading(false);
    }
  },
});
</script>

<template>
  <BasicDrawer :title="title" class="w-[860px]">
    <Descriptions bordered :column="2" size="small">
      <DescriptionsItem label="送养ID">{{ record?.id }}</DescriptionsItem>
      <DescriptionsItem label="送养用户ID">{{ record?.userId }}</DescriptionsItem>
      <DescriptionsItem label="猫咪名">{{ record?.catName }}</DescriptionsItem>
      <DescriptionsItem label="品种">{{ record?.breed }}</DescriptionsItem>
      <DescriptionsItem label="月龄">{{ record?.ageMonth }}</DescriptionsItem>
      <DescriptionsItem label="性别">{{ record?.gender }}</DescriptionsItem>
      <DescriptionsItem label="健康">{{ record?.healthStatus }}</DescriptionsItem>
      <DescriptionsItem label="绝育">{{ record?.neuterStatus }}</DescriptionsItem>
      <DescriptionsItem label="悬赏">{{ record?.rewardAmount }}</DescriptionsItem>
      <DescriptionsItem label="送养状态">
        <Tag v-if="record?.status === 1" color="blue">待领养</Tag>
        <Tag v-else-if="record?.status === 2" color="green">已领养</Tag>
        <Tag v-else-if="record?.status === 3" color="default">下架</Tag>
        <Tag v-else color="default">{{ record?.status }}</Tag>
      </DescriptionsItem>
      <DescriptionsItem label="审核">
        <Tag v-if="record?.auditStatus === 1" color="green">通过</Tag>
        <Tag v-else-if="record?.auditStatus === 2" color="red">拒绝</Tag>
        <Tag v-else color="orange">待审</Tag>
      </DescriptionsItem>
      <DescriptionsItem label="创建时间">{{ record?.createdAt }}</DescriptionsItem>
      <DescriptionsItem label="更新时间">{{ record?.updatedAt }}</DescriptionsItem>
      <DescriptionsItem label="照片(JSON)" :span="2">{{ record?.photos }}</DescriptionsItem>
      <DescriptionsItem label="描述" :span="2">
        <div class="whitespace-pre-wrap">{{ record?.description }}</div>
      </DescriptionsItem>
      <DescriptionsItem label="领养要求" :span="2">{{ record?.adoptionRequirements }}</DescriptionsItem>
    </Descriptions>

    <div class="mt-4">
      <Descriptions bordered :column="2" size="small" title="送养人摘要">
        <DescriptionsItem label="用户ID">
          {{ record?.senderSummary?.userId ?? '-' }}
        </DescriptionsItem>
        <DescriptionsItem label="手机号">
          {{ record?.senderSummary?.phone ?? '-' }}
        </DescriptionsItem>
        <DescriptionsItem label="昵称">
          {{ record?.senderSummary?.nickname ?? '-' }}
        </DescriptionsItem>
        <DescriptionsItem label="状态">
          {{ record?.senderSummary?.status ?? '-' }}
        </DescriptionsItem>
        <DescriptionsItem label="类型">
          {{ record?.senderSummary?.userType ?? '-' }}
        </DescriptionsItem>
      </Descriptions>
    </div>
  </BasicDrawer>
</template>
