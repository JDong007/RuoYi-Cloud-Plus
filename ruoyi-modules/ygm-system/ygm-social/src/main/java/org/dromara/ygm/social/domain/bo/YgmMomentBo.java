package org.dromara.ygm.social.domain.bo;

import java.time.LocalDateTime;

public class YgmMomentBo {

    private Integer auditStatus;
    private Integer contentLevel;
    private Long userId;
    private String keyword;
    private LocalDateTime createdAtBegin;
    private LocalDateTime createdAtEnd;

    public Integer getAuditStatus() {
        return auditStatus;
    }

    public void setAuditStatus(Integer auditStatus) {
        this.auditStatus = auditStatus;
    }

    public Integer getContentLevel() {
        return contentLevel;
    }

    public void setContentLevel(Integer contentLevel) {
        this.contentLevel = contentLevel;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public String getKeyword() {
        return keyword;
    }

    public void setKeyword(String keyword) {
        this.keyword = keyword;
    }

    public LocalDateTime getCreatedAtBegin() {
        return createdAtBegin;
    }

    public void setCreatedAtBegin(LocalDateTime createdAtBegin) {
        this.createdAtBegin = createdAtBegin;
    }

    public LocalDateTime getCreatedAtEnd() {
        return createdAtEnd;
    }

    public void setCreatedAtEnd(LocalDateTime createdAtEnd) {
        this.createdAtEnd = createdAtEnd;
    }
}

