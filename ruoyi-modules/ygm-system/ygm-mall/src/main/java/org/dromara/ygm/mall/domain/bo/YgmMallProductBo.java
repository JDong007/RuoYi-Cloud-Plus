package org.dromara.ygm.mall.domain.bo;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class YgmMallProductBo {

    private Long id;
    private Long categoryId;
    private String productName;
    private String productDesc;
    private String mainImage;
    private Integer merchantType;
    private Integer isSubscription;
    private BigDecimal subscriptionDiscount;
    private Integer isGroupBuy;
    private LocalDateTime groupBuyEndAt;
    private BigDecimal salePrice;
    private Integer stock;
    private Integer status;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getCategoryId() {
        return categoryId;
    }

    public void setCategoryId(Long categoryId) {
        this.categoryId = categoryId;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public String getProductDesc() {
        return productDesc;
    }

    public void setProductDesc(String productDesc) {
        this.productDesc = productDesc;
    }

    public String getMainImage() {
        return mainImage;
    }

    public void setMainImage(String mainImage) {
        this.mainImage = mainImage;
    }

    public Integer getMerchantType() {
        return merchantType;
    }

    public void setMerchantType(Integer merchantType) {
        this.merchantType = merchantType;
    }

    public Integer getIsSubscription() {
        return isSubscription;
    }

    public void setIsSubscription(Integer isSubscription) {
        this.isSubscription = isSubscription;
    }

    public BigDecimal getSubscriptionDiscount() {
        return subscriptionDiscount;
    }

    public void setSubscriptionDiscount(BigDecimal subscriptionDiscount) {
        this.subscriptionDiscount = subscriptionDiscount;
    }

    public Integer getIsGroupBuy() {
        return isGroupBuy;
    }

    public void setIsGroupBuy(Integer isGroupBuy) {
        this.isGroupBuy = isGroupBuy;
    }

    public LocalDateTime getGroupBuyEndAt() {
        return groupBuyEndAt;
    }

    public void setGroupBuyEndAt(LocalDateTime groupBuyEndAt) {
        this.groupBuyEndAt = groupBuyEndAt;
    }

    public BigDecimal getSalePrice() {
        return salePrice;
    }

    public void setSalePrice(BigDecimal salePrice) {
        this.salePrice = salePrice;
    }

    public Integer getStock() {
        return stock;
    }

    public void setStock(Integer stock) {
        this.stock = stock;
    }

    public Integer getStatus() {
        return status;
    }

    public void setStatus(Integer status) {
        this.status = status;
    }
}

