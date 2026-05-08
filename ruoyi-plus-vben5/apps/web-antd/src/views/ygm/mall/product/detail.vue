<script lang="ts" setup>
import type { YgmMallProductImageVo, YgmMallProductVo } from '#/api/ygm/mall';

import { computed, ref } from 'vue';

import { useVbenDrawer } from '@vben/common-ui';

import { Descriptions, DescriptionsItem, Image } from 'antdv-next';

import { ossInfo } from '#/api/system/oss';
import { ygmMallProductDetail } from '#/api/ygm/mall';

const emit = defineEmits<{ edit: [id: number] }>();

const detail = ref<YgmMallProductVo>();
const imageList = ref<YgmMallProductImageVo[]>([]);

const [Drawer, drawerApi] = useVbenDrawer({
  async onOpenChange(isOpen) {
    if (!isOpen) {
      imageList.value = [];
      return;
    }
    const data = drawerApi.getData() as { id?: number };
    if (!data?.id) return;
    const product = await ygmMallProductDetail(data.id).send();
    detail.value = product;

    if (product?.images && product.images.length > 0) {
      const sorted = [...product.images].sort((a, b) => (a.sortOrder || 0) - (b.sortOrder || 0));
      const ossIds = sorted.map((img) => img.ossId).join(',');
      try {
        const infos = await ossInfo(ossIds).send();
        const urlMap = new Map(infos.map((info) => [info.ossId, info.url]));
        imageList.value = sorted.map((img) => ({
          ...img,
          url: urlMap.get(img.ossId) || '',
        }));
      } catch {
        imageList.value = sorted.map((img) => ({ ...img, url: '' }));
      }
    } else {
      imageList.value = [];
    }
  },
});

const drawerProps = computed(() => Drawer);

const statusText = computed(() => {
  if (detail.value?.status === 1) return '上架';
  if (detail.value?.status === 0) return '下架';
  return '-';
});

function handleEdit() {
  if (detail.value?.id) {
    drawerApi.close();
    emit('edit', detail.value.id);
  }
}

defineExpose({ drawerApi });
</script>

<template>
  <Drawer title="商品详情" v-bind="drawerProps">
    <Descriptions bordered :column="1" size="small">
      <DescriptionsItem label="ID">{{ detail?.id }}</DescriptionsItem>
      <DescriptionsItem label="类目ID">{{ detail?.categoryId }}</DescriptionsItem>
      <DescriptionsItem label="商品名称">{{ detail?.productName }}</DescriptionsItem>
      <DescriptionsItem label="售价">{{ detail?.salePrice ?? '-' }}</DescriptionsItem>
      <DescriptionsItem label="库存">{{ detail?.stock ?? '-' }}</DescriptionsItem>
      <DescriptionsItem label="销量">{{ detail?.salesCount ?? '-' }}</DescriptionsItem>
      <DescriptionsItem label="状态">{{ statusText }}</DescriptionsItem>
      <DescriptionsItem label="创建时间">{{ detail?.createdAt ?? '-' }}</DescriptionsItem>
      <DescriptionsItem label="更新时间">{{ detail?.updatedAt ?? '-' }}</DescriptionsItem>
    </Descriptions>

    <div class="mt-4">
      <div class="mb-2 font-medium">商品图片</div>
      <div v-if="imageList.length > 0" class="flex flex-wrap gap-2">
        <div v-for="(img, idx) in imageList" :key="img.ossId" class="relative">
          <Image :src="img.url" :width="80" :height="80" class="rounded border object-cover" />
          <span v-if="idx === 0" class="absolute left-0 top-0 rounded-br bg-red-500 px-1 text-xs text-white">主图</span>
        </div>
      </div>
      <div v-else class="text-black/45 dark:text-white/45">暂无图片</div>
    </div>

    <div class="mt-4">
      <div class="mb-2 font-medium">商品描述</div>
      <div v-if="detail?.productDesc" class="rounded border p-3 dark:border-gray-700" v-html="detail.productDesc"></div>
      <div v-else class="text-black/45 dark:text-white/45">暂无描述</div>
    </div>

    <div class="mt-4 text-right">
      <a-button type="primary" v-access:code="['ygm:mall:product:edit']" @click="handleEdit">编辑</a-button>
    </div>
  </Drawer>
</template>

