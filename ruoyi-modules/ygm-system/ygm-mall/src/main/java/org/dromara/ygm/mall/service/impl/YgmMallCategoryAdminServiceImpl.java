package org.dromara.ygm.mall.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import org.dromara.common.core.utils.StringUtils;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.ygm.mall.domain.YgmMallCategory;
import org.dromara.ygm.mall.domain.bo.YgmMallCategoryBo;
import org.dromara.ygm.mall.domain.vo.YgmMallCategoryVo;
import org.dromara.ygm.mall.mapper.YgmMallCategoryMapper;
import org.dromara.ygm.mall.service.IYgmMallCategoryAdminService;
import org.springframework.stereotype.Service;

@Service
public class YgmMallCategoryAdminServiceImpl implements IYgmMallCategoryAdminService {

    private final YgmMallCategoryMapper categoryMapper;

    public YgmMallCategoryAdminServiceImpl(YgmMallCategoryMapper categoryMapper) {
        this.categoryMapper = categoryMapper;
    }

    @Override
    public TableDataInfo<YgmMallCategoryVo> queryPageList(YgmMallCategoryBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<YgmMallCategory> lqw = new LambdaQueryWrapper<>();
        lqw.eq(bo.getParentId() != null, YgmMallCategory::getParentId, bo.getParentId());
        lqw.like(StringUtils.isNotBlank(bo.getCategoryName()), YgmMallCategory::getCategoryName, bo.getCategoryName());
        lqw.orderByAsc(YgmMallCategory::getSortOrder).orderByDesc(YgmMallCategory::getId);

        IPage<YgmMallCategory> page = categoryMapper.selectPage(pageQuery.build(), lqw);
        return TableDataInfo.build(page.convert(YgmMallCategoryAdminServiceImpl::toVo));
    }

    @Override
    public YgmMallCategoryVo queryById(Long id) {
        YgmMallCategory entity = categoryMapper.selectById(id);
        return toVo(entity);
    }

    @Override
    public boolean insert(YgmMallCategoryBo bo) {
        YgmMallCategory entity = new YgmMallCategory();
        entity.setParentId(bo.getParentId());
        entity.setCategoryName(bo.getCategoryName());
        entity.setCategoryIcon(bo.getCategoryIcon());
        entity.setSortOrder(bo.getSortOrder());
        return categoryMapper.insert(entity) > 0;
    }

    @Override
    public boolean update(YgmMallCategoryBo bo) {
        YgmMallCategory entity = new YgmMallCategory();
        entity.setId(bo.getId());
        entity.setParentId(bo.getParentId());
        entity.setCategoryName(bo.getCategoryName());
        entity.setCategoryIcon(bo.getCategoryIcon());
        entity.setSortOrder(bo.getSortOrder());
        return categoryMapper.updateById(entity) > 0;
    }

    @Override
    public boolean deleteByIds(Long[] ids) {
        if (ids == null || ids.length == 0) {
            return false;
        }
        return categoryMapper.deleteBatchIds(java.util.Arrays.asList(ids)) > 0;
    }

    private static YgmMallCategoryVo toVo(YgmMallCategory entity) {
        if (entity == null) {
            return null;
        }
        YgmMallCategoryVo vo = new YgmMallCategoryVo();
        vo.setId(entity.getId());
        vo.setParentId(entity.getParentId());
        vo.setCategoryName(entity.getCategoryName());
        vo.setCategoryIcon(entity.getCategoryIcon());
        vo.setSortOrder(entity.getSortOrder());
        vo.setCreatedAt(entity.getCreatedAt());
        vo.setUpdatedAt(entity.getUpdatedAt());
        return vo;
    }
}

