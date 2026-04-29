import type { ID, PageQuery, PageResult } from '#/api/common';

import { alovaInstance } from '#/utils/http';

export interface YgmUserSummaryVO {
  userId?: ID;
  phone?: string;
  nickname?: string;
  status?: number;
  userType?: string;
}

export interface YgmMomentVO {
  id?: ID;
  userId?: ID;
  content?: string;
  contentType?: number;
  mediaUrls?: string;
  topicId?: ID;
  catId?: ID;
  auditStatus?: number;
  contentLevel?: number;
  likeCount?: number;
  commentCount?: number;
  collectCount?: number;
  viewCount?: number;
  createdAt?: string;
  updatedAt?: string;
  userSummary?: YgmUserSummaryVO | null;
}

export interface YgmMomentQuery extends PageQuery {
  auditStatus?: number;
  contentLevel?: number;
  userId?: ID;
  keyword?: string;
  createdAtBegin?: string;
  createdAtEnd?: string;
}

export interface YgmMomentAuditBody {
  momentId: ID;
  auditStatus: number;
  reason?: string;
}

enum Api {
  detail = '/ygm/social/moment',
  list = '/ygm/social/moment/list',
  audit = '/ygm/social/moment/audit',
}

export function ygmMomentList(params?: YgmMomentQuery) {
  return alovaInstance.get<PageResult<YgmMomentVO>>(Api.list, { params });
}

export function ygmMomentDetail(momentId: ID) {
  return alovaInstance.get<YgmMomentVO>(`${Api.detail}/${momentId}`);
}

export function ygmMomentAudit(data: YgmMomentAuditBody) {
  return alovaInstance.postWithMsg<void>(Api.audit, data);
}
