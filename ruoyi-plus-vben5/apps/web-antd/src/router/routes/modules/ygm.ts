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
            name: 'YgmMallProduct',
            path: '/ygm/mall/product',
            component: () => import('#/views/ygm/mall/product/index.vue'),
            meta: { title: '商品管理' },
          },
          {
            name: 'YgmMallOrder',
            path: '/ygm/mall/order',
            component: () => import('#/views/ygm/mall/order/index.vue'),
            meta: { title: '订单管理' },
          },
        ],
        meta: {
          title: '商城',
        },
      },
      {
        name: 'YgmSocial',
        path: '/ygm/social',
        component: () => import('#/views/ygm/social/index.vue'),
        meta: {
          title: '咪圈治理',
        },
      },
      {
        name: 'YgmAdoption',
        path: '/ygm/adoption',
        component: () => import('#/views/ygm/adoption/index.vue'),
        meta: {
          title: '领养治理',
        },
      },
    ],
  },
];

export default routes;

