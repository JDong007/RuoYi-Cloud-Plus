package org.dromara.ygm.adoption.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.ygm.adoption.domain.YgmAdoption;
import org.dromara.ygm.adoption.domain.YgmAdoptionApply;
import org.dromara.ygm.adoption.domain.bo.YgmAdoptionApplyBo;
import org.dromara.ygm.adoption.domain.vo.YgmAdoptionApplyVo;
import org.dromara.ygm.adoption.domain.vo.YgmAdoptionSummaryVo;
import org.dromara.ygm.adoption.mapper.YgmAdoptionApplyMapper;
import org.dromara.ygm.adoption.mapper.YgmAdoptionMapper;
import org.dromara.ygm.adoption.remote.YgmUserRemoteClient;
import org.dromara.ygm.adoption.service.IYgmAdoptionApplyAdminService;
import org.dromara.ygm.user.api.model.YgmUserSummary;
import org.springframework.stereotype.Service;

@Service
public class YgmAdoptionApplyAdminServiceImpl implements IYgmAdoptionApplyAdminService {

    private final YgmAdoptionApplyMapper applyMapper;
    private final YgmAdoptionMapper adoptionMapper;
    private final YgmUserRemoteClient ygmUserRemoteClient;

    public YgmAdoptionApplyAdminServiceImpl(YgmAdoptionApplyMapper applyMapper,
                                            YgmAdoptionMapper adoptionMapper,
                                            YgmUserRemoteClient ygmUserRemoteClient) {
        this.applyMapper = applyMapper;
        this.adoptionMapper = adoptionMapper;
        this.ygmUserRemoteClient = ygmUserRemoteClient;
    }

    @Override
    public TableDataInfo<YgmAdoptionApplyVo> queryPageList(YgmAdoptionApplyBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<YgmAdoptionApply> lqw = new LambdaQueryWrapper<>();
        lqw.eq(bo.getAdoptionId() != null, YgmAdoptionApply::getAdoptionId, bo.getAdoptionId());
        lqw.eq(bo.getApplicantUserId() != null, YgmAdoptionApply::getApplicantUserId, bo.getApplicantUserId());
        lqw.eq(bo.getStatus() != null, YgmAdoptionApply::getStatus, bo.getStatus());
        lqw.ge(bo.getCreatedAtBegin() != null, YgmAdoptionApply::getCreatedAt, bo.getCreatedAtBegin());
        lqw.le(bo.getCreatedAtEnd() != null, YgmAdoptionApply::getCreatedAt, bo.getCreatedAtEnd());
        lqw.orderByDesc(YgmAdoptionApply::getId);

        IPage<YgmAdoptionApply> page = applyMapper.selectPage(pageQuery.build(), lqw);
        return TableDataInfo.build(page.convert(YgmAdoptionApplyAdminServiceImpl::toVoListItem));
    }

    @Override
    public YgmAdoptionApplyVo queryById(Long id) {
        YgmAdoptionApply entity = applyMapper.selectById(id);
        if (entity == null) {
            return null;
        }
        YgmAdoptionApplyVo vo = toVoListItem(entity);
        YgmUserSummary applicant = ygmUserRemoteClient.getSummaryById(entity.getApplicantUserId());
        vo.setApplicantSummary(applicant);

        YgmAdoption adoption = adoptionMapper.selectById(entity.getAdoptionId());
        if (adoption != null && adoption.getDeletedAt() == null) {
            vo.setAdoptionSummary(toSummary(adoption));
        }
        return vo;
    }

    private static YgmAdoptionApplyVo toVoListItem(YgmAdoptionApply e) {
        YgmAdoptionApplyVo vo = new YgmAdoptionApplyVo();
        vo.setId(e.getId());
        vo.setAdoptionId(e.getAdoptionId());
        vo.setApplicantUserId(e.getApplicantUserId());
        vo.setHousingType(e.getHousingType());
        vo.setHasScreenWindows(e.getHasScreenWindows());
        vo.setHomeVisitVideo(e.getHomeVisitVideo());
        vo.setExtraInfo(e.getExtraInfo());
        vo.setStatus(e.getStatus());
        vo.setCreatedAt(e.getCreatedAt());
        vo.setUpdatedAt(e.getUpdatedAt());
        return vo;
    }

    private static YgmAdoptionSummaryVo toSummary(YgmAdoption a) {
        YgmAdoptionSummaryVo s = new YgmAdoptionSummaryVo();
        s.setId(a.getId());
        s.setUserId(a.getUserId());
        s.setCatName(a.getCatName());
        s.setBreed(a.getBreed());
        s.setStatus(a.getStatus());
        s.setAuditStatus(a.getAuditStatus());
        s.setCreatedAt(a.getCreatedAt());
        return s;
    }
}
