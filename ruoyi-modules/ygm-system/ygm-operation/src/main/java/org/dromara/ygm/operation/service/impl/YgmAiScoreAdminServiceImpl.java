package org.dromara.ygm.operation.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.ygm.operation.domain.YgmAiScore;
import org.dromara.ygm.operation.domain.bo.YgmAiScoreBo;
import org.dromara.ygm.operation.domain.vo.YgmAiScoreVo;
import org.dromara.ygm.operation.mapper.YgmAiScoreMapper;
import org.dromara.ygm.operation.remote.YgmUserRemoteClient;
import org.dromara.ygm.operation.service.IYgmAiScoreAdminService;
import org.dromara.ygm.user.api.model.YgmUserSummary;
import org.springframework.stereotype.Service;

@Service
public class YgmAiScoreAdminServiceImpl implements IYgmAiScoreAdminService {

    private final YgmAiScoreMapper aiScoreMapper;
    private final YgmUserRemoteClient userRemoteClient;

    public YgmAiScoreAdminServiceImpl(YgmAiScoreMapper aiScoreMapper, YgmUserRemoteClient userRemoteClient) {
        this.aiScoreMapper = aiScoreMapper;
        this.userRemoteClient = userRemoteClient;
    }

    @Override
    public TableDataInfo<YgmAiScoreVo> queryPageList(YgmAiScoreBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<YgmAiScore> lqw = new LambdaQueryWrapper<>();
        if (bo != null) {
            lqw.eq(bo.getUserId() != null, YgmAiScore::getUserId, bo.getUserId());
            lqw.eq(bo.getCatId() != null, YgmAiScore::getCatId, bo.getCatId());
            lqw.ge(bo.getStartTime() != null, YgmAiScore::getCreatedAt, bo.getStartTime());
            lqw.le(bo.getEndTime() != null, YgmAiScore::getCreatedAt, bo.getEndTime());
        }
        lqw.orderByDesc(YgmAiScore::getCreatedAt);

        IPage<YgmAiScore> page = aiScoreMapper.selectPage(pageQuery.build(), lqw);
        return TableDataInfo.build(page.convert(this::toVo));
    }

    @Override
    public YgmAiScoreVo queryById(Long id) {
        YgmAiScore entity = aiScoreMapper.selectById(id);
        if (entity == null) {
            return null;
        }
        return toVo(entity);
    }

    private YgmAiScoreVo toVo(YgmAiScore entity) {
        if (entity == null) {
            return null;
        }
        YgmAiScoreVo vo = new YgmAiScoreVo();
        vo.setId(entity.getId());
        vo.setUserId(entity.getUserId());
        vo.setCatId(entity.getCatId());
        vo.setPhotoUrl(entity.getPhotoUrl());
        vo.setAppearanceScore(entity.getAppearanceScore());
        vo.setCutenessScore(entity.getCutenessScore());
        vo.setHealthScore(entity.getHealthScore());
        vo.setActivityScore(entity.getActivityScore());
        vo.setOverallScore(entity.getOverallScore());
        vo.setBreedRankHint(entity.getBreedRankHint());
        vo.setReportCardUrl(entity.getReportCardUrl());
        vo.setCompareResult(entity.getCompareResult());
        vo.setCreatedAt(entity.getCreatedAt());

        // Fill user nickname
        if (entity.getUserId() != null) {
            YgmUserSummary summary = userRemoteClient.getSummaryById(entity.getUserId());
            if (summary != null) {
                vo.setUserNickname(summary.getNickname());
            }
        }

        return vo;
    }
}
