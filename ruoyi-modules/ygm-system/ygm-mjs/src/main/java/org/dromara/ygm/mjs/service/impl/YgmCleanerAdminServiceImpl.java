package org.dromara.ygm.mjs.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import lombok.RequiredArgsConstructor;
import org.dromara.common.core.domain.R;
import org.dromara.common.core.exception.ServiceException;
import org.dromara.common.core.utils.StringUtils;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.ygm.mjs.domain.YgmCleanerProfile;
import org.dromara.ygm.mjs.domain.bo.YgmCleanerBo;
import org.dromara.ygm.mjs.domain.bo.YgmCleanerStatusBo;
import org.dromara.ygm.mjs.domain.vo.YgmCleanerVo;
import org.dromara.ygm.mjs.mapper.YgmCleanerProfileMapper;
import org.dromara.ygm.mjs.remote.YgmUserRemoteClient;
import org.dromara.ygm.mjs.service.IYgmCleanerAdminService;
import org.dromara.ygm.user.api.model.YgmUserSummary;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@RequiredArgsConstructor
@Service
public class YgmCleanerAdminServiceImpl implements IYgmCleanerAdminService {

    private final YgmCleanerProfileMapper ygmCleanerProfileMapper;
    private final YgmUserRemoteClient ygmUserRemoteClient;

    @Override
    public TableDataInfo<YgmCleanerVo> selectPage(YgmCleanerBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<YgmCleanerProfile> lqw = new LambdaQueryWrapper<>();
        if (bo != null) {
            if (StringUtils.isNotBlank(bo.getMjsNo())) {
                lqw.like(YgmCleanerProfile::getMjsNo, bo.getMjsNo());
            }
            if (bo.getApplyStatus() != null) {
                lqw.eq(YgmCleanerProfile::getApplyStatus, bo.getApplyStatus());
            }
            if (bo.getStatus() != null) {
                lqw.eq(YgmCleanerProfile::getStatus, bo.getStatus());
            }
            if (bo.getLevel() != null) {
                lqw.eq(YgmCleanerProfile::getLevel, bo.getLevel());
            }
            if (bo.getUserId() != null) {
                lqw.eq(YgmCleanerProfile::getUserId, bo.getUserId());
            }
        }
        lqw.orderByDesc(YgmCleanerProfile::getCreatedAt);

        Page<YgmCleanerProfile> page = ygmCleanerProfileMapper.selectPage(pageQuery.build(), lqw);
        Page<YgmCleanerVo> voPage = page.convert(this::toVoWithoutUser);

        // 补齐关联用户摘要
        List<YgmCleanerVo> records = voPage.getRecords();
        for (YgmCleanerVo vo : records) {
            try {
                YgmUserSummary summary = ygmUserRemoteClient.getSummaryById(vo.getUserId());
                vo.setUserSummary(summary);
            } catch (Exception ignore) {
                // 关联用户不存在/不可用时，前端按空对象处理
            }
        }

        return TableDataInfo.build(voPage);
    }

    @Override
    public YgmCleanerVo selectById(Long cleanerId) {
        if (cleanerId == null) {
            throw new ServiceException("cleanerId不能为空");
        }
        YgmCleanerProfile profile = ygmCleanerProfileMapper.selectById(cleanerId);
        if (profile == null) {
            throw new ServiceException("喵洁士不存在");
        }
        YgmCleanerVo vo = toVoWithoutUser(profile);
        try {
            vo.setUserSummary(ygmUserRemoteClient.getSummaryById(profile.getUserId()));
        } catch (Exception ignore) {
        }
        return vo;
    }

    @Override
    public R<Void> changeStatus(YgmCleanerStatusBo bo) {
        if (bo == null || bo.getCleanerId() == null) {
            return R.fail("cleanerId不能为空");
        }
        if (bo.getStatus() == null && bo.getApplyStatus() == null) {
            return R.fail("status/applyStatus至少提供一个");
        }
        YgmCleanerProfile update = new YgmCleanerProfile();
        update.setId(bo.getCleanerId());
        if (bo.getStatus() != null) {
            update.setStatus(bo.getStatus());
        }
        if (bo.getApplyStatus() != null) {
            update.setApplyStatus(bo.getApplyStatus());
        }
        int rows = ygmCleanerProfileMapper.updateById(update);
        return rows > 0 ? R.ok() : R.fail("状态更新失败");
    }

    private YgmCleanerVo toVoWithoutUser(YgmCleanerProfile p) {
        YgmCleanerVo vo = new YgmCleanerVo();
        vo.setCleanerId(p.getId());
        vo.setUserId(p.getUserId());
        vo.setMjsNo(p.getMjsNo());
        vo.setApplyStatus(p.getApplyStatus());
        vo.setStatus(p.getStatus());
        vo.setLevel(p.getLevel());
        vo.setRating(p.getRating() == null ? null : p.getRating());
        vo.setTotalOrders(p.getTotalOrders());
        vo.setCreatedAt(p.getCreatedAt());
        vo.setUserSummary(null);
        return vo;
    }
}

