import type { VbenFormSchema } from '@vben/common-ui';

import type { VxeGridProps } from '#/adapter/vxe-table';
import type { YgmAiScoreVo } from '#/api/ygm/operation';

export function querySchema(): VbenFormSchema[] {
  return [
    {
      component: 'Input',
      fieldName: 'userId',
      label: '评分用户ID',
    },
    {
      component: 'Input',
      fieldName: 'catId',
      label: '猫咪ID',
    },
    {
      component: 'RangePicker',
      fieldName: 'timeRange',
      label: '评分时间',
    },
  ];
}

export const columns: VxeGridProps<YgmAiScoreVo>['columns'] = [
  { field: 'id', title: 'ID', width: 80 },
  { field: 'userNickname', title: '评分人', minWidth: 120 },
  { field: 'catName', title: '猫咪', minWidth: 120 },
  { field: 'photoUrl', title: '照片', width: 100, slots: { default: 'photo' } },
  { field: 'overallScore', title: '综合分', width: 80 },
  { field: 'breedRankHint', title: '排名', minWidth: 100 },
  { field: 'createdAt', title: '评分时间', minWidth: 170 },
  {
    field: 'action',
    title: '操作',
    fixed: 'right',
    width: 100,
    slots: { default: 'action' },
  },
];
