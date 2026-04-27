import type { FormSchemaGetter } from '#/adapter/form';
import type { VxeGridProps } from '#/adapter/vxe-table';

import { DictEnum } from '@vben/constants';

import { getDictOptions } from '#/utils/dict';
import { renderDict } from '#/utils/render';

export const querySchema: FormSchemaGetter = () => [
  {
    component: 'Input',
    fieldName: 'phone',
    label: '手机号',
  },
  {
    component: 'Input',
    fieldName: 'realName',
    label: '真实姓名',
  },
  {
    component: 'Input',
    fieldName: 'idCard',
    label: '身份证号',
  },
  {
    component: 'Input',
    fieldName: 'nickname',
    label: '昵称',
  },
  {
    component: 'Select',
    componentProps: {
      options: getDictOptions(DictEnum.YGM_USERS_ROLE),
    },
    fieldName: 'role',
    label: '角色',
  },
    {
    component: 'Select',
    componentProps: {
      options: getDictOptions(DictEnum.YGM_USERS_STATUS),
    },
    fieldName: 'status',
    label: '状态',
  },
];

// 需要使用i18n注意这里要改成getter形式 否则切换语言不会刷新
// export const columns: () => VxeGridProps['columns'] = () => [
export const columns: VxeGridProps['columns'] = [
  { type: 'checkbox', width: 60 },
  {
    title: '用户ID',
    field: 'id',
  },
  {
    title: '手机号',
    field: 'phone',
  },
  {
    title: '真实姓名',
    field: 'realName',
  },
  {
    title: '身份证号',
    field: 'idCard',
  },
  {
    field: 'avatar',
    title: '头像',
    slots: { default: 'avatar' },
    minWidth: 80,
  },
  {
    title: '昵称',
    field: 'nickname',
  },
  {
    title: '角色',
    field: 'role',
    slots: {
      default: ({ row }) => {
        return renderDict(row.role, DictEnum.YGM_USERS_ROLE);
      },
    },
  },
  {
    title: '状态',
    field: 'status',
    slots: {
      default: ({ row }) => {
        return renderDict(row.status, DictEnum.YGM_USERS_STATUS);
      },
    },
  },
  {
    field: 'action',
    fixed: 'right',
    slots: { default: 'action' },
    title: '操作',
    width: 180,
  },
];

export const modalSchema: FormSchemaGetter = () => [
  {
    label: '用户ID',
    fieldName: 'id',
    component: 'Input',
    dependencies: {
      show: () => false,
      triggerFields: [''],
    },
  },
  {
    label: '手机号',
    fieldName: 'phone',
    component: 'Input',
    rules: 'required',
  },
  {
    label: '真实姓名',
    fieldName: 'realName',
    component: 'Input',
    rules: 'required',
  },
  {
    label: '头像',
    fieldName: 'avatarUrl',
    component: 'Input',
  },
  {
    label: '昵称',
    fieldName: 'nickname',
    component: 'Input',
  },
  {
    component: 'Select',
    componentProps: {
      options: getDictOptions(DictEnum.YGM_USERS_ROLE),
    },
    fieldName: 'role',
    label: '角色',
  },
    {
    component: 'Select',
    componentProps: {
      options: getDictOptions(DictEnum.YGM_USERS_STATUS),
    },
    fieldName: 'status',
    label: '状态',
  },
];
