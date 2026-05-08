import type { VbenFormSchema } from '#/adapter/form';
import type { VxeGridPropTypes } from '#/adapter/vxe-table';

export const querySchema: VbenFormSchema[] = [
  {
    component: 'Input',
    componentProps: {
      placeholder: '订单号（模糊）',
    },
    fieldName: 'orderNo',
    label: '订单号',
  },
  {
    component: 'InputNumber',
    componentProps: {
      placeholder: '用户ID',
      style: { width: '100%' },
    },
    fieldName: 'userId',
    label: '用户ID',
  },
  {
    component: 'InputNumber',
    componentProps: {
      placeholder: '订单状态',
      style: { width: '100%' },
    },
    fieldName: 'status',
    label: '订单状态',
  },
  {
    component: 'InputNumber',
    componentProps: {
      placeholder: '支付状态',
      style: { width: '100%' },
    },
    fieldName: 'payStatus',
    label: '支付状态',
  },
];

export const columns: VxeGridPropTypes.Columns = [
  { field: 'id', title: 'ID', width: 100 },
  { field: 'orderNo', title: '订单号', minWidth: 220 },
  { field: 'userId', title: '用户ID', width: 120 },
  { field: 'orderType', title: '订单类型', width: 120 },
  { field: 'totalAmount', title: '总金额', width: 120 },
  { field: 'charityAmount', title: '公益金额', width: 120 },
  { field: 'status', title: '订单状态', width: 120 },
  { field: 'payStatus', title: '支付状态', width: 120 },
  { field: 'createdAt', title: '创建时间', width: 180 },
  { field: 'updatedAt', title: '更新时间', width: 180 },
  { field: 'action', title: '操作', width: 120, fixed: 'right', slots: { default: 'action' } },
];

