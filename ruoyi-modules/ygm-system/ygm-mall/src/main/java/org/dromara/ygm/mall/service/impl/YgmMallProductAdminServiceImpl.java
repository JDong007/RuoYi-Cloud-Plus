package org.dromara.ygm.mall.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import org.dromara.common.core.exception.ServiceException;
import org.dromara.common.core.utils.StringUtils;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.ygm.mall.domain.YgmMallProduct;
import org.dromara.ygm.mall.domain.bo.YgmMallProductBo;
import org.dromara.ygm.mall.domain.bo.YgmMallProductStatusBo;
import org.dromara.ygm.mall.domain.vo.YgmMallProductVo;
import org.dromara.ygm.mall.mapper.YgmMallProductMapper;
import org.dromara.ygm.mall.service.IYgmMallProductAdminService;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class YgmMallProductAdminServiceImpl implements IYgmMallProductAdminService {

    private final YgmMallProductMapper productMapper;

    public YgmMallProductAdminServiceImpl(YgmMallProductMapper productMapper) {
        this.productMapper = productMapper;
    }

    @Override
    public TableDataInfo<YgmMallProductVo> queryPageList(YgmMallProductBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<YgmMallProduct> lqw = new LambdaQueryWrapper<>();
        lqw.eq(bo.getCategoryId() != null, YgmMallProduct::getCategoryId, bo.getCategoryId());
        lqw.like(StringUtils.isNotBlank(bo.getProductName()), YgmMallProduct::getProductName, bo.getProductName());
        lqw.eq(bo.getStatus() != null, YgmMallProduct::getStatus, bo.getStatus());
        lqw.isNull(YgmMallProduct::getDeletedAt);
        lqw.orderByDesc(YgmMallProduct::getId);

        IPage<YgmMallProduct> page = productMapper.selectPage(pageQuery.build(), lqw);
        return TableDataInfo.build(page.convert(YgmMallProductAdminServiceImpl::toVo));
    }

    @Override
    public YgmMallProductVo queryById(Long id) {
        YgmMallProduct entity = productMapper.selectById(id);
        if (entity == null || entity.getDeletedAt() != null) {
            return null;
        }
        return toVo(entity);
    }

    @Override
    public boolean changeStatus(YgmMallProductStatusBo bo) {
        if (bo.getProductId() == null || bo.getStatus() == null) {
            throw new ServiceException("参数错误");
        }
        YgmMallProduct entity = productMapper.selectById(bo.getProductId());
        if (entity == null || entity.getDeletedAt() != null) {
            throw new ServiceException("商品不存在");
        }
        entity.setStatus(bo.getStatus());
        return productMapper.updateById(entity) > 0;
    }

    @Override
    public boolean insert(YgmMallProductBo bo) {
        YgmMallProduct entity = new YgmMallProduct();
        entity.setCategoryId(bo.getCategoryId());
        entity.setProductName(bo.getProductName());
        entity.setProductDesc(bo.getProductDesc());
        entity.setMainImage(bo.getMainImage());
        entity.setMerchantType(bo.getMerchantType());
        entity.setIsSubscription(bo.getIsSubscription());
        entity.setSubscriptionDiscount(bo.getSubscriptionDiscount());
        entity.setIsGroupBuy(bo.getIsGroupBuy());
        entity.setGroupBuyEndAt(bo.getGroupBuyEndAt());
        entity.setSalePrice(bo.getSalePrice());
        entity.setStock(bo.getStock());
        entity.setStatus(bo.getStatus());
        return productMapper.insert(entity) > 0;
    }

    @Override
    public boolean update(YgmMallProductBo bo) {
        YgmMallProduct entity = new YgmMallProduct();
        entity.setId(bo.getId());
        entity.setCategoryId(bo.getCategoryId());
        entity.setProductName(bo.getProductName());
        entity.setProductDesc(bo.getProductDesc());
        entity.setMainImage(bo.getMainImage());
        entity.setMerchantType(bo.getMerchantType());
        entity.setIsSubscription(bo.getIsSubscription());
        entity.setSubscriptionDiscount(bo.getSubscriptionDiscount());
        entity.setIsGroupBuy(bo.getIsGroupBuy());
        entity.setGroupBuyEndAt(bo.getGroupBuyEndAt());
        entity.setSalePrice(bo.getSalePrice());
        entity.setStock(bo.getStock());
        entity.setStatus(bo.getStatus());
        return productMapper.updateById(entity) > 0;
    }

    @Override
    public boolean deleteByIds(Long[] ids) {
        if (ids == null || ids.length == 0) {
            return false;
        }
        LambdaUpdateWrapper<YgmMallProduct> luw = new LambdaUpdateWrapper<>();
        luw.in(YgmMallProduct::getId, (Object[]) ids);
        luw.set(YgmMallProduct::getDeletedAt, LocalDateTime.now());
        return productMapper.update(luw) > 0;
    }

    @Override
    public boolean batchChangeStatus(Long[] productIds, Integer status) {
        if (productIds == null || productIds.length == 0 || status == null) {
            return false;
        }
        LambdaUpdateWrapper<YgmMallProduct> luw = new LambdaUpdateWrapper<>();
        luw.in(YgmMallProduct::getId, (Object[]) productIds);
        luw.set(YgmMallProduct::getStatus, status);
        return productMapper.update(luw) > 0;
    }

    private static YgmMallProductVo toVo(YgmMallProduct entity) {
        if (entity == null) {
            return null;
        }
        YgmMallProductVo vo = new YgmMallProductVo();
        vo.setId(entity.getId());
        vo.setCategoryId(entity.getCategoryId());
        vo.setProductName(entity.getProductName());
        vo.setMainImage(entity.getMainImage());
        vo.setMerchantType(entity.getMerchantType());
        vo.setIsSubscription(entity.getIsSubscription());
        vo.setSubscriptionDiscount(entity.getSubscriptionDiscount());
        vo.setIsGroupBuy(entity.getIsGroupBuy());
        vo.setGroupBuyEndAt(entity.getGroupBuyEndAt());
        vo.setSalePrice(entity.getSalePrice());
        vo.setStock(entity.getStock());
        vo.setSalesCount(entity.getSalesCount());
        vo.setStatus(entity.getStatus());
        vo.setCreatedAt(entity.getCreatedAt());
        vo.setUpdatedAt(entity.getUpdatedAt());
        return vo;
    }
}

