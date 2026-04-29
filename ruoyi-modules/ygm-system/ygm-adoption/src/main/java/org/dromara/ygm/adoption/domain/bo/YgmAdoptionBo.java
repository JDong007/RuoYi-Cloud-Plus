package org.dromara.ygm.adoption.domain.bo;

import java.time.LocalDateTime;

public class YgmAdoptionBo {

    private Integer status;

    private Integer auditStatus;

    private Long userId;

    private String catNameKeyword;

    private LocalDateTime createdAtBegin;

    private LocalDateTime createdAtEnd;

    public Integer getStatus() {
        return status;
    }

    public void setStatus(Integer status) {
        this.status = status;
    }

    public Integer getAuditStatus() {
        return auditStatus;
    }

    public void setAuditStatus(Integer auditStatus) {
        this.auditStatus = auditStatus;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public String getCatNameKeyword() {
        return catNameKeyword;
    }

    public void setCatNameKeyword(String catNameKeyword) {
        this.catNameKeyword = catNameKeyword;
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
