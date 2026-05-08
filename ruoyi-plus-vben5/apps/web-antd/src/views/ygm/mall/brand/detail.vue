<script lang="ts" setup>
import type { YgmMallBrandVo } from '#/api/ygm/mall';

import { computed, ref } from 'vue';

import { useVbenDrawer } from '@vben/common-ui';

import { Descriptions, DescriptionsItem, Image } from 'antdv-next';

import { ygmMallBrandDetail } from '#/api/ygm/mall';
import { ossInfo } from '#/api/system/oss';

const detail = ref<YgmMallBrandVo>();
const logoUrl = ref('');

const [Drawer, drawerApi] = useVbenDrawer({
  async onOpenChange(isOpen) {
    if (!isOpen) {
      logoUrl.value = '';
      return;
    }
    const data = drawerApi.getData() as { id?: number };
    if (!data?.id) return;
    detail.value = await ygmMallBrandDetail(data.id).send();

    if (detail.value?.brandLogo) {
      const ossList = await ossInfo(detail.value.brandLogo).send();
      if (ossList && ossList.length > 0) {
        logoUrl.value = ossList[0].url;
      }
    }
  },
});

const drawerProps = computed(() => Drawer);

defineExpose({ drawerApi });
</script>

<template>
  <Drawer title="品牌详情" v-bind="drawerProps">
    <Descriptions bordered :column="1" size="small">
      <DescriptionsItem label="ID">{{ detail?.id }}</DescriptionsItem>
      <DescriptionsItem label="品牌名称">{{ detail?.brandName }}</DescriptionsItem>
      <DescriptionsItem label="品牌Logo">
        <Image v-if="logoUrl" :src="logoUrl" :width="100" />
        <span v-else>-</span>
      </DescriptionsItem>
      <DescriptionsItem label="品牌描述">{{ detail?.brandDesc ?? '-' }}</DescriptionsItem>
      <DescriptionsItem label="排序">{{ detail?.sortOrder ?? '-' }}</DescriptionsItem>
      <DescriptionsItem label="状态">{{ detail?.status ?? '-' }}</DescriptionsItem>
      <DescriptionsItem label="创建时间">{{ detail?.createdAt ?? '-' }}</DescriptionsItem>
      <DescriptionsItem label="更新时间">{{ detail?.updatedAt ?? '-' }}</DescriptionsItem>
    </Descriptions>
  </Drawer>
</template>
