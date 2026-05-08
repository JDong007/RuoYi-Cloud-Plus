import type { VbenFormSchema } from '@vben/common-ui';

import type { VxeGridProps } from '#/adapter/vxe-table';
import type { YgmAdoptionVO } from '#/api/ygm/adoption';

export function querySchema(): VbenFormSchema[] {
  return [
    {
      component: 'Input',
      fieldName: 'userId',
      label: '送养用户ID',
    },
    {
      component: 'Input',
      fieldName: 'catNameKeyword',
      label: '猫咪名称',
    },
    {
      component: 'Select',
      componentProps: {
        options: [
          { label: '待领养', value: 1 },
          { label: '已领养', value: 2 },
          { label: '下架', value: 3 },
        ],
      },
      fieldName: 'status',
      label: '送养状态',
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
      fieldName: 'auditStatus',
      label: '审核状态',
    },
  ];
}

export const columns: VxeGridProps<YgmAdoptionVO>['columns'] = [
  { field: 'id', title: 'ID', width: 100 },
  { field: 'userId', title: '送养用户', width: 110 },
  { field: 'catName', title: '猫咪', minWidth: 140 },
  { field: 'breed', title: '品种', width: 120 },
  { field: 'status', title: '状态', width: 100, slots: { default: 'status' } },
  { field: 'auditStatus', title: '审核', width: 100, slots: { default: 'auditStatus' } },
  { field: 'createdAt', title: '创建时间', minWidth: 170 },
  {
    field: 'action',
    title: '操作',
    fixed: 'right',
    width: 120,
    slots: { default: 'action' },
  },
];
