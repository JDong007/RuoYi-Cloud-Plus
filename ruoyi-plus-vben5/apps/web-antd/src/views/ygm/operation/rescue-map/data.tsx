import type { VbenFormSchema } from '@vben/common-ui';

import type { VxeGridProps } from '#/adapter/vxe-table';
import type { YgmFeedingPointVo } from '#/api/ygm/operation';

export function querySchema(): VbenFormSchema[] {
  return [
    {
      component: 'Select',
      componentProps: {
        options: [
          { label: '已绝育', value: 1 },
          { label: '未绝育', value: 0 },
        ],
      },
      fieldName: 'isNeutered',
      label: '绝育状态',
    },
    {
      component: 'Select',
      componentProps: {
        options: [
          { label: '一般', value: 1 },
          { label: '较急', value: 2 },
          { label: '紧急', value: 3 },
        ],
      },
      fieldName: 'urgencyLevel',
      label: '紧急程度',
    },
    {
      component: 'Input',
      fieldName: 'keyword',
      label: '关键词',
    },
  ];
}

export const columns: VxeGridProps<YgmFeedingPointVo>['columns'] = [
  { field: 'id', title: 'ID', width: 80 },
  { field: 'locationName', title: '位置名称', minWidth: 150 },
  { field: 'address', title: '详细地址', minWidth: 200 },
  { field: 'catCount', title: '猫咪数量', width: 90 },
  { field: 'isNeutered', title: '绝育状态', width: 100, slots: { default: 'isNeutered' } },
  { field: 'urgencyLevel', title: '紧急程度', width: 100, slots: { default: 'urgencyLevel' } },
  { field: 'heatValue', title: '热度', width: 80 },
  { field: 'createdAt', title: '创建时间', minWidth: 170 },
  {
    field: 'action',
    title: '操作',
    fixed: 'right',
    width: 100,
    slots: { default: 'action' },
  },
];
