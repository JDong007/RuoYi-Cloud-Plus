package org.dromara.ygm.operation.domain.bo;

import org.dromara.common.mybatis.core.domain.BaseEntity;

import java.time.LocalDateTime;

public class YgmLostCatBo extends BaseEntity {

    private Integer status;
    private String keyword;
    private LocalDateTime startTime;
    private LocalDateTime endTime;

    // Getters and Setters
    public Integer getStatus() { return status; }
    public void setStatus(Integer status) { this.status = status; }

    public String getKeyword() { return keyword; }
    public void setKeyword(String keyword) { this.keyword = keyword; }

    public LocalDateTime getStartTime() { return startTime; }
    public void setStartTime(LocalDateTime startTime) { this.startTime = startTime; }

    public LocalDateTime getEndTime() { return endTime; }
    public void setEndTime(LocalDateTime endTime) { this.endTime = endTime; }
}
