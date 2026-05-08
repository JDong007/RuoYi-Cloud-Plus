import { alovaInstance } from '#/utils/http';

export interface YgmMallCategoryVo {
  id: number;
  parentId?: number;
  categoryName: string;
  categoryIcon?: string;
  sortOrder?: number;
  createdAt?: string;
  updatedAt?: string;
}

export interface YgmMallProductImageVo {
  id: number;
  ossId: string;
  url?: string;
  sortOrder?: number;
  isMain?: number;
}

export interface YgmMallProductVo {
  id: number;
  categoryId: number;
  productName: string;
  productDesc?: string;
  images?: YgmMallProductImageVo[];
  merchantType?: number;
  isSubscription?: number;
  subscriptionDiscount?: string;
  isGroupBuy?: number;
  groupBuyEndAt?: string;
  salePrice?: string;
  stock?: number;
  salesCount?: number;
  status?: number;
  createdAt?: string;
  updatedAt?: string;
}

export interface YgmMallOrderItemVo {
  id: number;
  orderId: number;
  productId: number;
  skuId?: number;
  quantity: number;
  salePrice?: string;
  totalAmount?: string;
  charityAmount?: string;
}

export interface YgmMallOrderVo {
  id: number;
  userId: number;
  orderNo: string;
  orderType?: number;
  totalAmount?: string;
  charityAmount?: string;
  status?: number;
  payStatus?: number;
  createdAt?: string;
  updatedAt?: string;
  items?: YgmMallOrderItemVo[];
}

export interface TableDataInfo<T> {
  total: number;
  rows: T[];
}

export interface PageQuery {
  pageNum?: number;
  pageSize?: number;
}

export interface YgmMallCategoryQuery extends PageQuery {
  parentId?: number;
  categoryName?: string;
}

export interface YgmMallProductQuery extends PageQuery {
  categoryId?: number;
  productName?: string;
  status?: number;
}

export interface YgmMallOrderQuery extends PageQuery {
  orderNo?: string;
  userId?: number;
  status?: number;
  payStatus?: number;
}

export interface YgmMallBrandVo {
  id: number;
  brandName: string;
  brandLogo?: string;
  brandDesc?: string;
  sortOrder?: number;
  status?: number;
  createdAt?: string;
  updatedAt?: string;
}

export interface YgmMallProductStatusChangeBody {
  productId: number;
  status: number;
}

export interface YgmMallOrderStatusChangeBody {
  orderId: number;
  status: number;
}

export interface YgmMallBrandQuery extends PageQuery {
  brandName?: string;
  status?: number;
}

export function ygmMallBrandList(params: YgmMallBrandQuery) {
  return alovaInstance.Get<TableDataInfo<YgmMallBrandVo>>('/ygm/mall/brand/list', { params });
}

export function ygmMallBrandDetail(id: number) {
  return alovaInstance.Get<YgmMallBrandVo>(`/ygm/mall/brand/${id}`);
}

export function ygmMallBrandCreate(data: Omit<YgmMallBrandVo, 'createdAt' | 'id' | 'updatedAt'>) {
  return alovaInstance.Post('/ygm/mall/brand/create', data);
}

export function ygmMallBrandUpdate(data: YgmMallBrandVo) {
  return alovaInstance.Post('/ygm/mall/brand/update', data);
}

export function ygmMallBrandDelete(ids: number[]) {
  return alovaInstance.Post('/ygm/mall/brand/delete', ids);
}

export function ygmMallCategoryList(params: YgmMallCategoryQuery) {
  return alovaInstance.Get<TableDataInfo<YgmMallCategoryVo>>('/ygm/mall/category/list', { params });
}

export function ygmMallCategoryDetail(id: number) {
  return alovaInstance.Get<YgmMallCategoryVo>(`/ygm/mall/category/${id}`);
}

export function ygmMallCategoryTree(params?: { categoryName?: string }) {
  return alovaInstance.Get<YgmMallCategoryVo[]>('/ygm/mall/category/tree', { params });
}

export function ygmMallCategoryCreate(data: Omit<YgmMallCategoryVo, 'createdAt' | 'id' | 'updatedAt'>) {
  return alovaInstance.Post('/ygm/mall/category/create', data);
}

export function ygmMallCategoryUpdate(data: YgmMallCategoryVo) {
  return alovaInstance.Post('/ygm/mall/category/update', data);
}

export function ygmMallCategoryDelete(ids: number[]) {
  return alovaInstance.Post('/ygm/mall/category/delete', ids);
}

export function ygmMallProductList(params: YgmMallProductQuery) {
  return alovaInstance.Get<TableDataInfo<YgmMallProductVo>>('/ygm/mall/product/list', { params });
}

export function ygmMallProductDetail(id: number) {
  return alovaInstance.Get<YgmMallProductVo>(`/ygm/mall/product/${id}`);
}

export function ygmMallProductCreate(data: Omit<YgmMallProductVo, 'createdAt' | 'id' | 'salesCount' | 'updatedAt'>) {
  return alovaInstance.Post('/ygm/mall/product/create', data);
}

export function ygmMallProductUpdate(data: YgmMallProductVo) {
  return alovaInstance.Post('/ygm/mall/product/update', data);
}

export function ygmMallProductDelete(ids: number[]) {
  return alovaInstance.Post('/ygm/mall/product/delete', ids);
}

export function ygmMallProductBatchChangeStatus(productIds: number[], status: number) {
  return alovaInstance.Post('/ygm/mall/product/batchChangeStatus', { productIds, status });
}

export function ygmMallProductChangeStatus(data: YgmMallProductStatusChangeBody) {
  return alovaInstance.Post('/ygm/mall/product/changeStatus', data);
}

export function ygmMallOrderList(params: YgmMallOrderQuery) {
  return alovaInstance.Get<TableDataInfo<YgmMallOrderVo>>('/ygm/mall/order/list', { params });
}

export function ygmMallOrderDetail(id: number) {
  return alovaInstance.Get<YgmMallOrderVo>(`/ygm/mall/order/${id}`);
}

export function ygmMallOrderChangeStatus(data: YgmMallOrderStatusChangeBody) {
  return alovaInstance.Post('/ygm/mall/order/changeStatus', data);
}

