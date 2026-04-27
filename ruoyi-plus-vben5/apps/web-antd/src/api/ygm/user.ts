import type { ID, PageQuery, PageResult } from '#/api/common';

import { alovaInstance } from '#/utils/http';

export interface YgmUserVO {
  id: ID;
  userNo?: string;
  phone?: string;
  nickname?: string;
  userType?: string;
  status?: number;
  lastLoginTime?: string;
  createdAt?: string;
}

export interface YgmUserQuery extends PageQuery {
  phone?: string;
  status?: number;
  userType?: string;
  createdAtBegin?: string;
  createdAtEnd?: string;
}

export interface YgmUserStatusChangeBody {
  userId: ID;
  status: number;
  reason?: string;
}

enum Api {
  detail = '/ygm/user',
  list = '/ygm/user/list',
  statusChange = '/ygm/user/changeStatus',
}

export function ygmUserList(params?: YgmUserQuery) {
  return alovaInstance.get<PageResult<YgmUserVO>>(Api.list, { params });
}

export function ygmUserDetail(userId: ID) {
  return alovaInstance.get<YgmUserVO>(`${Api.detail}/${userId}`);
}

export function ygmUserChangeStatus(data: YgmUserStatusChangeBody) {
  return alovaInstance.putWithMsg<void>(Api.statusChange, data);
}

