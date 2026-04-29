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
  {
    component: 'InputNumber',
    componentProps: {
      placeholder: '父类目ID',
      style: { width: '100%' },
    },
    fieldName: 'parentId',
    label: '父类目ID',
  },
];

export const columns: VxeGridPropTypes.Columns = [
  { field: 'id', title: 'ID', width: 100 },
  { field: 'parentId', title: '父类目ID', width: 120 },
  { field: 'categoryName', title: '类目名称', minWidth: 180 },
  { field: 'sortOrder', title: '排序', width: 100 },
  { field: 'createdAt', title: '创建时间', width: 180 },
  { field: 'updatedAt', title: '更新时间', width: 180 },
  { field: 'action', title: '操作', width: 120, fixed: 'right', slots: { default: 'action' } },
];

export const drawerSchema: FormSchemaGetter = () => [
  {
    component: 'Input',
    dependencies: { show: () => false, triggerFields: [''] },
    fieldName: 'id',
    label: 'id',
  },
  {
    component: 'InputNumber',
    fieldName: 'parentId',
    label: '父类目ID',
  },
  {
    component: 'Input',
    fieldName: 'categoryName',
    label: '类目名称',
    rules: 'required',
  },
  {
    component: 'Input',
    fieldName: 'categoryIcon',
    label: '类目图标',
  },
  {
    component: 'InputNumber',
    fieldName: 'sortOrder',
    label: '排序',
    defaultValue: 0,
  },
];

