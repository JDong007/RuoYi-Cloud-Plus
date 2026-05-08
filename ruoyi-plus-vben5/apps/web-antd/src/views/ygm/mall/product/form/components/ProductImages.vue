<script setup lang="ts">
import type { UploadFile, UploadProps } from 'antdv-next';

import { computed, nextTick, onMounted, onUnmounted, ref, watch } from 'vue';

import { PlusOutlined } from '@antdv-next/icons';
import { Image, Upload } from 'antdv-next';
import Sortable from 'sortablejs';

import { uploadApi } from '#/api';
import { ossInfo } from '#/api/system/oss';

interface Props {
  modelValue?: string[];
}

const props = withDefaults(defineProps<Props>(), {
  modelValue: () => [],
});

const emit = defineEmits<{
  'update:modelValue': [value: string[]];
}>();

const MAX_COUNT = 9;
const MAX_SIZE = 3;
let dragAbortController: AbortController | null = null;

const fileList = ref<UploadFile[]>([]);
const previewVisible = ref(false);
const previewImage = ref('');
const sortableContainerRef = ref<HTMLDivElement>();

// 加载已有图片
watch(
  () => props.modelValue,
  async (val) => {
    if (!val || val.length === 0) {
      fileList.value = [];
      return;
    }
    const currentIds = fileList.value.map((f) => f.uid);
    const needLoad = val.filter((id) => !currentIds.includes(id));
    if (needLoad.length === 0) return;

    const infos = await ossInfo(needLoad).send();
    const newFiles: UploadFile[] = infos.map((info) => ({
      uid: info.ossId,
      name: info.originalName || info.fileName || info.ossId,
      fileName: info.originalName || info.fileName || info.ossId,
      url: info.url,
      thumbUrl: info.url,
      status: 'done',
    }));
    const map = new Map<string, UploadFile>();
    for (const f of fileList.value) map.set(f.uid, f);
    for (const f of newFiles) map.set(f.uid, f);
    fileList.value = val.map((id) => map.get(id)!).filter(Boolean);
  },
  { immediate: true },
);

function initDragSort() {
  const container = sortableContainerRef.value;
  if (!container) return;

  const listEl =
    container.querySelector('.ant-upload-list') ||
    container.querySelector('.ant-upload-list-picture-card');
  if (!listEl) return;

  if (dragAbortController) {
    dragAbortController.abort();
    dragAbortController = null;
  }

  const items = listEl.querySelectorAll<HTMLElement>('.ant-upload-list-item');
  if (items.length === 0) return;

  dragAbortController = new AbortController();
  const { signal } = dragAbortController;

  items.forEach((item, index) => {
    item.draggable = true;

    item.addEventListener(
      'dragstart',
      (e) => {
        const event = e as DragEvent;
        event.dataTransfer!.effectAllowed = 'move';
        event.dataTransfer!.setData('text/plain', String(index));
        item.classList.add('is-dragging');
      },
      { signal },
    );

    item.addEventListener(
      'dragend',
      () => {
        item.classList.remove('is-dragging');
        listEl
          .querySelectorAll<HTMLElement>('.is-drag-over')
          .forEach((el) => el.classList.remove('is-drag-over'));
      },
      { signal },
    );
  });

  listEl.addEventListener(
    'dragover',
    (e) => {
      e.preventDefault();
      const event = e as DragEvent;
      event.dataTransfer!.dropEffect = 'move';
      listEl
        .querySelectorAll<HTMLElement>('.is-drag-over')
        .forEach((el) => el.classList.remove('is-drag-over'));
      const target = (e.target as HTMLElement).closest(
        '.ant-upload-list-item',
      ) as HTMLElement | null;
      if (target) target.classList.add('is-drag-over');
    },
    { signal },
  );

  listEl.addEventListener(
    'dragleave',
    (e) => {
      const target = (e.target as HTMLElement).closest(
        '.ant-upload-list-item',
      ) as HTMLElement | null;
      if (target) target.classList.remove('is-drag-over');
    },
    { signal },
  );

  listEl.addEventListener(
    'drop',
    (e) => {
      e.preventDefault();
      listEl
        .querySelectorAll<HTMLElement>('.is-drag-over')
        .forEach((el) => el.classList.remove('is-drag-over'));

      const event = e as DragEvent;
      const fromIndex = Number(event.dataTransfer!.getData('text/plain'));

      const target = (e.target as HTMLElement).closest(
        '.ant-upload-list-item',
      ) as HTMLElement | null;
      if (!target) return;

      const currentItems = Array.from(
        listEl.querySelectorAll<HTMLElement>('.ant-upload-list-item'),
      );
      const toIndex = currentItems.indexOf(target);

      if (
        fromIndex === toIndex ||
        fromIndex < 0 ||
        toIndex < 0 ||
        fromIndex >= fileList.value.length
      )
        return;

      const moved = [...fileList.value];
      const [item] = moved.splice(fromIndex, 1);
      moved.splice(toIndex, 0, item);
      fileList.value = moved;
      emitUpdate();

      nextTick(() => {
        updateMainImageBadge();
        initDragSort();
      });
    },
    { signal },
  );
}

