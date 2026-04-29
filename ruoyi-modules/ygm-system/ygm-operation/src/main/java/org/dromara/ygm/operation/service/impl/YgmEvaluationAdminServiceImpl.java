package org.dromara.ygm.operation.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import org.dromara.common.core.utils.StringUtils;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.ygm.operation.domain.YgmEvaluation;
import org.dromara.ygm.operation.domain.bo.YgmEvaluationBo;
import org.dromara.ygm.operation.domain.vo.YgmEvaluationVo;
import org.dromara.ygm.operation.mapper.YgmEvaluationMapper;
import org.dromara.ygm.operation.remote.YgmUserRemoteClient;
import org.dromara.ygm.operation.service.IYgmEvaluationAdminService;
import org.dromara.ygm.user.api.model.YgmUserSummary;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class YgmEvaluationAdminServiceImpl implements IYgmEvaluationAdminService {

    private final YgmEvaluationMapper evaluationMapper;
    private final YgmUserRemoteClient userRemoteClient;

    public YgmEvaluationAdminServiceImpl(YgmEvaluationMapper evaluationMapper, YgmUserRemoteClient userRemoteClient) {
        this.evaluationMapper = evaluationMapper;
        this.userRemoteClient = userRemoteClient;
    }

    @Override
    public TableDataInfo<YgmEvaluationVo> queryPageList(YgmEvaluationBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<YgmEvaluation> lqw = new LambdaQueryWrapper<>();
        if (bo != null) {
            lqw.eq(bo.getEvaluatorType() != null, YgmEvaluation::getEvaluatorType, bo.getEvaluatorType());
            lqw.ge(bo.getOverallRatingMin() != null, YgmEvaluation::getOverallRating, bo.getOverallRatingMin());
            lqw.le(bo.getOverallRatingMax() != null, YgmEvaluation::getOverallRating, bo.getOverallRatingMax());
            lqw.eq(bo.getOrderId() != null, YgmEvaluation::getOrderId, bo.getOrderId());
            lqw.ge(bo.getStartTime() != null, YgmEvaluation::getCreatedAt, bo.getStartTime());
            lqw.le(bo.getEndTime() != null, YgmEvaluation::getCreatedAt, bo.getEndTime());
        }
        lqw.isNull(YgmEvaluation::getDeletedAt);
        lqw.orderByDesc(YgmEvaluation::getCreatedAt);

        IPage<YgmEvaluation> page = evaluationMapper.selectPage(pageQuery.build(), lqw);
        return TableDataInfo.build(page.convert(this::toVo));
    }

    @Override
    public YgmEvaluationVo queryById(Long id) {
        YgmEvaluation entity = evaluationMapper.selectById(id);
        if (entity == null || entity.getDeletedAt() != null) {
            return null;
        }
        return toVo(entity);
    }

    private YgmEvaluationVo toVo(YgmEvaluation entity) {
        if (entity == null) {
            return null;
        }
        YgmEvaluationVo vo = new YgmEvaluationVo();
        vo.setId(entity.getId());
        vo.setOrderId(entity.getOrderId());
        vo.setEvaluatorId(entity.getEvaluatorId());
        vo.setEvaluateeId(entity.getEvaluateeId());
        vo.setEvaluatorType(entity.getEvaluatorType());
        vo.setServiceQuality(entity.getServiceQuality());
        vo.setPunctuality(entity.getPunctuality());
        vo.setProfessionalism(entity.getProfessionalism());
        vo.setCareAttitude(entity.getCareAttitude());
        vo.setVideoRecord(entity.getVideoRecord());
        vo.setCommunication(entity.getCommunication());
        vo.setEnvironment(entity.getEnvironment());
        vo.setDescriptionMatch(entity.getDescriptionMatch());
        vo.setFriendliness(entity.getFriendliness());
        vo.setOverallRating(entity.getOverallRating());
        vo.setContent(entity.getContent());
        vo.setTags(entity.getTags());
        vo.setPhotos(entity.getPhotos());
        vo.setIsAnonymous(entity.getIsAnonymous());
        vo.setReplyContent(entity.getReplyContent());
        vo.setReplyTime(entity.getReplyTime());
        vo.setAppealReason(entity.getAppealReason());
        vo.setAppealStatus(entity.getAppealStatus());
        vo.setCreatedAt(entity.getCreatedAt());
        vo.setUpdatedAt(entity.getUpdatedAt());

        // Fill user nicknames
        if (entity.getEvaluatorId() != null) {
            YgmUserSummary summary = userRemoteClient.getSummaryById(entity.getEvaluatorId());
            if (summary != null) {
                vo.setEvaluatorNickname(summary.getNickname());
            }
        }
        if (entity.getEvaluateeId() != null) {
            YgmUserSummary summary = userRemoteClient.getSummaryById(entity.getEvaluateeId());
            if (summary != null) {
                vo.setEvaluateeNickname(summary.getNickname());
            }
        }

        return vo;
    }
}
