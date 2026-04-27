import type { BaseEntity, PageQuery } from '#/api/common';

export interface UsersVO {
  /**
   * 用户ID
   */
  id: number | string;

  /**
   * 微信openid
   */
  openid: number | string;

  /**
   * 微信unionid
   */
  unionid: number | string;

  /**
   * 手机号
   */
  phone: string;

  /**
   * 真实姓名
   */
  realName: string;

  /**
   * 身份证号（加密存储）
   */
  idCard: number | string;

  /**
   * 身份证正面照
   */
  idCardFrontUrl: number | string;

  /**
   * 身份证反面照
   */
  idCardBackUrl: number | string;

  /**
   * 头像
   */
  avatarUrl: string;

  /**
   * 昵称
   */
  nickname: string;

  /**
   * 角色：1-铲屎官，2-喵洁士，3-两者皆是
   */
  role: number;

  /**
   * 状态：0-待认证，1-正常，2-冻结，3-注销
   */
  status: number;

  /**
   *
   */
  createdAt: string;

  /**
   *
   */
  updatedAt: string;

}

export interface UsersForm extends BaseEntity {
  /**
   * 用户ID
   */
  id?: number | string;

  /**
   * 微信openid
   */
  openid?: number | string;

  /**
   * 微信unionid
   */
  unionid?: number | string;

  /**
   * 手机号
   */
  phone?: string;

  /**
   * 真实姓名
   */
  realName?: string;

  /**
   * 身份证号（加密存储）
   */
  idCard?: number | string;

  /**
   * 身份证正面照
   */
  idCardFrontUrl?: number | string;

  /**
   * 身份证反面照
   */
  idCardBackUrl?: number | string;

  /**
   * 头像
   */
  avatarUrl?: string;

  /**
   * 昵称
   */
  nickname?: string;

  /**
   * 角色：1-铲屎官，2-喵洁士，3-两者皆是
   */
  role?: number;

  /**
   * 状态：0-待认证，1-正常，2-冻结，3-注销
   */
  status?: number;

  /**
   *
   */
  createdAt?: string;

  /**
   *
   */
  updatedAt?: string;

}

export interface UsersQuery extends PageQuery {
  /**
   * 微信openid
   */
  openid?: number | string;

  /**
   * 微信unionid
   */
  unionid?: number | string;

  /**
   * 手机号
   */
  phone?: string;

  /**
   * 真实姓名
   */
  realName?: string;

  /**
   * 身份证号（加密存储）
   */
  idCard?: number | string;

  /**
   * 身份证正面照
   */
  idCardFrontUrl?: number | string;

  /**
   * 身份证反面照
   */
  idCardBackUrl?: number | string;

  /**
   * 头像
   */
  avatarUrl?: string;

  /**
   * 昵称
   */
  nickname?: string;

  /**
   * 角色：1-铲屎官，2-喵洁士，3-两者皆是
   */
  role?: number;

  /**
   * 状态：0-待认证，1-正常，2-冻结，3-注销
   */
  status?: number;

  /**
   *
   */
  createdAt?: string;

  /**
   *
   */
  updatedAt?: string;

  /**
    * 日期范围参数
    */
  params?: any;
}