function updateMainImageBadge() {
  const container = sortableContainerRef.value;
  if (!container) return;
  const items = container.querySelectorAll<HTMLElement>(
    '.ant-upload-list-picture-card .ant-upload-list-item',
  );
  items.forEach((item, idx) => {
    item.classList.toggle('is-main-image', idx === 0);
  });
}

// DOM 挂载后延迟初始化，等 antdv 动画完成
onMounted(() => {
  nextTick(() => {
    setTimeout(() => {
      initDragSort();
      updateMainImageBadge();
    }, 500);
  });
});

onUnmounted(() => {
  if (dragAbortController) {
    dragAbortController.abort();
    dragAbortController = null;
  }
});

// fileList 变化时（上传/删除/拖拽排序后）刷新主图标记，并重新初始化拖拽
watch(
  () => fileList.value,
  () => {
    nextTick(() => {
      setTimeout(() => {
        initDragSort();
        updateMainImageBadge();
      }, 400);
    });
  },
  { deep: true },
);

function emitUpdate() {
  const ids = fileList.value.map((f) => f.uid);
  emit('update:modelValue', ids);
}

function getImageSize(file: File): Promise<{ width: number; height: number }> {
  return new Promise((resolve, reject) => {
    const img = document.createElement('img');
    img.onload = () => {
      resolve({ width: img.naturalWidth, height: img.naturalHeight });
    };
    img.onerror = () => reject(new Error('Failed to load image'));
    img.src = URL.createObjectURL(file);
  });
}

const beforeUpload: UploadProps['beforeUpload'] = async (file) => {
  const isLtMax = file.size / 1024 / 1024 < MAX_SIZE;
  if (!isLtMax) {
    window.message.error(`图片大小不能超过 ${MAX_SIZE}MB`);
    return Upload.LIST_IGNORE;
  }

  try {
    const { width, height } = await getImageSize(file);
    if (width <= 480 || height <= 480) {
      window.message.error('图片尺寸必须大于 480x480');
      return Upload.LIST_IGNORE;
    }
    const ratio = width / height;
    const isSquare = ratio >= 0.95 && ratio <= 1.05;
    const isThreeFour = ratio >= 0.7 && ratio <= 0.8;
    if (!isSquare && !isThreeFour) {
      window.message.error('图片宽高比必须为 1:1 或 3:4');
      return Upload.LIST_IGNORE;
    }
  } catch {
    window.message.error('图片读取失败');
    return Upload.LIST_IGNORE;
  }

  return true;
};

