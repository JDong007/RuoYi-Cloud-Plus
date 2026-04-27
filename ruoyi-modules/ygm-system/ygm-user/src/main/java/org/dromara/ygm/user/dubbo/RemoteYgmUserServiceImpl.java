package org.dromara.ygm.user.dubbo;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import lombok.RequiredArgsConstructor;
import org.apache.dubbo.config.annotation.DubboService;
import org.dromara.common.core.exception.ServiceException;
import org.dromara.ygm.user.api.RemoteYgmUserService;
import org.dromara.ygm.user.api.model.YgmUserSummary;
import org.dromara.ygm.user.domain.YgmUser;
import org.dromara.ygm.user.mapper.YgmUserMapper;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@RequiredArgsConstructor
@Service
@DubboService
public class RemoteYgmUserServiceImpl implements RemoteYgmUserService {

    private final YgmUserMapper ygmUserMapper;

    @Override
    public YgmUserSummary getUserSummaryById(Long userId) {
        if (userId == null) {
            throw new ServiceException("userId不能为空");
        }
        YgmUser user = ygmUserMapper.selectById(userId);
        if (user == null) {
            throw new ServiceException("关联用户不存在/不可用");
        }
        return toSummary(user);
    }

    @Override
    public List<YgmUserSummary> listUserSummariesByIds(List<Long> userIds) {
        if (userIds == null || userIds.isEmpty()) {
            return new ArrayList<>();
        }
        List<YgmUser> list = ygmUserMapper.selectList(new LambdaQueryWrapper<YgmUser>()
            .in(YgmUser::getId, userIds));
        List<YgmUserSummary> out = new ArrayList<>(list.size());
        for (YgmUser u : list) {
            out.add(toSummary(u));
        }
        return out;
    }

    @Override
    public YgmUserSummary getUserSummaryByPhone(String phone) {
        if (phone == null || phone.isBlank()) {
            throw new ServiceException("phone不能为空");
        }
        YgmUser user = ygmUserMapper.selectOne(new LambdaQueryWrapper<YgmUser>()
            .eq(YgmUser::getPhone, phone));
        if (user == null) {
            throw new ServiceException("关联用户不存在/不可用");
        }
        return toSummary(user);
    }

    private static YgmUserSummary toSummary(YgmUser user) {
        YgmUserSummary s = new YgmUserSummary();
        s.setUserId(user.getId());
        s.setPhone(user.getPhone());
        s.setNickname(user.getNickname());
        s.setStatus(user.getStatus());
        s.setUserType(user.getUserType());
        return s;
    }
}

