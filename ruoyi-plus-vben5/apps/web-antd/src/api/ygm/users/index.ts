import type { UsersForm, UsersQuery, UsersVO } from './model';

import type { ID, IDS } from '#/api/common';
import type { PageResult } from '#/api/common';

import { commonExport } from '#/api/helper';
import { alovaInstance } from '#/utils/http';

enum Api {
  root = '/ygm/users',
  usersExport = '/ygm/users/export',
  usersImport = '/ygm/users/importData',
  usersImportTemplate = '/ygm/users/importTemplate',
  usersInfo = '/ygm/users/info',
  usersList = '/ygm/users/list',
}

/**
* 查询用户基础信息列表
* @param params
* @returns 用户基础信息列表
*/
export function usersList(params?: UsersQuery) {
  return alovaInstance.get<PageResult<UsersVO>>(Api.usersList, { params });
}

/**
 * 导出用户基础信息列表
 * @param params
 * @returns 用户基础信息列表
 */
export function usersExport(params?: UsersQuery) {
  return commonExport(Api.usersExport, params ?? {});
}

/**
 * 查询用户基础信息详情
 * @param id id
 * @returns 用户基础信息详情
 */
export function usersInfo(id: ID) {
  return alovaInstance.get<UsersVO>(`${Api.usersInfo}/${id}`);
}

/**
 * 新增用户基础信息
 * @param data
 * @returns void
 */
export function usersAdd(data: UsersForm) {
  return alovaInstance.postWithMsg<void>(Api.root, data);
}

/**
 * 更新用户基础信息
 * @param data
 * @returns void
 */
export function usersUpdate(data: UsersForm) {
  return alovaInstance.putWithMsg<void>(Api.root, data);
}

/**
 * 删除用户基础信息
 * @param id id
 * @returns void
 */
export function usersRemove(id: ID | IDS) {
  return alovaInstance.deleteWithMsg<void>(`${Api.root}/${id}`);
}
