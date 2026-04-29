package org.dromara.ygm.operation.domain.bo;

import org.dromara.common.core.validate.QueryGroup;
import org.dromara.common.mybatis.core.domain.BaseEntity;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class YgmEvaluationBo extends BaseEntity {

    private Integer evaluatorType;
    private BigDecimal overallRatingMin;
    private BigDecimal overallRatingMax;
    private Long orderId;
    private LocalDateTime startTime;
    private LocalDateTime endTime;

    // Getters and Setters
    public Integer getEvaluatorType() { return evaluatorType; }
    public void setEvaluatorType(Integer evaluatorType) { this.evaluatorType = evaluatorType; }

    public BigDecimal getOverallRatingMin() { return overallRatingMin; }
    public void setOverallRatingMin(BigDecimal overallRatingMin) { this.overallRatingMin = overallRatingMin; }

    public BigDecimal getOverallRatingMax() { return overallRatingMax; }
    public void setOverallRatingMax(BigDecimal overallRatingMax) { this.overallRatingMax = overallRatingMax; }

    public Long getOrderId() { return orderId; }
    public void setOrderId(Long orderId) { this.orderId = orderId; }

    public LocalDateTime getStartTime() { return startTime; }
    public void setStartTime(LocalDateTime startTime) { this.startTime = startTime; }

    public LocalDateTime getEndTime() { return endTime; }
    public void setEndTime(LocalDateTime endTime) { this.endTime = endTime; }
}
