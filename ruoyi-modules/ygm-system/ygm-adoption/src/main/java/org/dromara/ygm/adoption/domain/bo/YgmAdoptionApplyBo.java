package org.dromara.ygm.adoption.domain.bo;

import java.time.LocalDateTime;

public class YgmAdoptionApplyBo {

    private Long adoptionId;

    private Long applicantUserId;

    private Integer status;

    private LocalDateTime createdAtBegin;

    private LocalDateTime createdAtEnd;

    public Long getAdoptionId() {
        return adoptionId;
    }

    public void setAdoptionId(Long adoptionId) {
        this.adoptionId = adoptionId;
    }

    public Long getApplicantUserId() {
        return applicantUserId;
    }

    public void setApplicantUserId(Long applicantUserId) {
        this.applicantUserId = applicantUserId;
    }

    public Integer getStatus() {
        return status;
    }

    public void setStatus(Integer status) {
        this.status = status;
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
