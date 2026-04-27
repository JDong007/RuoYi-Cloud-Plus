import type { VbenFormSchema } from '@vben/common-ui';

import type { VxeGridProps } from '#/adapter/vxe-table';
import type { YgmUserVO } from '#/api/ygm/user';

export function querySchema(): VbenFormSchema[] {
  return [
    {
      component: 'Input',
      fieldName: 'phone',
      label: '手机号',
    },
    {
      component: 'Select',
      componentProps: {
        options: [
          { label: '禁用', value: 0 },
          { label: '正常', value: 1 },
          { label: '黑名单', value: 2 },
        ],
      },
      fieldName: 'status',
      label: '状态',
    },
    {
      component: 'Select',
      componentProps: {
        options: [
          { label: '铲屎官', value: '1' },
          { label: '喵洁士', value: '2' },
          { label: '双重身份', value: '3' },
        ],
      },
      fieldName: 'userType',
      label: '用户类型',
    },
  ];
}

export const columns: VxeGridProps<YgmUserVO>['columns'] = [
  { field: 'id', title: 'ID', width: 120 },
  { field: 'userNo', title: '编号', minWidth: 160 },
  { field: 'phone', title: '手机号', minWidth: 140 },
  { field: 'nickname', title: '昵称', minWidth: 140 },
  { field: 'userType', title: '类型', width: 120 },
  { field: 'status', title: '状态', width: 120, slots: { default: 'status' } },
  { field: 'createdAt', title: '创建时间', minWidth: 170 },
  {
    field: 'action',
    title: '操作',
    fixed: 'right',
    width: 220,
    slots: { default: 'action' },
  },
];

