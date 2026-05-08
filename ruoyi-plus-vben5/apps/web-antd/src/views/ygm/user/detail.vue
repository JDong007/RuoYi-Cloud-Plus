<script setup lang="ts">
import type { ID } from '#/api/common';

import { computed, ref } from 'vue';

import { useVbenDrawer } from '@vben/common-ui';

import { Descriptions } from 'antdv-next';

import { ygmUserDetail } from '#/api/ygm/user';

const record = ref<any>();
const title = computed(() => `用户详情`);

const [BasicDrawer, drawerApi] = useVbenDrawer({
  async onOpenChange(isOpen) {
    if (!isOpen) return;
    drawerApi.drawerLoading(true);
    try {
      const { userId } = drawerApi.getData() as { userId: ID };
      record.value = await ygmUserDetail(userId);
    } finally {
      drawerApi.drawerLoading(false);
    }
  },
});
</script>

<template>
  <BasicDrawer :title="title" class="w-[720px]">
    <Descriptions bordered :column="2" size="small">
      <Descriptions.Item label="ID">{{ record?.id }}</Descriptions.Item>
      <Descriptions.Item label="编号">{{ record?.userNo }}</Descriptions.Item>
      <Descriptions.Item label="手机号">{{ record?.phone }}</Descriptions.Item>
      <Descriptions.Item label="昵称">{{ record?.nickname }}</Descriptions.Item>
      <Descriptions.Item label="类型">{{ record?.userType }}</Descriptions.Item>
      <Descriptions.Item label="状态">{{ record?.status }}</Descriptions.Item>
      <Descriptions.Item label="最近登录">{{ record?.lastLoginTime }}</Descriptions.Item>
      <Descriptions.Item label="创建时间">{{ record?.createdAt }}</Descriptions.Item>
    </Descriptions>
  </BasicDrawer>
</template>

