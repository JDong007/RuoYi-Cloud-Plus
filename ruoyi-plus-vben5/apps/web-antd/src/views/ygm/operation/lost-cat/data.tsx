import type { VbenFormSchema } from '@vben/common-ui';

import type { VxeGridProps } from '#/adapter/vxe-table';
import type { YgmLostCatVo } from '#/api/ygm/operation';

export function querySchema(): VbenFormSchema[] {
  return [
    {
      component: 'Select',
      componentProps: {
        options: [
          { label: '寻找中', value: 0 },
          { label: '已找回', value: 1 },
          { label: '已放弃', value: 2 },
        ],
      },
      fieldName: 'status',
      label: '状态',
    },
    {
      component: 'Input',
      fieldName: 'keyword',
      label: '关键词',
    },
    {
      component: 'RangePicker',
      fieldName: 'timeRange',
      label: '发布时间',
    },
  ];
}

export const columns: VxeGridProps<YgmLostCatVo>['columns'] = [
  { field: 'id', title: 'ID', width: 80 },
  { field: 'title', title: '标题', minWidth: 200 },
  { field: 'publisherNickname', title: '发布人', minWidth: 120 },
  { field: 'status', title: '状态', width: 100, slots: { default: 'status' } },
  { field: 'rewardAmount', title: '悬赏金额', width: 100 },
  { field: 'clueCount', title: '线索数', width: 80 },
  { field: 'createdAt', title: '发布时间', minWidth: 170 },
  {
    field: 'action',
    title: '操作',
    fixed: 'right',
    width: 100,
    slots: { default: 'action' },
  },
];
