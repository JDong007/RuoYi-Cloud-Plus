import type { ID, PageQuery, PageResult } from '#/api/common';

import { alovaInstance } from '#/utils/http';

export interface YgmUserSummaryVO {
  userId?: ID;
  phone?: string;
  nickname?: string;
  status?: number;
  userType?: string;
}

export interface YgmAdoptionSummaryVO {
  id?: ID;
  userId?: ID;
  catName?: string;
  breed?: string;
  status?: number;
  auditStatus?: number;
  createdAt?: string;
}

export interface YgmAdoptionVO {
  id?: ID;
  userId?: ID;
  catName?: string;
  breed?: string;
  ageMonth?: number;
  gender?: number;
  healthStatus?: number;
  neuterStatus?: number;
  photos?: string;
  description?: string;
  adoptionRequirements?: string;
  rewardAmount?: number;
  status?: number;
  auditStatus?: number;
  createdAt?: string;
  updatedAt?: string;
  senderSummary?: YgmUserSummaryVO | null;
}

export interface YgmAdoptionQuery extends PageQuery {
  status?: number;
  auditStatus?: number;
  userId?: ID;
  catNameKeyword?: string;
  createdAtBegin?: string;
  createdAtEnd?: string;
}

export interface YgmAdoptionApplyVO {
  id?: ID;
  adoptionId?: ID;
  applicantUserId?: ID;
  housingType?: number;
  hasScreenWindows?: number;
  homeVisitVideo?: string;
  extraInfo?: string;
  status?: number;
  createdAt?: string;
  updatedAt?: string;
  applicantSummary?: YgmUserSummaryVO | null;
  adoptionSummary?: YgmAdoptionSummaryVO | null;
}

export interface YgmAdoptionApplyQuery extends PageQuery {
  adoptionId?: ID;
  applicantUserId?: ID;
  status?: number;
  createdAtBegin?: string;
  createdAtEnd?: string;
}

enum Api {
  listingDetail = '/ygm/adoption/listing',
  listingList = '/ygm/adoption/listing/list',
  applyDetail = '/ygm/adoption/apply',
  applyList = '/ygm/adoption/apply/list',
}

export function ygmAdoptionListingList(params?: YgmAdoptionQuery) {
  return alovaInstance.get<PageResult<YgmAdoptionVO>>(Api.listingList, { params });
}

export function ygmAdoptionListingDetail(id: ID) {
  return alovaInstance.get<YgmAdoptionVO>(`${Api.listingDetail}/${id}`);
}

export function ygmAdoptionApplyList(params?: YgmAdoptionApplyQuery) {
  return alovaInstance.get<PageResult<YgmAdoptionApplyVO>>(Api.applyList, { params });
}

export function ygmAdoptionApplyDetail(id: ID) {
  return alovaInstance.get<YgmAdoptionApplyVO>(`${Api.applyDetail}/${id}`);
}
