<script setup lang="ts">
import type { ID } from '#/api/common';

import { computed, ref } from 'vue';

import { useAccess } from '@vben/access';
import { useVbenDrawer } from '@vben/common-ui';

import { message } from 'antdv-next';

import { Descriptions, Input, Modal, Space, Tag } from 'antdv-next';

import { ygmMomentAudit, ygmMomentDetail } from '#/api/ygm/social';

const record = ref<any>();
const rejectOpen = ref(false);
const rejectReason = ref('');
const title = computed(() => '动态详情');

const { hasAccessByCodes } = useAccess();
const canAudit = computed(() => hasAccessByCodes(['ygm:social:moment:audit']));

const [BasicDrawer, drawerApi] = useVbenDrawer({
  async onOpenChange(isOpen) {
    if (!isOpen) return;
    drawerApi.drawerLoading(true);
    try {
      const { momentId } = drawerApi.getData() as { momentId: ID };
      record.value = await ygmMomentDetail(momentId);
    } finally {
      drawerApi.drawerLoading(false);
    }
  },
});

async function doAudit(auditStatus: number, reason?: string) {
  const { momentId, onAudited } = drawerApi.getData() as {
    momentId: ID;
    onAudited?: () => void | Promise<void>;
  };
  await ygmMomentAudit({ momentId, auditStatus, reason });
  record.value = await ygmMomentDetail(momentId);
  await onAudited?.();
}

async function approve() {
  await doAudit(1);
}

function openReject() {
  rejectReason.value = '';
  rejectOpen.value = true;
}

async function confirmReject() {
  if (!rejectReason.value?.trim()) {
    message.warning('请填写驳回原因');
    return Promise.reject(new Error('validation'));
  }
  await doAudit(2, rejectReason.value.trim());
  rejectOpen.value = false;
}
</script>

<template>
  <BasicDrawer :title="title" class="w-[820px]">
    <Descriptions bordered :column="2" size="small">
      <Descriptions.Item label="动态ID">{{ record?.id }}</Descriptions.Item>
      <Descriptions.Item label="用户ID">{{ record?.userId }}</Descriptions.Item>
      <Descriptions.Item label="审核状态">
        <Tag v-if="record?.auditStatus === 1" color="green">通过</Tag>
        <Tag v-else-if="record?.auditStatus === 2" color="red">驳回</Tag>
        <Tag v-else color="orange">待审</Tag>
      </Descriptions.Item>
      <Descriptions.Item label="内容等级">{{ record?.contentLevel }}</Descriptions.Item>
      <Descriptions.Item label="点赞">{{ record?.likeCount }}</Descriptions.Item>
      <Descriptions.Item label="评论">{{ record?.commentCount }}</Descriptions.Item>
      <Descriptions.Item label="创建时间" :span="2">{{ record?.createdAt }}</Descriptions.Item>
      <Descriptions.Item label="内容" :span="2">
        <div class="whitespace-pre-wrap">{{ record?.content }}</div>
      </Descriptions.Item>
      <Descriptions.Item label="媒体" :span="2">{{ record?.mediaUrls }}</Descriptions.Item>
    </Descriptions>

    <div class="mt-4">
      <Descriptions bordered :column="2" size="small" title="发布用户摘要">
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

    <div v-if="canAudit" class="mt-4">
      <Space>
        <a-button type="primary" @click="approve">审核通过</a-button>
        <a-button danger @click="openReject">驳回</a-button>
      </Space>
    </div>

    <Modal v-model:open="rejectOpen" title="驳回原因" ok-text="确认驳回" @ok="confirmReject">
      <Input v-model:value="rejectReason" placeholder="驳回原因必填" />
    </Modal>
  </BasicDrawer>
</template>
