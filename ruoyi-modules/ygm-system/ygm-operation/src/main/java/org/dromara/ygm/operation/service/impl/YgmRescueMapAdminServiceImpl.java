package org.dromara.ygm.operation.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import org.dromara.common.core.utils.StringUtils;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.ygm.operation.domain.YgmFeedingPoint;
import org.dromara.ygm.operation.domain.bo.YgmFeedingPointBo;
import org.dromara.ygm.operation.domain.vo.YgmFeedingPointVo;
import org.dromara.ygm.operation.mapper.YgmFeedingPointMapper;
import org.dromara.ygm.operation.service.IYgmRescueMapAdminService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class YgmRescueMapAdminServiceImpl implements IYgmRescueMapAdminService {

    private final YgmFeedingPointMapper feedingPointMapper;

    public YgmRescueMapAdminServiceImpl(YgmFeedingPointMapper feedingPointMapper) {
        this.feedingPointMapper = feedingPointMapper;
    }

    @Override
    public TableDataInfo<YgmFeedingPointVo> queryPageList(YgmFeedingPointBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<YgmFeedingPoint> lqw = buildWrapper(bo);
        lqw.orderByDesc(YgmFeedingPoint::getCreatedAt);

        IPage<YgmFeedingPoint> page = feedingPointMapper.selectPage(pageQuery.build(), lqw);
        return TableDataInfo.build(page.convert(this::toVo));
    }

    @Override
    public List<YgmFeedingPointVo> queryMapList(YgmFeedingPointBo bo) {
        LambdaQueryWrapper<YgmFeedingPoint> lqw = buildWrapper(bo);
        lqw.orderByDesc(YgmFeedingPoint::getCreatedAt);

        List<YgmFeedingPoint> list = feedingPointMapper.selectList(lqw);
        return list.stream().map(this::toVo).collect(Collectors.toList());
    }

    @Override
    public YgmFeedingPointVo queryById(Long id) {
        YgmFeedingPoint entity = feedingPointMapper.selectById(id);
        if (entity == null || entity.getDeletedAt() != null) {
            return null;
        }
        return toVo(entity);
    }

    private LambdaQueryWrapper<YgmFeedingPoint> buildWrapper(YgmFeedingPointBo bo) {
        LambdaQueryWrapper<YgmFeedingPoint> lqw = new LambdaQueryWrapper<>();
        if (bo != null) {
            lqw.eq(bo.getIsNeutered() != null, YgmFeedingPoint::getIsNeutered, bo.getIsNeutered());
            lqw.eq(bo.getUrgencyLevel() != null, YgmFeedingPoint::getUrgencyLevel, bo.getUrgencyLevel());
            lqw.and(StringUtils.isNotBlank(bo.getKeyword()), w ->
                w.like(YgmFeedingPoint::getLocationName, bo.getKeyword())
                 .or()
                 .like(YgmFeedingPoint::getAddress, bo.getKeyword())
            );
        }
        lqw.isNull(YgmFeedingPoint::getDeletedAt);
        return lqw;
    }

    private YgmFeedingPointVo toVo(YgmFeedingPoint entity) {
        if (entity == null) {
            return null;
        }
        YgmFeedingPointVo vo = new YgmFeedingPointVo();
        vo.setId(entity.getId());
        vo.setUserId(entity.getUserId());
        vo.setLocationName(entity.getLocationName());
        vo.setAddress(entity.getAddress());
        vo.setLongitude(entity.getLongitude());
        vo.setLatitude(entity.getLatitude());
        vo.setServiceRadius(entity.getServiceRadius());
        vo.setPhotos(entity.getPhotos());
        vo.setCatCount(entity.getCatCount());
        vo.setIsNeutered(entity.getIsNeutered());
        vo.setUrgencyLevel(entity.getUrgencyLevel());
        vo.setHeatValue(entity.getHeatValue());
        vo.setCreatedAt(entity.getCreatedAt());
        vo.setUpdatedAt(entity.getUpdatedAt());
        return vo;
    }
}
