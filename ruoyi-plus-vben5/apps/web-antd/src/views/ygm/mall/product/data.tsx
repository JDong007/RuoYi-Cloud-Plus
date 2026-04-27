import type { VbenFormSchema } from '#/adapter/form';
import type { VxeGridPropTypes } from '#/adapter/vxe-table';

export const querySchema: VbenFormSchema[] = [
  {
    component: 'Input',
    componentProps: {
      placeholder: '商品名称（模糊）',
    },
    fieldName: 'productName',
    label: '商品名称',
  },
  {
    component: 'InputNumber',
    componentProps: {
      placeholder: '类目ID',
      style: { width: '100%' },
    },
    fieldName: 'categoryId',
    label: '类目ID',
  },
  {
    component: 'Select',
    componentProps: {
      allowClear: true,
      options: [
        { label: '上架', value: 1 },
        { label: '下架', value: 0 },
      ],
      placeholder: '状态',
    },
    fieldName: 'status',
    label: '状态',
  },
];

export const columns: VxeGridPropTypes.Columns = [
  { field: 'id', title: 'ID', width: 100 },
  { field: 'categoryId', title: '类目ID', width: 120 },
  { field: 'productName', title: '商品名称', minWidth: 220 },
  { field: 'salePrice', title: '售价', width: 120 },
  { field: 'stock', title: '库存', width: 100 },
  { field: 'salesCount', title: '销量', width: 100 },
  { field: 'status', title: '状态', width: 120, slots: { default: 'status' } },
  { field: 'createdAt', title: '创建时间', width: 180 },
  { field: 'updatedAt', title: '更新时间', width: 180 },
  { field: 'action', title: '操作', width: 180, fixed: 'right', slots: { default: 'action' } },
];

