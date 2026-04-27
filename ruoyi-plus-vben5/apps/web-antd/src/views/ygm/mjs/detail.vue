<script setup lang="ts">
import type { ID } from '#/api/common';

import { computed, ref } from 'vue';

import { useVbenDrawer } from '@vben/common-ui';

import { Descriptions, Tag } from 'antdv-next';

import { ygmCleanerDetail } from '#/api/ygm/mjs';

const record = ref<any>();
const title = computed(() => `喵洁士详情`);

const [BasicDrawer, drawerApi] = useVbenDrawer({
  async onOpenChange(isOpen) {
    if (!isOpen) return;
    drawerApi.drawerLoading(true);
    try {
      const { cleanerId } = drawerApi.getData() as { cleanerId: ID };
      record.value = await ygmCleanerDetail(cleanerId);
    } finally {
      drawerApi.drawerLoading(false);
    }
  },
});
</script>

<template>
  <BasicDrawer :title="title" class="w-[820px]">
    <Descriptions bordered :column="2" size="small">
      <Descriptions.Item label="喵洁士ID">{{ record?.cleanerId }}</Descriptions.Item>
      <Descriptions.Item label="编号">{{ record?.mjsNo }}</Descriptions.Item>
      <Descriptions.Item label="用户ID">{{ record?.userId }}</Descriptions.Item>
      <Descriptions.Item label="等级">{{ record?.level }}</Descriptions.Item>
      <Descriptions.Item label="评分">{{ record?.rating }}</Descriptions.Item>
      <Descriptions.Item label="总接单">{{ record?.totalOrders }}</Descriptions.Item>
      <Descriptions.Item label="在线状态">
        <Tag v-if="record?.status === 1" color="green">接单中</Tag>
        <Tag v-else color="default">休息</Tag>
      </Descriptions.Item>
      <Descriptions.Item label="入驻进度">{{ record?.applyStatus }}</Descriptions.Item>
      <Descriptions.Item label="创建时间">{{ record?.createdAt }}</Descriptions.Item>
    </Descriptions>

    <div class="mt-4">
      <Descriptions bordered :column="2" size="small" title="关联用户摘要">
        <Descriptions.Item label="用户ID">
          {{ record?.userSummary?.userId ?? '-' }}
        </Descriptions.Item>
        <Descriptions.Item label="手机号">
          {{ record?.userSummary?.phone ?? '-' }}
        </Descriptions.Item>
        <Descriptions.Item label="昵称">
          {{ record?.userSummary?.nickname ?? '-' }}
        </Descriptions.Item>
        <Descriptions.Item label="状态">
          {{ record?.userSummary?.status ?? '-' }}
        </Descriptions.Item>
        <Descriptions.Item label="类型">
          {{ record?.userSummary?.userType ?? '-' }}
        </Descriptions.Item>
      </Descriptions>
    </div>
  </BasicDrawer>
</template>

