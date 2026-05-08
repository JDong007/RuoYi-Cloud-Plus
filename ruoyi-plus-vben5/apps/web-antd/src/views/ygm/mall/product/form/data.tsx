import type { FormSchemaGetter } from '#/adapter/form';
import type { VbenFormSchema } from '#/adapter/form';

import { addFullName, listToTree } from '@vben/utils';

import { ygmMallCategoryTree } from '#/api/ygm/mall';

export const formSchema: FormSchemaGetter = (): VbenFormSchema[] => [
  {
    component: 'Input',
    dependencies: { show: () => false, triggerFields: [''] },
    fieldName: 'id',
    label: 'id',
  },
  {
    component: 'Input',
    fieldName: 'productName',
    label: '商品名称',
    rules: 'required',
  },
  {
    component: 'ApiTreeSelect',
    fieldName: 'categoryId',
    label: '商品类目',
    rules: 'selectRequired',
    componentProps: {
      api: async () => {
        const list = await ygmMallCategoryTree().send();
        const treeData = listToTree(list, { id: 'id', pid: 'parentId' });
        addFullName(treeData, 'categoryName', ' / ');
        return treeData;
      },
      fieldNames: { label: 'categoryName', value: 'id', children: 'children' },
      showSearch: true,
      treeDefaultExpandAll: true,
      treeNodeFilterProp: 'categoryName',
      treeNodeLabelProp: 'fullName',
    },
  },
  {
    component: 'InputNumber',
    fieldName: 'salePrice',
    label: '售价',
    componentProps: {
      min: 0,
      precision: 2,
      style: { width: '100%' },
    },
  },
  {
    component: 'InputNumber',
    fieldName: 'stock',
    label: '库存',
    componentProps: {
      min: 0,
      precision: 0,
      style: { width: '100%' },
    },
  },
  {
    component: 'RadioGroup',
    fieldName: 'status',
    label: '状态',
    rules: 'required',
    defaultValue: 1,
    componentProps: {
      options: [
        { label: '下架', value: 0 },
        { label: '上架', value: 1 },
      ],
    },
  },
  {
    component: 'RichTextarea',
    fieldName: 'productDesc',
    label: '商品描述',
    componentProps: {
      height: 400,
    },
  },
];
