package org.dromara.ygm.mall.domain.vo;

import java.math.BigDecimal;

public class YgmMallOrderItemVo {

    private Long id;
    private Long orderId;
    private Long productId;
    private Long skuId;
    private Integer quantity;
    private BigDecimal salePrice;
    private BigDecimal totalAmount;
    private BigDecimal charityAmount;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getOrderId() {
        return orderId;
    }

    public void setOrderId(Long orderId) {
        this.orderId = orderId;
    }

    public Long getProductId() {
        return productId;
    }

    public void setProductId(Long productId) {
        this.productId = productId;
    }

    public Long getSkuId() {
        return skuId;
    }

    public void setSkuId(Long skuId) {
        this.skuId = skuId;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }

    public BigDecimal getSalePrice() {
        return salePrice;
    }

    public void setSalePrice(BigDecimal salePrice) {
        this.salePrice = salePrice;
    }

    public BigDecimal getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(BigDecimal totalAmount) {
        this.totalAmount = totalAmount;
    }

    public BigDecimal getCharityAmount() {
        return charityAmount;
    }

    public void setCharityAmount(BigDecimal charityAmount) {
        this.charityAmount = charityAmount;
    }
}

