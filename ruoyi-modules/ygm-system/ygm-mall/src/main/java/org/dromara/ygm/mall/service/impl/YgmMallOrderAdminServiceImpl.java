package org.dromara.ygm.mall.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import org.dromara.common.core.utils.StringUtils;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.ygm.mall.domain.YgmMallOrder;
import org.dromara.ygm.mall.domain.YgmMallOrderItem;
import org.dromara.common.core.exception.ServiceException;
import org.dromara.ygm.mall.domain.bo.YgmMallOrderBo;
import org.dromara.ygm.mall.domain.bo.YgmMallOrderStatusBo;
import org.dromara.ygm.mall.domain.vo.YgmMallOrderItemVo;
import org.dromara.ygm.mall.domain.vo.YgmMallOrderVo;
import org.dromara.ygm.mall.mapper.YgmMallOrderItemMapper;
import org.dromara.ygm.mall.mapper.YgmMallOrderMapper;
import org.dromara.ygm.mall.service.IYgmMallOrderAdminService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class YgmMallOrderAdminServiceImpl implements IYgmMallOrderAdminService {

    private final YgmMallOrderMapper orderMapper;
    private final YgmMallOrderItemMapper orderItemMapper;

    public YgmMallOrderAdminServiceImpl(YgmMallOrderMapper orderMapper, YgmMallOrderItemMapper orderItemMapper) {
        this.orderMapper = orderMapper;
        this.orderItemMapper = orderItemMapper;
    }

    @Override
    public TableDataInfo<YgmMallOrderVo> queryPageList(YgmMallOrderBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<YgmMallOrder> lqw = new LambdaQueryWrapper<>();
        lqw.eq(bo.getUserId() != null, YgmMallOrder::getUserId, bo.getUserId());
        lqw.like(StringUtils.isNotBlank(bo.getOrderNo()), YgmMallOrder::getOrderNo, bo.getOrderNo());
        lqw.eq(bo.getStatus() != null, YgmMallOrder::getStatus, bo.getStatus());
        lqw.eq(bo.getPayStatus() != null, YgmMallOrder::getPayStatus, bo.getPayStatus());
        lqw.isNull(YgmMallOrder::getDeletedAt);
        lqw.orderByDesc(YgmMallOrder::getId);

        IPage<YgmMallOrder> page = orderMapper.selectPage(pageQuery.build(), lqw);
        return TableDataInfo.build(page.convert(YgmMallOrderAdminServiceImpl::toVoWithoutItems));
    }

    @Override
    public YgmMallOrderVo queryById(Long id) {
        YgmMallOrder order = orderMapper.selectById(id);
        if (order == null || order.getDeletedAt() != null) {
            return null;
        }
        YgmMallOrderVo vo = toVoWithoutItems(order);
        List<YgmMallOrderItem> items = orderItemMapper.selectList(new LambdaQueryWrapper<YgmMallOrderItem>()
            .eq(YgmMallOrderItem::getOrderId, id)
            .orderByAsc(YgmMallOrderItem::getId));
        vo.setItems(items.stream().map(YgmMallOrderAdminServiceImpl::toItemVo).toList());
        return vo;
    }

    @Override
    public boolean updateStatus(YgmMallOrderStatusBo bo) {
        if (bo.getOrderId() == null || bo.getStatus() == null) {
            throw new ServiceException("参数错误");
        }
        YgmMallOrder order = orderMapper.selectById(bo.getOrderId());
        if (order == null || order.getDeletedAt() != null) {
            throw new ServiceException("订单不存在");
        }
        order.setStatus(bo.getStatus());
        return orderMapper.updateById(order) > 0;
    }

    private static YgmMallOrderVo toVoWithoutItems(YgmMallOrder entity) {
        if (entity == null) {
            return null;
        }
        YgmMallOrderVo vo = new YgmMallOrderVo();
        vo.setId(entity.getId());
        vo.setUserId(entity.getUserId());
        vo.setOrderNo(entity.getOrderNo());
        vo.setOrderType(entity.getOrderType());
        vo.setTotalAmount(entity.getTotalAmount());
        vo.setCharityAmount(entity.getCharityAmount());
        vo.setStatus(entity.getStatus());
        vo.setPayStatus(entity.getPayStatus());
        vo.setCreatedAt(entity.getCreatedAt());
        vo.setUpdatedAt(entity.getUpdatedAt());
        return vo;
    }

    private static YgmMallOrderItemVo toItemVo(YgmMallOrderItem entity) {
        if (entity == null) {
            return null;
        }
        YgmMallOrderItemVo vo = new YgmMallOrderItemVo();
        vo.setId(entity.getId());
        vo.setOrderId(entity.getOrderId());
        vo.setProductId(entity.getProductId());
        vo.setSkuId(entity.getSkuId());
        vo.setQuantity(entity.getQuantity());
        vo.setSalePrice(entity.getSalePrice());
        vo.setTotalAmount(entity.getTotalAmount());
        vo.setCharityAmount(entity.getCharityAmount());
        return vo;
    }
}

