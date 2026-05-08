package org.dromara.ygm.adoption.domain.vo;

import org.dromara.ygm.user.api.model.YgmUserSummary;

import java.time.LocalDateTime;

public class YgmAdoptionApplyVo {

    private Long id;

    private Long adoptionId;

    private Long applicantUserId;

    private Integer housingType;

    private Integer hasScreenWindows;

    private String homeVisitVideo;

    private String extraInfo;

    private Integer status;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;

    private YgmUserSummary applicantSummary;

    private YgmAdoptionSummaryVo adoptionSummary;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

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

    public Integer getHousingType() {
        return housingType;
    }

    public void setHousingType(Integer housingType) {
        this.housingType = housingType;
    }

    public Integer getHasScreenWindows() {
        return hasScreenWindows;
    }

    public void setHasScreenWindows(Integer hasScreenWindows) {
        this.hasScreenWindows = hasScreenWindows;
    }

    public String getHomeVisitVideo() {
        return homeVisitVideo;
    }

    public void setHomeVisitVideo(String homeVisitVideo) {
        this.homeVisitVideo = homeVisitVideo;
    }

    public String getExtraInfo() {
        return extraInfo;
    }

    public void setExtraInfo(String extraInfo) {
        this.extraInfo = extraInfo;
    }

    public Integer getStatus() {
        return status;
    }

    public void setStatus(Integer status) {
        this.status = status;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }

    public YgmUserSummary getApplicantSummary() {
        return applicantSummary;
    }

    public void setApplicantSummary(YgmUserSummary applicantSummary) {
        this.applicantSummary = applicantSummary;
    }

    public YgmAdoptionSummaryVo getAdoptionSummary() {
        return adoptionSummary;
    }

    public void setAdoptionSummary(YgmAdoptionSummaryVo adoptionSummary) {
        this.adoptionSummary = adoptionSummary;
    }
}
