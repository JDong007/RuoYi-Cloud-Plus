import type { FormSchemaGetter } from '#/adapter/form';
import type { VbenFormSchema } from '#/adapter/form';
import type { VxeGridPropTypes } from '#/adapter/vxe-table';

import type { YgmMallProductVo } from '#/api/ygm/mall';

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
  {
    field: 'images',
    title: '图片',
    width: 100,
    slots: {
      default: ({ row }: { row: YgmMallProductVo }) => {
        const count = row.images?.length ?? 0;
        return count > 0 ? `${count} 张` : '-';
      },
    },
  },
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
    component: 'InputNumber',
    fieldName: 'categoryId',
    label: '类目ID',
    rules: 'required',
  },
  {
    component: 'Input',
    fieldName: 'productName',
    label: '商品名称',
    rules: 'required',
  },
  {
    component: 'Input',
    fieldName: 'productDesc',
    label: '商品描述',
  },
  {
    component: 'Input',
    fieldName: 'mainImage',
    label: '主图URL',
  },
  {
    component: 'InputNumber',
    fieldName: 'merchantType',
    label: '商户类型',
  },
  {
    component: 'RadioGroup',
    componentProps: {
      options: [
        { label: '否', value: 0 },
        { label: '是', value: 1 },
      ],
    },
    defaultValue: 0,
    fieldName: 'isSubscription',
    label: '订阅',
  },
  {
    component: 'InputNumber',
    fieldName: 'subscriptionDiscount',
    label: '订阅折扣',
  },
  {
    component: 'RadioGroup',
    componentProps: {
      options: [
        { label: '否', value: 0 },
        { label: '是', value: 1 },
      ],
    },
    defaultValue: 0,
    fieldName: 'isGroupBuy',
    label: '团购',
  },
  {
    component: 'Input',
    fieldName: 'groupBuyEndAt',
    label: '团购截止时间',
  },
  {
    component: 'InputNumber',
    fieldName: 'salePrice',
    label: '售价',
    rules: 'required',
  },
  {
    component: 'InputNumber',
    fieldName: 'stock',
    label: '库存',
    rules: 'required',
    defaultValue: 0,
  },
  {
    component: 'RadioGroup',
    componentProps: {
      options: [
        { label: '下架', value: 0 },
        { label: '上架', value: 1 },
      ],
    },
    defaultValue: 1,
    fieldName: 'status',
    label: '状态',
    rules: 'required',
  },
];

