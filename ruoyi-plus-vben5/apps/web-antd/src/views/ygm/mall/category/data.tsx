import type { FormSchemaGetter } from '#/adapter/form';
import type { VbenFormSchema } from '#/adapter/form';
import type { VxeGridPropTypes } from '#/adapter/vxe-table';

export const querySchema: VbenFormSchema[] = [
  {
    component: 'Input',
    componentProps: {
      placeholder: '类目名称（模糊）',
    },
    fieldName: 'categoryName',
    label: '类目名称',
  },
];

export const columns: VxeGridPropTypes.Columns = [
  { field: 'id', title: 'ID', width: 100 },
  { field: 'categoryName', title: '类目名称', minWidth: 240, treeNode: true },
  { field: 'sortOrder', title: '排序', width: 100 },
  { field: 'createdAt', title: '创建时间', width: 180 },
  { field: 'updatedAt', title: '更新时间', width: 180 },
  { field: 'action', title: '操作', width: 200, fixed: 'right', slots: { default: 'action' } },
];

export const drawerSchema: FormSchemaGetter = () => [
  {
    component: 'Input',
    dependencies: { show: () => false, triggerFields: [''] },
    fieldName: 'id',
    label: 'id',
    componentProps: {
      id: 'id',
    },
  },
  {
    component: 'TreeSelect',
    fieldName: 'parentId',
    label: '所属类目',
    componentProps: {
      id: 'parentId',
      placeholder: '请选择所属类目（不选则为一级类目）',
      allowClear: true,
      showSearch: true,
      treeDefaultExpandAll: true,
      treeNodeFilterProp: 'categoryName',
    },
  },
  {
    component: 'Input',
    fieldName: 'categoryName',
    label: '类目名称',
    rules: 'required',
    componentProps: {
      id: 'categoryName',
    },
  },
  {
    component: 'ImageUpload',
    fieldName: 'categoryIcon',
    label: '类目图标',
    componentProps: {
      id: 'categoryIcon',
      maxCount: 1,
      accept: 'image/*',
      listType: 'picture-card',
      helpMessage: true,
    },
  },
  {
    component: 'InputNumber',
    fieldName: 'sortOrder',
    label: '显示排序',
    defaultValue: 0,
    componentProps: {
      class: 'w-full',
    },
  },
];

