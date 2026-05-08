import type { FormSchemaGetter } from '#/adapter/form';
import type { VbenFormSchema } from '#/adapter/form';
import type { VxeGridPropTypes } from '#/adapter/vxe-table';

export const querySchema: VbenFormSchema[] = [
  {
    component: 'Input',
    componentProps: {
      placeholder: '品牌名称（模糊）',
    },
    fieldName: 'brandName',
    label: '品牌名称',
  },
  {
    component: 'Select',
    componentProps: {
      allowClear: true,
      options: [
        { label: '启用', value: 1 },
        { label: '禁用', value: 0 },
      ],
      placeholder: '状态',
    },
    fieldName: 'status',
    label: '状态',
  },
];

export const columns: VxeGridPropTypes.Columns = [
  { field: 'id', title: 'ID', width: 100 },
  { field: 'brandName', title: '品牌名称', minWidth: 180 },
  { field: 'brandLogo', title: '品牌Logo', width: 120 },
  { field: 'sortOrder', title: '排序', width: 100 },
  { field: 'status', title: '状态', width: 120 },
  { field: 'createdAt', title: '创建时间', width: 180 },
  { field: 'updatedAt', title: '更新时间', width: 180 },
  { field: 'action', title: '操作', width: 180, fixed: 'right', slots: { default: 'action' } },
];

export const drawerSchema: FormSchemaGetter = () => [
  {
    component: 'Input',
    dependencies: { show: () => false, triggerFields: [''] },
    fieldName: 'id',
    label: 'id',
  },
  {
    component: 'Input',
    fieldName: 'brandName',
    label: '品牌名称',
    rules: 'required',
  },
  {
    component: 'ImageUpload',
    fieldName: 'brandLogo',
    label: '品牌Logo',
    componentProps: {
      id: 'brandLogo',
      maxCount: 1,
      accept: 'image/*',
      listType: 'picture-card',
      helpMessage: true,
    },
  },
  {
    component: 'Input',
    fieldName: 'brandDesc',
    label: '品牌描述',
  },
  {
    component: 'InputNumber',
    fieldName: 'sortOrder',
    label: '排序',
    defaultValue: 0,
  },
  {
    component: 'RadioGroup',
    componentProps: {
      options: [
        { label: '禁用', value: 0 },
        { label: '启用', value: 1 },
      ],
    },
    defaultValue: 1,
    fieldName: 'status',
    label: '状态',
    rules: 'required',
  },
];