const customRequest: UploadProps['customRequest'] = async (info) => {
  try {
    const apiInstance = uploadApi(info.file as File);
    apiInstance.onUpload((e) => {
      const percent = Math.trunc((e.loaded / e.total!) * 100);
      info.onProgress!({ percent });
    });
    const res = await apiInstance;
    info.onSuccess!(res);
    window.message.success('上传成功');
  } catch (error: any) {
    window.message.error(error?.message || '上传失败');
    info.onError!(error);
  }
};

function handleChange(info: { file: UploadFile; fileList: UploadFile[] }) {
  const { file } = info;
  if (file.status === 'done' && file.response) {
    const { ossId, url } = file.response as { ossId: string; url: string };
    file.uid = ossId;
    file.url = url;
    file.thumbUrl = url;
    emitUpdate();
  } else if (file.status === 'removed') {
    emitUpdate();
  } else if (file.status === 'error') {
    fileList.value = fileList.value.filter((f) => f.uid !== file.uid);
    emitUpdate();
  }
}

function handlePreview(file: UploadFile) {
  previewImage.value = file.url || file.thumbUrl || '';
  previewVisible.value = true;
}

function handleRemove(file: UploadFile) {
  const next = fileList.value.filter((f) => f.uid !== file.uid);
  if (next.length !== fileList.value.length) {
    fileList.value = next;
    emitUpdate();
  }
  return true;
}

function handleOpenChange(open: boolean) {
  previewVisible.value = open;
}

function handleAfterOpenChange(open: boolean) {
  if (!open) {
    previewVisible.value = false;
    previewImage.value = '';
  }
}

const uploadedCount = computed(() => fileList.value.length);
</script>

<template>
  <div ref="sortableContainerRef">
    <Upload
      v-model:file-list="fileList"
      list-type="picture-card"
      accept=".jpg,.jpeg,.png,.webp"
      :max-count="MAX_COUNT"
      :multiple="true"
      :before-upload="beforeUpload"
      :custom-request="customRequest"
      @change="handleChange"
      @preview="handlePreview"
      @remove="handleRemove"
    >
      <div v-if="fileList.length < MAX_COUNT">
        <PlusOutlined />
        <div class="mt-[8px]">上传</div>
      </div>
    </Upload>
    <div class="mt-2 text-sm text-black/45 dark:text-white/45">
      已上传 {{ uploadedCount }}/{{ MAX_COUNT }} 张
    </div>
    <div class="mt-1 text-sm text-black/45 dark:text-white/45">
      支持 jpg/png/webp，单张 &lt; {{ MAX_SIZE }}MB，尺寸 &gt; 480x480，比例 1:1 或 3:4
    </div>

    <Image
      v-if="previewImage"
      :styles="{ root: { display: 'none' } }"
      :src="previewImage"
      :preview="{
        open: previewVisible,
        onOpenChange: handleOpenChange,
        afterOpenChange: handleAfterOpenChange,
      }"
    />
  </div>
</template>

<style lang="scss" scoped>
:deep(.ant-upload-list-picture-card .ant-upload-list-item) {
  position: relative;
  cursor: grab;
}

:deep(.ant-upload-list-picture-card .ant-upload-list-item.is-main-image)::after {
  content: '主图';
  position: absolute;
  top: 0;
  left: 0;
  background: #ff4d4f;
  color: #fff;
  font-size: 12px;
  padding: 2px 6px;
  border-bottom-right-radius: 4px;
  z-index: 1;
  pointer-events: none;
}

:deep(.ant-upload-list-picture-card .ant-upload-list-item.is-dragging) {
  opacity: 0.4;
}

:deep(.ant-upload-list-picture-card .ant-upload-list-item.is-drag-over) {
  border: 2px dashed #1890ff !important;
}

/* 禁止浏览器默认的图片拖拽行为，避免干扰列表项拖拽 */
:deep(.ant-upload-list-picture-card .ant-upload-list-item img) {
  -webkit-user-drag: none;
  user-drag: none;
  pointer-events: none;
}
</style>
