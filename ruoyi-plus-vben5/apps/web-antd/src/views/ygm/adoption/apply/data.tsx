import type { VbenFormSchema } from '@vben/common-ui';

import type { VxeGridProps } from '#/adapter/vxe-table';
import type { YgmAdoptionApplyVO } from '#/api/ygm/adoption';

export function querySchema(): VbenFormSchema[] {
  return [
    {
      component: 'Input',
      fieldName: 'adoptionId',
      label: '送养ID',
    },
    {
      component: 'Input',
      fieldName: 'applicantUserId',
      label: '申请人用户ID',
    },
    {
      component: 'Select',
      componentProps: {
        options: [
          { label: '待审', value: 0 },
          { label: '通过', value: 1 },
          { label: '拒绝', value: 2 },
        ],
      },
      fieldName: 'status',
      label: '申请状态',
    },
  ];
}

export const columns: VxeGridProps<YgmAdoptionApplyVO>['columns'] = [
  { field: 'id', title: '申请ID', width: 110 },
  { field: 'adoptionId', title: '送养ID', width: 110 },
  { field: 'applicantUserId', title: '申请人', width: 120 },
  { field: 'housingType', title: '住宅类型', width: 100 },
  { field: 'hasScreenWindows', title: '纱窗', width: 80 },
  { field: 'status', title: '状态', width: 100, slots: { default: 'status' } },
  { field: 'createdAt', title: '创建时间', minWidth: 170 },
  {
    field: 'action',
    title: '操作',
    fixed: 'right',
    width: 120,
    slots: { default: 'action' },
  },
];
