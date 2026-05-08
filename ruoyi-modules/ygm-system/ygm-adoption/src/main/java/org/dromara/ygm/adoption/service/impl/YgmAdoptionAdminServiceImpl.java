package org.dromara.ygm.adoption.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import org.dromara.common.core.utils.StringUtils;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.ygm.adoption.domain.YgmAdoption;
import org.dromara.ygm.adoption.domain.bo.YgmAdoptionBo;
import org.dromara.ygm.adoption.domain.vo.YgmAdoptionVo;
import org.dromara.ygm.adoption.mapper.YgmAdoptionMapper;
import org.dromara.ygm.adoption.remote.YgmUserRemoteClient;
import org.dromara.ygm.adoption.service.IYgmAdoptionAdminService;
import org.dromara.ygm.user.api.model.YgmUserSummary;
import org.springframework.stereotype.Service;

@Service
public class YgmAdoptionAdminServiceImpl implements IYgmAdoptionAdminService {

    private final YgmAdoptionMapper adoptionMapper;
    private final YgmUserRemoteClient ygmUserRemoteClient;

    public YgmAdoptionAdminServiceImpl(YgmAdoptionMapper adoptionMapper, YgmUserRemoteClient ygmUserRemoteClient) {
        this.adoptionMapper = adoptionMapper;
        this.ygmUserRemoteClient = ygmUserRemoteClient;
    }

    @Override
    public TableDataInfo<YgmAdoptionVo> queryPageList(YgmAdoptionBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<YgmAdoption> lqw = new LambdaQueryWrapper<>();
        lqw.eq(bo.getStatus() != null, YgmAdoption::getStatus, bo.getStatus());
        lqw.eq(bo.getAuditStatus() != null, YgmAdoption::getAuditStatus, bo.getAuditStatus());
        lqw.eq(bo.getUserId() != null, YgmAdoption::getUserId, bo.getUserId());
        lqw.and(StringUtils.isNotBlank(bo.getCatNameKeyword()),
            w -> w.like(YgmAdoption::getCatName, bo.getCatNameKeyword()));
        lqw.ge(bo.getCreatedAtBegin() != null, YgmAdoption::getCreatedAt, bo.getCreatedAtBegin());
        lqw.le(bo.getCreatedAtEnd() != null, YgmAdoption::getCreatedAt, bo.getCreatedAtEnd());
        lqw.isNull(YgmAdoption::getDeletedAt);
        lqw.orderByDesc(YgmAdoption::getId);

        IPage<YgmAdoption> page = adoptionMapper.selectPage(pageQuery.build(), lqw);
        return TableDataInfo.build(page.convert(YgmAdoptionAdminServiceImpl::toVoWithoutSender));
    }

    @Override
    public YgmAdoptionVo queryById(Long id) {
        YgmAdoption entity = adoptionMapper.selectById(id);
        if (entity == null || entity.getDeletedAt() != null) {
            return null;
        }
        YgmAdoptionVo vo = toVoWithoutSender(entity);
        YgmUserSummary summary = ygmUserRemoteClient.getSummaryById(entity.getUserId());
        vo.setSenderSummary(summary);
        return vo;
    }

    private static YgmAdoptionVo toVoWithoutSender(YgmAdoption e) {
        YgmAdoptionVo vo = new YgmAdoptionVo();
        vo.setId(e.getId());
        vo.setUserId(e.getUserId());
        vo.setCatName(e.getCatName());
        vo.setBreed(e.getBreed());
        vo.setAgeMonth(e.getAgeMonth());
        vo.setGender(e.getGender());
        vo.setHealthStatus(e.getHealthStatus());
        vo.setNeuterStatus(e.getNeuterStatus());
        vo.setPhotos(e.getPhotos());
        vo.setDescription(e.getDescription());
        vo.setAdoptionRequirements(e.getAdoptionRequirements());
        vo.setRewardAmount(e.getRewardAmount());
        vo.setStatus(e.getStatus());
        vo.setAuditStatus(e.getAuditStatus());
        vo.setCreatedAt(e.getCreatedAt());
        vo.setUpdatedAt(e.getUpdatedAt());
        return vo;
    }
}
