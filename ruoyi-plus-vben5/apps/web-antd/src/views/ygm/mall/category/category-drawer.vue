<script setup lang="ts">
import { computed, ref } from 'vue';

import { useVbenDrawer } from '@vben/common-ui';
import { $t } from '@vben/locales';
import { addFullName, cloneDeep, listToTree } from '@vben/utils';

import { useVbenForm } from '#/adapter/form';
import {
  ygmMallCategoryCreate,
  ygmMallCategoryDetail,
  ygmMallCategoryTree,
  ygmMallCategoryUpdate,
} from '#/api/ygm/mall';
import { defaultFormValueGetter, useBeforeCloseDiff } from '#/utils/popup';

import { drawerSchema } from './data';

const emit = defineEmits<{ reload: [] }>();

const isUpdate = ref(false);
const title = computed(() => {
  return isUpdate.value ? $t('pages.common.edit') : $t('pages.common.add');
});

const [BasicForm, formApi] = useVbenForm({
  commonConfig: {
    formItemClass: 'col-span-2',
    componentProps: {
      class: 'w-full',
    },
    labelWidth: 80,
  },
  schema: drawerSchema(),
  showDefaultActions: false,
  wrapperClass: 'grid-cols-2',
});

async function getCategoryTree() {
  const list = await ygmMallCategoryTree().send();
  const treeData = listToTree(list, { id: 'id', pid: 'parentId' });
  addFullName(treeData, 'categoryName', ' / ');
  return treeData;
}

function disableNode(nodes: any[], excludeId?: number | string) {
  if (!excludeId) return;
  for (const node of nodes) {
    if (String(node.id) === String(excludeId)) {
      node.disabled = true;
    }
    if (node.children?.length) {
      disableNode(node.children, excludeId);
    }
  }
}

async function initCategorySelect(excludeId?: number | string) {
  const treeData = await getCategoryTree();
  disableNode(treeData, excludeId);
  formApi.updateSchema([
    {
      componentProps: {
        fieldNames: { label: 'categoryName', value: 'id' },
        showSearch: true,
        treeData,
        treeDefaultExpandAll: true,
        treeNodeFilterProp: 'categoryName',
        treeNodeLabelProp: 'fullName',
      },
      fieldName: 'parentId',
    },
  ]);
}

const { onBeforeClose, markInitialized, resetInitialized } = useBeforeCloseDiff(
  {
    initializedGetter: defaultFormValueGetter(formApi),
    currentGetter: defaultFormValueGetter(formApi),
  },
);

const [BasicDrawer, drawerApi] = useVbenDrawer({
  onBeforeClose,
  onClosed: handleClosed,
  onConfirm: handleConfirm,
  async onOpenChange(isOpen) {
    if (!isOpen) {
      return;
    }
    drawerApi.drawerLoading(true);
    try {

      const { id, parentId } = drawerApi.getData() as {
        id?: number | string;
        parentId?: number | string;
      };
      isUpdate.value = !!id;

      await initCategorySelect(id);

      if (isUpdate.value && id) {
        const record = await ygmMallCategoryDetail(id).send();
        if (record) {
          await formApi.setValues(record);
        }
      } else if (parentId) {
        await formApi.setFieldValue('parentId', parentId);
      }

      await markInitialized();
    } catch (error) {
      console.error('Category drawer open error:', error);
    } finally {
      drawerApi.drawerLoading(false);
    }
  },
});

async function handleConfirm() {
  try {
    drawerApi.lock(true);
    const { valid } = await formApi.validate();
    if (!valid) {
      return;
    }
    const data = cloneDeep(await formApi.getValues());
    await (isUpdate.value ? ygmMallCategoryUpdate(data) : ygmMallCategoryCreate(data)).send();
    resetInitialized();
    emit('reload');
    drawerApi.close();
  } catch (error) {
    console.error(error);
  } finally {
    drawerApi.lock(false);
  }
}

async function handleClosed() {
  await formApi.resetForm();
  resetInitialized();
}

defineExpose({ drawerApi });
</script>

<template>
  <BasicDrawer :title="title" class="w-[520px]">
    <BasicForm />
  </BasicDrawer>
</template>
