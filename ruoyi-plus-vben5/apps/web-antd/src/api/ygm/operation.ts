import type { PageQuery, PageResult } from '#/api/common';

import { alovaInstance } from '#/utils/http';

// ==================== Evaluation ====================
export interface YgmEvaluationVo {
  id: number;
  orderId?: number;
  evaluatorId?: number;
  evaluatorNickname?: string;
  evaluateeId?: number;
  evaluateeNickname?: string;
  evaluatorType?: number;
  serviceQuality?: number;
  punctuality?: number;
  professionalism?: number;
  careAttitude?: number;
  videoRecord?: number;
  communication?: number;
  environment?: number;
  descriptionMatch?: number;
  friendliness?: number;
  overallRating?: string;
  content?: string;
  tags?: string;
  photos?: string;
  isAnonymous?: number;
  replyContent?: string;
  replyTime?: string;
  appealReason?: string;
  appealStatus?: number;
  orderNo?: string;
  createdAt?: string;
  updatedAt?: string;
}

export interface YgmEvaluationQuery extends PageQuery {
  evaluatorType?: number;
  overallRatingMin?: string;
  overallRatingMax?: string;
  orderId?: number;
  startTime?: string;
  endTime?: string;
}

export function ygmEvaluationList(params: YgmEvaluationQuery) {
  return alovaInstance.Get<PageResult<YgmEvaluationVo>>('/ygm/operation/evaluation/list', { params });
}

export function ygmEvaluationDetail(id: number) {
  return alovaInstance.Get<YgmEvaluationVo>(`/ygm/operation/evaluation/${id}`);
}

// ==================== LostCat ====================
export interface YgmLostCatClueVo {
  id: number;
  lostCatId?: number;
  userId?: number;
  providerNickname?: string;
  content?: string;
  photos?: string;
  rewardPaid?: number;
  status?: number;
  createdAt?: string;
}

export interface YgmLostCatVo {
  id: number;
  userId?: number;
  publisherNickname?: string;
  title?: string;
  description?: string;
  photos?: string;
  longitude?: string;
  latitude?: string;
  rewardAmount?: string;
  status?: number;
  winnerClueId?: number;
  clueCount?: number;
  clues?: YgmLostCatClueVo[];
  createdAt?: string;
  updatedAt?: string;
}

export interface YgmLostCatQuery extends PageQuery {
  status?: number;
  keyword?: string;
  startTime?: string;
  endTime?: string;
}

export function ygmLostCatList(params: YgmLostCatQuery) {
  return alovaInstance.Get<PageResult<YgmLostCatVo>>('/ygm/operation/lost-cat/list', { params });
}

export function ygmLostCatDetail(id: number) {
  return alovaInstance.Get<YgmLostCatVo>(`/ygm/operation/lost-cat/${id}`);
}

// ==================== AiScore ====================
export interface YgmAiScoreVo {
  id: number;
  userId?: number;
  userNickname?: string;
  catId?: number;
  catName?: string;
  photoUrl?: string;
  appearanceScore?: number;
  cutenessScore?: number;
  healthScore?: number;
  activityScore?: number;
  overallScore?: number;
  breedRankHint?: string;
  reportCardUrl?: string;
  compareResult?: string;
  createdAt?: string;
}

export interface YgmAiScoreQuery extends PageQuery {
  userId?: number;
  catId?: number;
  startTime?: string;
  endTime?: string;
}

export function ygmAiScoreList(params: YgmAiScoreQuery) {
  return alovaInstance.Get<PageResult<YgmAiScoreVo>>('/ygm/operation/ai-score/list', { params });
}

export function ygmAiScoreDetail(id: number) {
  return alovaInstance.Get<YgmAiScoreVo>(`/ygm/operation/ai-score/${id}`);
}

// ==================== RescueMap ====================
export interface YgmFeedingPointVo {
  id: number;
  userId?: number;
  locationName?: string;
  address?: string;
  longitude?: string;
  latitude?: string;
  serviceRadius?: number;
  photos?: string;
  catCount?: number;
  isNeutered?: number;
  urgencyLevel?: number;
  heatValue?: number;
  createdAt?: string;
  updatedAt?: string;
}

export interface YgmFeedingPointQuery extends PageQuery {
  isNeutered?: number;
  urgencyLevel?: number;
  keyword?: string;
}

export function ygmRescueList(params: YgmFeedingPointQuery) {
  return alovaInstance.Get<PageResult<YgmFeedingPointVo>>('/ygm/operation/rescue/list', { params });
}

export function ygmRescueMap(params?: Pick<YgmFeedingPointQuery, 'isNeutered' | 'urgencyLevel'>) {
  return alovaInstance.Get<YgmFeedingPointVo[]>('/ygm/operation/rescue/map', { params });
}

export function ygmRescueDetail(id: number) {
  return alovaInstance.Get<YgmFeedingPointVo>(`/ygm/operation/rescue/${id}`);
}
