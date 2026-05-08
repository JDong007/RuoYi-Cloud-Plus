package org.dromara.ygm.operation.domain.bo;

import org.dromara.common.mybatis.core.domain.BaseEntity;

public class YgmFeedingPointBo extends BaseEntity {

    private Integer isNeutered;
    private Integer urgencyLevel;
    private String keyword;

    // Getters and Setters
    public Integer getIsNeutered() { return isNeutered; }
    public void setIsNeutered(Integer isNeutered) { this.isNeutered = isNeutered; }

    public Integer getUrgencyLevel() { return urgencyLevel; }
    public void setUrgencyLevel(Integer urgencyLevel) { this.urgencyLevel = urgencyLevel; }

    public String getKeyword() { return keyword; }
    public void setKeyword(String keyword) { this.keyword = keyword; }
}
