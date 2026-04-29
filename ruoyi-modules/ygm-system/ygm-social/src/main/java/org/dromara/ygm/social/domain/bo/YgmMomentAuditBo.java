package org.dromara.ygm.social.domain.bo;

public class YgmMomentAuditBo {

    private Long momentId;

    /**
     * 1-approve, 2-reject (aligned to DB value set)
     */
    private Integer auditStatus;

    /**
     * Required when reject
     */
    private String reason;

    public Long getMomentId() {
        return momentId;
    }

    public void setMomentId(Long momentId) {
        this.momentId = momentId;
    }

    public Integer getAuditStatus() {
        return auditStatus;
    }

    public void setAuditStatus(Integer auditStatus) {
        this.auditStatus = auditStatus;
    }

    public String getReason() {
        return reason;
    }

    public void setReason(String reason) {
        this.reason = reason;
    }
}

