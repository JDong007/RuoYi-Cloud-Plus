<script setup lang="ts">
import type { ID } from '#/api/common';

import { computed, ref } from 'vue';

import { useVbenDrawer } from '@vben/common-ui';

import { Descriptions, DescriptionsItem, Tag } from 'antdv-next';

import { ygmAdoptionApplyDetail } from '#/api/ygm/adoption';

const record = ref<any>();
const title = computed(() => '领养申请详情');

const [BasicDrawer, drawerApi] = useVbenDrawer({
  async onOpenChange(isOpen) {
    if (!isOpen) return;
    drawerApi.drawerLoading(true);
    try {
      const { applyId } = drawerApi.getData() as { applyId: ID };
      record.value = await ygmAdoptionApplyDetail(applyId);
    } finally {
      drawerApi.drawerLoading(false);
    }
  },
});
</script>

<template>
  <BasicDrawer :title="title" class="w-[900px]">
    <Descriptions bordered :column="2" size="small" title="申请信息">
      <DescriptionsItem label="申请ID">{{ record?.id }}</DescriptionsItem>
      <DescriptionsItem label="送养ID">{{ record?.adoptionId }}</DescriptionsItem>
      <DescriptionsItem label="申请人用户ID">{{ record?.applicantUserId }}</DescriptionsItem>
      <DescriptionsItem label="住宅类型">{{ record?.housingType }}</DescriptionsItem>
      <DescriptionsItem label="纱窗">
        <Tag v-if="record?.hasScreenWindows === 1" color="green">有</Tag>
        <Tag v-else color="default">无/未知</Tag>
      </DescriptionsItem>
      <DescriptionsItem label="家访视频">{{ record?.homeVisitVideo }}</DescriptionsItem>
      <DescriptionsItem label="状态">
        <Tag v-if="record?.status === 1" color="green">通过</Tag>
        <Tag v-else-if="record?.status === 2" color="red">拒绝</Tag>
        <Tag v-else color="orange">待审</Tag>
      </DescriptionsItem>
      <DescriptionsItem label="创建时间">{{ record?.createdAt }}</DescriptionsItem>
      <DescriptionsItem label="更新时间">{{ record?.updatedAt }}</DescriptionsItem>
      <DescriptionsItem label="扩展(JSON)" :span="2">{{ record?.extraInfo }}</DescriptionsItem>
    </Descriptions>

    <div class="mt-4">
      <Descriptions bordered :column="2" size="small" title="关联送养摘要">
        <DescriptionsItem label="送养ID">
          {{ record?.adoptionSummary?.id ?? '-' }}
        </DescriptionsItem>
        <DescriptionsItem label="送养用户">
          {{ record?.adoptionSummary?.userId ?? '-' }}
        </DescriptionsItem>
        <DescriptionsItem label="猫咪名">
          {{ record?.adoptionSummary?.catName ?? '-' }}
        </DescriptionsItem>
        <DescriptionsItem label="品种">
          {{ record?.adoptionSummary?.breed ?? '-' }}
        </DescriptionsItem>
        <DescriptionsItem label="送养状态">
          {{ record?.adoptionSummary?.status ?? '-' }}
        </DescriptionsItem>
        <DescriptionsItem label="审核">
          {{ record?.adoptionSummary?.auditStatus ?? '-' }}
        </DescriptionsItem>
      </Descriptions>
    </div>

    <div class="mt-4">
      <Descriptions bordered :column="2" size="small" title="申请人摘要">
        <DescriptionsItem label="用户ID">
          {{ record?.applicantSummary?.userId ?? '-' }}
        </DescriptionsItem>
        <DescriptionsItem label="手机号">
          {{ record?.applicantSummary?.phone ?? '-' }}
        </DescriptionsItem>
        <DescriptionsItem label="昵称">
          {{ record?.applicantSummary?.nickname ?? '-' }}
        </DescriptionsItem>
        <DescriptionsItem label="状态">
          {{ record?.applicantSummary?.status ?? '-' }}
        </DescriptionsItem>
        <DescriptionsItem label="类型">
          {{ record?.applicantSummary?.userType ?? '-' }}
        </DescriptionsItem>
      </Descriptions>
    </div>
  </BasicDrawer>
</template>
