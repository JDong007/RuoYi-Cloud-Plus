package org.dromara.ygm.user.api;

import org.dromara.ygm.user.api.model.YgmUserSummary;

import java.util.List;

/**
 * 约个喵用户 RPC 服务（供 ygm 模块跨域调用）
 */
public interface RemoteYgmUserService {

    /**
     * 根据用户ID获取用户摘要
     */
    YgmUserSummary getUserSummaryById(Long userId);

    /**
     * 批量根据用户ID获取用户摘要
     */
    List<YgmUserSummary> listUserSummariesByIds(List<Long> userIds);

    /**
     * 根据手机号获取用户摘要
     */
    YgmUserSummary getUserSummaryByPhone(String phone);
}

