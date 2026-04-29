package org.dromara.ygm.operation.domain.vo;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class YgmEvaluationVo {

    private Long id;
    private Long orderId;
    private Long evaluatorId;
    private String evaluatorNickname;
    private Long evaluateeId;
    private String evaluateeNickname;
    private Integer evaluatorType;
    private Integer serviceQuality;
    private Integer punctuality;
    private Integer professionalism;
    private Integer careAttitude;
    private Integer videoRecord;
    private Integer communication;
    private Integer environment;
    private Integer descriptionMatch;
    private Integer friendliness;
    private BigDecimal overallRating;
    private String content;
    private String tags;
    private String photos;
    private Integer isAnonymous;
    private String replyContent;
    private LocalDateTime replyTime;
    private String appealReason;
    private Integer appealStatus;
    private String orderNo;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Long getOrderId() { return orderId; }
    public void setOrderId(Long orderId) { this.orderId = orderId; }

    public Long getEvaluatorId() { return evaluatorId; }
    public void setEvaluatorId(Long evaluatorId) { this.evaluatorId = evaluatorId; }

    public String getEvaluatorNickname() { return evaluatorNickname; }
    public void setEvaluatorNickname(String evaluatorNickname) { this.evaluatorNickname = evaluatorNickname; }

    public Long getEvaluateeId() { return evaluateeId; }
    public void setEvaluateeId(Long evaluateeId) { this.evaluateeId = evaluateeId; }

    public String getEvaluateeNickname() { return evaluateeNickname; }
    public void setEvaluateeNickname(String evaluateeNickname) { this.evaluateeNickname = evaluateeNickname; }

    public Integer getEvaluatorType() { return evaluatorType; }
    public void setEvaluatorType(Integer evaluatorType) { this.evaluatorType = evaluatorType; }

    public Integer getServiceQuality() { return serviceQuality; }
    public void setServiceQuality(Integer serviceQuality) { this.serviceQuality = serviceQuality; }

    public Integer getPunctuality() { return punctuality; }
    public void setPunctuality(Integer punctuality) { this.punctuality = punctuality; }

    public Integer getProfessionalism() { return professionalism; }
    public void setProfessionalism(Integer professionalism) { this.professionalism = professionalism; }

    public Integer getCareAttitude() { return careAttitude; }
    public void setCareAttitude(Integer careAttitude) { this.careAttitude = careAttitude; }

    public Integer getVideoRecord() { return videoRecord; }
    public void setVideoRecord(Integer videoRecord) { this.videoRecord = videoRecord; }

    public Integer getCommunication() { return communication; }
    public void setCommunication(Integer communication) { this.communication = communication; }

    public Integer getEnvironment() { return environment; }
    public void setEnvironment(Integer environment) { this.environment = environment; }

    public Integer getDescriptionMatch() { return descriptionMatch; }
    public void setDescriptionMatch(Integer descriptionMatch) { this.descriptionMatch = descriptionMatch; }

    public Integer getFriendliness() { return friendliness; }
    public void setFriendliness(Integer friendliness) { this.friendliness = friendliness; }

    public BigDecimal getOverallRating() { return overallRating; }
    public void setOverallRating(BigDecimal overallRating) { this.overallRating = overallRating; }

    public String getContent() { return content; }
    public void setContent(String content) { this.content = content; }

    public String getTags() { return tags; }
    public void setTags(String tags) { this.tags = tags; }

    public String getPhotos() { return photos; }
    public void setPhotos(String photos) { this.photos = photos; }

    public Integer getIsAnonymous() { return isAnonymous; }
    public void setIsAnonymous(Integer isAnonymous) { this.isAnonymous = isAnonymous; }

    public String getReplyContent() { return replyContent; }
    public void setReplyContent(String replyContent) { this.replyContent = replyContent; }

    public LocalDateTime getReplyTime() { return replyTime; }
    public void setReplyTime(LocalDateTime replyTime) { this.replyTime = replyTime; }

    public String getAppealReason() { return appealReason; }
    public void setAppealReason(String appealReason) { this.appealReason = appealReason; }

    public Integer getAppealStatus() { return appealStatus; }
    public void setAppealStatus(Integer appealStatus) { this.appealStatus = appealStatus; }

    public String getOrderNo() { return orderNo; }
    public void setOrderNo(String orderNo) { this.orderNo = orderNo; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }

    public LocalDateTime getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; }
}
