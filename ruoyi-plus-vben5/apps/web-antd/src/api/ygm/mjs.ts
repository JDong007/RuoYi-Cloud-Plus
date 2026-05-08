import type { ID, PageQuery, PageResult } from '#/api/common';

import { alovaInstance } from '#/utils/http';

export interface YgmUserSummaryVO {
  userId?: ID;
  phone?: string;
  nickname?: string;
  status?: number;
  userType?: string;
}

export interface YgmCleanerVO {
  cleanerId: ID;
  userId?: ID;
  mjsNo?: string;
  applyStatus?: number;
  status?: number;
  level?: number;
  rating?: number;
  totalOrders?: number;
  createdAt?: string;
  userSummary?: YgmUserSummaryVO | null;
}

export interface YgmCleanerQuery extends PageQuery {
  cleanerId?: ID;
  mjsNo?: string;
  applyStatus?: number;
  status?: number;
  level?: number;
  userId?: ID;
  phone?: string;
}

export interface YgmCleanerStatusChangeBody {
  cleanerId: ID;
  status?: number;
  applyStatus?: number;
  reason?: string;
}

enum Api {
  detail = '/ygm/mjs',
  list = '/ygm/mjs/list',
  statusChange = '/ygm/mjs/changeStatus',
}

export function ygmCleanerList(params?: YgmCleanerQuery) {
  return alovaInstance.get<PageResult<YgmCleanerVO>>(Api.list, { params });
}

export function ygmCleanerDetail(cleanerId: ID) {
  return alovaInstance.get<YgmCleanerVO>(`${Api.detail}/${cleanerId}`);
}

export function ygmCleanerChangeStatus(data: YgmCleanerStatusChangeBody) {
  return alovaInstance.putWithMsg<void>(Api.statusChange, data);
}

