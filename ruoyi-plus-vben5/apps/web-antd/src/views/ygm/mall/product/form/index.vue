<script setup lang="ts">
import { computed, nextTick, onMounted, ref, watch } from 'vue';
import { useRoute, useRouter } from 'vue-router';

import { Page } from '@vben/common-ui';
import { cloneDeep } from '@vben/utils';

import { useVbenForm } from '#/adapter/form';
import {
  ygmMallProductCreate,
  ygmMallProductDetail,
  ygmMallProductUpdate,
} from '#/api/ygm/mall';

import ProductImages from './components/ProductImages.vue';
import { formSchema } from './data';

const route = useRoute();
const router = useRouter();

const id = computed(() => {
  const routeId = route.params.id;
  return routeId ? routeId : undefined;
});

const isUpdate = computed(() => !!id.value);

const submitLoading = ref(false);
const imageOssIds = ref<string[]>([]);

const [BasicForm, formApi] = useVbenForm({
  commonConfig: {
    componentProps: {
      class: 'w-full',
    },
    labelWidth: 100,
  },
  schema: formSchema(),
  showDefaultActions: false,
  wrapperClass: 'grid-cols-1',
});

// 加载详情
async function loadDetail(productId: number) {
  try {
    submitLoading.value = true;
    const detail = await ygmMallProductDetail(productId).send();
    await formApi.setValues(detail);
    if (detail.images && detail.images.length > 0) {
      // 按 sortOrder 排序
      const sorted = [...detail.images].sort((a, b) => (a.sortOrder || 0) - (b.sortOrder || 0));
      imageOssIds.value = sorted.map((img) => img.ossId);
    } else {
      imageOssIds.value = [];
    }
  } finally {
    submitLoading.value = false;
  }
}

watch(
  () => id.value,
  (val) => {
    if (val) {
      loadDetail(val);
    } else {
      formApi.resetForm();
      imageOssIds.value = [];
    }
  },
);

onMounted(() => {
  nextTick(() => {
    setTimeout(() => {
      if (id.value) {
        loadDetail(id.value);
      }
    }, 300);
  });
});

async function handleSubmit() {
  try {
    submitLoading.value = true;
    const { valid } = await formApi.validate();
    if (!valid) {
      return;
    }
    const values = cloneDeep(await formApi.getValues());
    const data = {
      ...values,
      imageOssIds: imageOssIds.value,
    };
    await (isUpdate.value ? ygmMallProductUpdate(data).send() : ygmMallProductCreate(data).send());
    window.message.success(isUpdate.value ? '更新成功' : '创建成功');
    router.push('/ygm/mall/product');
  } catch (error: any) {
    window.message.error(error?.message || '操作失败');
  } finally {
    submitLoading.value = false;
  }
}

function handleCancel() {
  router.back();
}
</script>

<template>
  <Page auto-content-height>
    <div class="grid grid-cols-1 gap-6 lg:grid-cols-3">
      <!-- 左侧表单区域 -->
      <div class="lg:col-span-2">
        <BasicForm />
      </div>
      <!-- 右侧图片区域 -->
      <div class="lg:col-span-1">
        <div class="rounded-lg bg-white p-4 shadow-sm dark:bg-gray-800">
          <div class="mb-4 text-base font-medium">商品图片</div>
          <ProductImages v-model="imageOssIds" />
        </div>
      </div>
    </div>

    <!-- 底部操作栏 -->
    <div class="mt-6 flex justify-center gap-4">
      <a-button type="primary" :loading="submitLoading" @click="handleSubmit">
        {{ isUpdate ? '保存' : '创建' }}
      </a-button>
      <a-button @click="handleCancel">取消</a-button>
    </div>
  </Page>
</template>
