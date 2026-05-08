package org.dromara.ygm.social.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import org.dromara.common.core.exception.ServiceException;
import org.dromara.common.core.utils.StringUtils;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.ygm.social.domain.YgmMoment;
import org.dromara.ygm.social.domain.bo.YgmMomentAuditBo;
import org.dromara.ygm.social.domain.bo.YgmMomentBo;
import org.dromara.ygm.social.domain.vo.YgmMomentVo;
import org.dromara.ygm.social.mapper.YgmMomentMapper;
import org.dromara.ygm.social.remote.YgmUserRemoteClient;
import org.dromara.ygm.social.service.IYgmMomentAdminService;
import org.dromara.ygm.user.api.model.YgmUserSummary;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class YgmMomentAdminServiceImpl implements IYgmMomentAdminService {

    private static final int AUDIT_APPROVE = 1;
    private static final int AUDIT_REJECT = 2;

    private final YgmMomentMapper momentMapper;
    private final YgmUserRemoteClient ygmUserRemoteClient;

    public YgmMomentAdminServiceImpl(YgmMomentMapper momentMapper, YgmUserRemoteClient ygmUserRemoteClient) {
        this.momentMapper = momentMapper;
        this.ygmUserRemoteClient = ygmUserRemoteClient;
    }

    @Override
    public TableDataInfo<YgmMomentVo> queryPageList(YgmMomentBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<YgmMoment> lqw = new LambdaQueryWrapper<>();
        lqw.eq(bo.getAuditStatus() != null, YgmMoment::getAuditStatus, bo.getAuditStatus());
        lqw.eq(bo.getContentLevel() != null, YgmMoment::getContentLevel, bo.getContentLevel());
        lqw.eq(bo.getUserId() != null, YgmMoment::getUserId, bo.getUserId());
        lqw.and(StringUtils.isNotBlank(bo.getKeyword()), w -> w.like(YgmMoment::getContent, bo.getKeyword()));
        lqw.ge(bo.getCreatedAtBegin() != null, YgmMoment::getCreatedAt, bo.getCreatedAtBegin());
        lqw.le(bo.getCreatedAtEnd() != null, YgmMoment::getCreatedAt, bo.getCreatedAtEnd());
        lqw.isNull(YgmMoment::getDeletedAt);
        lqw.orderByDesc(YgmMoment::getId);

        IPage<YgmMoment> page = momentMapper.selectPage(pageQuery.build(), lqw);
        return TableDataInfo.build(page.convert(YgmMomentAdminServiceImpl::toVoWithoutUser));
    }

    @Override
    public YgmMomentVo queryById(Long id) {
        YgmMoment entity = momentMapper.selectById(id);
        if (entity == null || entity.getDeletedAt() != null) {
            return null;
        }
        YgmMomentVo vo = toVoWithoutUser(entity);
        YgmUserSummary summary = ygmUserRemoteClient.getSummaryById(entity.getUserId());
        vo.setUserSummary(summary);
        return vo;
    }

    @Override
    public boolean audit(YgmMomentAuditBo bo) {
        if (bo.getMomentId() == null || bo.getAuditStatus() == null) {
            throw new ServiceException("参数错误");
        }
        if (bo.getAuditStatus() == AUDIT_REJECT && StringUtils.isBlank(bo.getReason())) {
            throw new ServiceException("驳回原因必填");
        }
        if (bo.getAuditStatus() != AUDIT_APPROVE && bo.getAuditStatus() != AUDIT_REJECT) {
            throw new ServiceException("审核状态不合法");
        }
        YgmMoment entity = momentMapper.selectById(bo.getMomentId());
        if (entity == null || entity.getDeletedAt() != null) {
            throw new ServiceException("内容不存在");
        }
        entity.setAuditStatus(bo.getAuditStatus());
        entity.setUpdatedAt(LocalDateTime.now());
        return momentMapper.updateById(entity) > 0;
    }

    private static YgmMomentVo toVoWithoutUser(YgmMoment entity) {
        if (entity == null) {
            return null;
        }
        YgmMomentVo vo = new YgmMomentVo();
        vo.setId(entity.getId());
        vo.setUserId(entity.getUserId());
        vo.setContent(entity.getContent());
        vo.setContentType(entity.getContentType());
        vo.setMediaUrls(entity.getMediaUrls());
        vo.setTopicId(entity.getTopicId());
        vo.setCatId(entity.getCatId());
        vo.setAuditStatus(entity.getAuditStatus());
        vo.setContentLevel(entity.getContentLevel());
        vo.setLikeCount(entity.getLikeCount());
        vo.setCommentCount(entity.getCommentCount());
        vo.setCollectCount(entity.getCollectCount());
        vo.setViewCount(entity.getViewCount());
        vo.setCreatedAt(entity.getCreatedAt());
        vo.setUpdatedAt(entity.getUpdatedAt());
        return vo;
    }
}

