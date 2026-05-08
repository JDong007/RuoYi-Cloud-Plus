import type { RouteRecordRaw } from 'vue-router';

const routes: RouteRecordRaw[] = [
  {
    meta: {
      order: 50,
      title: '约个喵',
    },
    name: 'Ygm',
    path: '/ygm',
    redirect: '/ygm/user',
    children: [
      {
        name: 'YgmUser',
        path: '/ygm/user',
        component: () => import('#/views/ygm/user/index.vue'),
        meta: {
          title: '用户管理',
        },
      },
      {
        name: 'YgmMjs',
        path: '/ygm/mjs',
        component: () => import('#/views/ygm/mjs/index.vue'),
        meta: {
          title: '喵洁士管理',
        },
      },
      {
        name: 'YgmMall',
        path: '/ygm/mall',
        redirect: '/ygm/mall/category',
        meta: {
          title: '商城',
        },
        children: [
          {
            name: 'YgmMallCategory',
            path: '/ygm/mall/category',
            component: () => import('#/views/ygm/mall/category/index.vue'),
            meta: { title: '类目管理' },
          },
          {
            name: 'YgmMallBrand',
            path: '/ygm/mall/brand',
            component: () => import('#/views/ygm/mall/brand/index.vue'),
            meta: { title: '品牌管理' },
          },
          {
            name: 'YgmMallProduct',
            path: '/ygm/mall/product',
            component: () => import('#/views/ygm/mall/product/index.vue'),
            meta: { title: '商品管理' },
          },
          {
            name: 'YgmMallProductCreate',
            path: '/ygm/mall/product/create',
            component: () => import('#/views/ygm/mall/product/form/index.vue'),
            meta: { title: '新增商品', hideInMenu: true, activeMenu: '/ygm/mall/product' },
          },
          {
            name: 'YgmMallProductEdit',
            path: '/ygm/mall/product/edit/:id',
            component: () => import('#/views/ygm/mall/product/form/index.vue'),
            meta: { title: '编辑商品', hideInMenu: true, activeMenu: '/ygm/mall/product' },
          },
          {
            name: 'YgmMallOrder',
            path: '/ygm/mall/order',
            component: () => import('#/views/ygm/mall/order/index.vue'),
            meta: { title: '订单管理' },
          },
        ],
      },
      {
        name: 'YgmSocial',
        path: '/ygm/social',
        redirect: '/ygm/social/moment',
        meta: {
          title: '咪圈治理',
        },
        children: [
          {
            name: 'YgmSocialMoment',
            path: '/ygm/social/moment',
            component: () => import('#/views/ygm/social/moment/index.vue'),
            meta: { title: '动态治理' },
          },
        ],
      },
      {
        name: 'YgmAdoption',
        path: '/ygm/adoption',
        redirect: '/ygm/adoption/listing',
        meta: {
          title: '领养治理',
        },
        children: [
          {
            name: 'YgmAdoptionListing',
            path: '/ygm/adoption/listing',
            component: () => import('#/views/ygm/adoption/listing/index.vue'),
            meta: { title: '送养信息' },
          },
          {
            name: 'YgmAdoptionApply',
            path: '/ygm/adoption/apply',
            component: () => import('#/views/ygm/adoption/apply/index.vue'),
            meta: { title: '领养申请' },
          },
        ],
      },
      {
        name: 'YgmOperation',
        path: '/ygm/operation',
        redirect: '/ygm/operation/evaluation',
        meta: {
          title: '运营管理',
        },
        children: [
          {
            name: 'YgmOperationEvaluation',
            path: '/ygm/operation/evaluation',
            component: () => import('#/views/ygm/operation/evaluation/index.vue'),
            meta: { title: '评价管理' },
          },
          {
            name: 'YgmOperationLostCat',
            path: '/ygm/operation/lost-cat',
            component: () => import('#/views/ygm/operation/lost-cat/index.vue'),
            meta: { title: '寻猫启示管理' },
          },
          {
            name: 'YgmOperationAiScore',
            path: '/ygm/operation/ai-score',
            component: () => import('#/views/ygm/operation/ai-score/index.vue'),
            meta: { title: 'AI评分管理' },
          },
          {
            name: 'YgmOperationRescueMap',
            path: '/ygm/operation/rescue-map',
            component: () => import('#/views/ygm/operation/rescue-map/index.vue'),
            meta: { title: '救助地图' },
          },
        ],
      },
    ],
  },
];

export default routes;

