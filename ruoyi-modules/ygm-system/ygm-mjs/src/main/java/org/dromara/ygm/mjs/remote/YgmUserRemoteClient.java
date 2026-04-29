package org.dromara.ygm.mjs.remote;

import org.apache.dubbo.config.annotation.DubboReference;
import org.dromara.ygm.user.api.RemoteYgmUserService;
import org.dromara.ygm.user.api.model.YgmUserSummary;
import org.springframework.stereotype.Component;

import java.util.List;

@Component("mjsUserRemoteClient")
public class YgmUserRemoteClient {

    @DubboReference
    private RemoteYgmUserService remoteYgmUserService;

    public YgmUserSummary getSummaryById(Long userId) {
        return remoteYgmUserService.getUserSummaryById(userId);
    }

    public List<YgmUserSummary> listSummariesByIds(List<Long> userIds) {
        return remoteYgmUserService.listUserSummariesByIds(userIds);
    }

    public YgmUserSummary getSummaryByPhone(String phone) {
        return remoteYgmUserService.getUserSummaryByPhone(phone);
    }
}

