import type { VbenFormSchema } from '@vben/common-ui';

import type { VxeGridProps } from '#/adapter/vxe-table';
import type { YgmEvaluationVo } from '#/api/ygm/operation';

export function querySchema(): VbenFormSchema[] {
  return [
    {
      component: 'Select',
      componentProps: {
        options: [
          { label: '铲屎官评喵洁士', value: 1 },
          { label: '喵洁士评铲屎官', value: 2 },
        ],
      },
      fieldName: 'evaluatorType',
      label: '评价类型',
    },
    {
      component: 'InputNumber',
      fieldName: 'overallRatingMin',
      label: '最低评分',
    },
    {
      component: 'InputNumber',
      fieldName: 'overallRatingMax',
      label: '最高评分',
    },
    {
      component: 'Input',
      fieldName: 'orderId',
      label: '订单ID',
    },
    {
      component: 'RangePicker',
      fieldName: 'timeRange',
      label: '评价时间',
    },
  ];
}

export const columns: VxeGridProps<YgmEvaluationVo>['columns'] = [
  { field: 'id', title: 'ID', width: 80 },
  { field: 'evaluatorNickname', title: '评价人', minWidth: 120 },
  { field: 'evaluateeNickname', title: '被评价人', minWidth: 120 },
  { field: 'evaluatorType', title: '类型', width: 120, slots: { default: 'evaluatorType' } },
  { field: 'overallRating', title: '综合评分', width: 100 },
  { field: 'content', title: '评价内容', minWidth: 200 },
  { field: 'isAnonymous', title: '匿名', width: 80, slots: { default: 'isAnonymous' } },
  { field: 'createdAt', title: '评价时间', minWidth: 170 },
  {
    field: 'action',
    title: '操作',
    fixed: 'right',
    width: 100,
    slots: { default: 'action' },
  },
];
