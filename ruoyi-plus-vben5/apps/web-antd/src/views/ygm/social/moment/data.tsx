import type { VbenFormSchema } from '@vben/common-ui';

import type { VxeGridProps } from '#/adapter/vxe-table';
import type { YgmMomentVO } from '#/api/ygm/social';

export function querySchema(): VbenFormSchema[] {
  return [
    {
      component: 'Input',
      fieldName: 'userId',
      label: '用户ID',
    },
    {
      component: 'Input',
      fieldName: 'keyword',
      label: '内容关键词',
    },
    {
      component: 'Select',
      componentProps: {
        options: [
          { label: '待审', value: 0 },
          { label: '通过', value: 1 },
          { label: '驳回', value: 2 },
        ],
      },
      fieldName: 'auditStatus',
      label: '审核状态',
    },
    {
      component: 'Select',
      componentProps: {
        options: [
          { label: '普通', value: 0 },
          { label: '敏感', value: 1 },
        ],
      },
      fieldName: 'contentLevel',
      label: '内容等级',
    },
  ];
}

export const columns: VxeGridProps<YgmMomentVO>['columns'] = [
  { field: 'id', title: 'ID', width: 100 },
  { field: 'userId', title: '用户ID', width: 110 },
  { field: 'content', title: '内容', minWidth: 220, showOverflow: true },
  { field: 'auditStatus', title: '审核', width: 100, slots: { default: 'auditStatus' } },
  { field: 'contentLevel', title: '等级', width: 80 },
  { field: 'createdAt', title: '创建时间', minWidth: 170 },
  {
    field: 'action',
    title: '操作',
    fixed: 'right',
    width: 140,
    slots: { default: 'action' },
  },
];
