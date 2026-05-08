package org.dromara.ygm.user.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import lombok.RequiredArgsConstructor;
import org.dromara.common.core.domain.R;
import org.dromara.common.core.exception.ServiceException;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.core.utils.StringUtils;
import org.dromara.ygm.user.domain.YgmUser;
import org.dromara.ygm.user.domain.bo.YgmUserBo;
import org.dromara.ygm.user.domain.bo.YgmUserStatusBo;
import org.dromara.ygm.user.domain.vo.YgmUserVo;
import org.dromara.ygm.user.mapper.YgmUserMapper;
import org.dromara.ygm.user.service.IYgmUserAdminService;
import org.springframework.stereotype.Service;

@RequiredArgsConstructor
@Service
public class YgmUserAdminServiceImpl implements IYgmUserAdminService {

    private final YgmUserMapper ygmUserMapper;

    @Override
    public TableDataInfo<YgmUserVo> selectPage(YgmUserBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<YgmUser> lqw = new LambdaQueryWrapper<>();
        if (bo != null) {
            if (StringUtils.isNotBlank(bo.getPhone())) {
                lqw.like(YgmUser::getPhone, bo.getPhone());
            }
            if (bo.getStatus() != null) {
                lqw.eq(YgmUser::getStatus, bo.getStatus());
            }
            if (StringUtils.isNotBlank(bo.getUserType())) {
                lqw.eq(YgmUser::getUserType, bo.getUserType());
            }
            if (bo.getCreatedAtBegin() != null) {
                lqw.ge(YgmUser::getCreatedAt, bo.getCreatedAtBegin());
            }
            if (bo.getCreatedAtEnd() != null) {
                lqw.le(YgmUser::getCreatedAt, bo.getCreatedAtEnd());
            }
        }
        lqw.orderByDesc(YgmUser::getCreatedAt);

        Page<YgmUser> page = ygmUserMapper.selectPage(pageQuery.build(), lqw);
        Page<YgmUserVo> voPage = (Page<YgmUserVo>) page.convert(this::toVo);
        return TableDataInfo.build(voPage);
    }

    @Override
    public YgmUserVo selectById(Long userId) {
        if (userId == null) {
            throw new ServiceException("userId不能为空");
        }
        YgmUser user = ygmUserMapper.selectById(userId);
        if (user == null) {
            throw new ServiceException("用户不存在");
        }
        return toVo(user);
    }

    @Override
    public R<Void> changeStatus(YgmUserStatusBo bo) {
        if (bo == null || bo.getUserId() == null) {
            return R.fail("userId不能为空");
        }
        if (bo.getStatus() == null) {
            return R.fail("status不能为空");
        }
        YgmUser update = new YgmUser();
        update.setId(bo.getUserId());
        update.setStatus(bo.getStatus());
        int rows = ygmUserMapper.updateById(update);
        return rows > 0 ? R.ok() : R.fail("状态更新失败");
    }

    private YgmUserVo toVo(YgmUser user) {
        YgmUserVo vo = new YgmUserVo();
        vo.setId(user.getId());
        vo.setUserNo(user.getUserNo());
        vo.setPhone(user.getPhone());
        vo.setNickname(user.getNickname());
        vo.setUserType(user.getUserType());
        vo.setStatus(user.getStatus());
        vo.setLastLoginTime(user.getLastLoginTime());
        vo.setCreatedAt(user.getCreatedAt());
        return vo;
    }
}

