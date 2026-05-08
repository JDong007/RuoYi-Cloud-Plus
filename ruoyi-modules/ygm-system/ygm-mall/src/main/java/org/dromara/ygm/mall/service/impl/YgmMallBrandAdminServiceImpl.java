package org.dromara.ygm.mall.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import org.dromara.common.core.utils.StringUtils;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.ygm.mall.domain.YgmMallBrand;
import org.dromara.ygm.mall.domain.bo.YgmMallBrandBo;
import org.dromara.ygm.mall.domain.vo.YgmMallBrandVo;
import org.dromara.ygm.mall.mapper.YgmMallBrandMapper;
import org.dromara.ygm.mall.service.IYgmMallBrandAdminService;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class YgmMallBrandAdminServiceImpl implements IYgmMallBrandAdminService {

    private final YgmMallBrandMapper brandMapper;

    public YgmMallBrandAdminServiceImpl(YgmMallBrandMapper brandMapper) {
        this.brandMapper = brandMapper;
    }

    @Override
    public TableDataInfo<YgmMallBrandVo> queryPageList(YgmMallBrandBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<YgmMallBrand> lqw = new LambdaQueryWrapper<>();
        lqw.like(StringUtils.isNotBlank(bo.getBrandName()), YgmMallBrand::getBrandName, bo.getBrandName());
        lqw.eq(bo.getStatus() != null, YgmMallBrand::getStatus, bo.getStatus());
        lqw.isNull(YgmMallBrand::getDeletedAt);
        lqw.orderByAsc(YgmMallBrand::getSortOrder).orderByDesc(YgmMallBrand::getId);

        IPage<YgmMallBrand> page = brandMapper.selectPage(pageQuery.build(), lqw);
        return TableDataInfo.build(page.convert(YgmMallBrandAdminServiceImpl::toVo));
    }

    @Override
    public YgmMallBrandVo queryById(Long id) {
        YgmMallBrand entity = brandMapper.selectById(id);
        if (entity == null || entity.getDeletedAt() != null) {
            return null;
        }
        return toVo(entity);
    }

    @Override
    public boolean insert(YgmMallBrandBo bo) {
        YgmMallBrand entity = new YgmMallBrand();
        entity.setBrandName(bo.getBrandName());
        entity.setBrandLogo(bo.getBrandLogo());
        entity.setBrandDesc(bo.getBrandDesc());
        entity.setSortOrder(bo.getSortOrder());
        entity.setStatus(bo.getStatus());
        return brandMapper.insert(entity) > 0;
    }

    @Override
    public boolean update(YgmMallBrandBo bo) {
        YgmMallBrand entity = new YgmMallBrand();
        entity.setId(bo.getId());
        entity.setBrandName(bo.getBrandName());
        entity.setBrandLogo(bo.getBrandLogo());
        entity.setBrandDesc(bo.getBrandDesc());
        entity.setSortOrder(bo.getSortOrder());
        entity.setStatus(bo.getStatus());
        return brandMapper.updateById(entity) > 0;
    }

    @Override
    public boolean deleteByIds(Long[] ids) {
        if (ids == null || ids.length == 0) {
            return false;
        }
        LambdaUpdateWrapper<YgmMallBrand> luw = new LambdaUpdateWrapper<>();
        luw.in(YgmMallBrand::getId, (Object[]) ids);
        luw.set(YgmMallBrand::getDeletedAt, LocalDateTime.now());
        return brandMapper.update(luw) > 0;
    }

    private static YgmMallBrandVo toVo(YgmMallBrand entity) {
        if (entity == null) {
            return null;
        }
        YgmMallBrandVo vo = new YgmMallBrandVo();
        vo.setId(entity.getId());
        vo.setBrandName(entity.getBrandName());
        vo.setBrandLogo(entity.getBrandLogo());
        vo.setBrandDesc(entity.getBrandDesc());
        vo.setSortOrder(entity.getSortOrder());
        vo.setStatus(entity.getStatus());
        vo.setCreatedAt(entity.getCreatedAt());
        vo.setUpdatedAt(entity.getUpdatedAt());
        return vo;
    }
}
