import type { VbenFormSchema } from '@vben/common-ui';

import type { VxeGridProps } from '#/adapter/vxe-table';
import type { YgmCleanerVO } from '#/api/ygm/mjs';

export function querySchema(): VbenFormSchema[] {
  return [
    {
      component: 'Input',
      fieldName: 'mjsNo',
      label: '喵洁士编号',
    },
    {
      component: 'Input',
      fieldName: 'userId',
      label: '用户ID',
    },
    {
      component: 'Select',
      componentProps: {
        options: [
          { label: '休息', value: 0 },
          { label: '接单中', value: 1 },
        ],
      },
      fieldName: 'status',
      label: '在线状态',
    },
    {
      component: 'Select',
      componentProps: {
        options: [
          { label: '未申请', value: 0 },
          { label: '待审核', value: 1 },
          { label: '培训中', value: 2 },
          { label: '已通过', value: 3 },
          { label: '拒绝', value: 4 },
        ],
      },
      fieldName: 'applyStatus',
      label: '入驻进度',
    },
  ];
}

export const columns: VxeGridProps<YgmCleanerVO>['columns'] = [
  { field: 'cleanerId', title: 'ID', width: 120 },
  { field: 'mjsNo', title: '喵洁士编号', minWidth: 160 },
  { field: 'userId', title: '用户ID', width: 120 },
  { field: 'level', title: '等级', width: 100 },
  { field: 'rating', title: '评分', width: 100 },
  { field: 'status', title: '在线状态', width: 110, slots: { default: 'status' } },
  { field: 'applyStatus', title: '入驻进度', width: 110 },
  { field: 'createdAt', title: '创建时间', minWidth: 170 },
  {
    field: 'action',
    title: '操作',
    fixed: 'right',
    width: 220,
    slots: { default: 'action' },
  },
];

