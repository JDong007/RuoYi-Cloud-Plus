package org.dromara.ygm.operation.domain.vo;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

public class YgmLostCatVo {

    private Long id;
    private Long userId;
    private String publisherNickname;
    private String title;
    private String description;
    private String photos;
    private BigDecimal longitude;
    private BigDecimal latitude;
    private BigDecimal rewardAmount;
    private Integer status;
    private Long winnerClueId;
    private Integer clueCount;
    private List<YgmLostCatClueVo> clues;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Long getUserId() { return userId; }
    public void setUserId(Long userId) { this.userId = userId; }

    public String getPublisherNickname() { return publisherNickname; }
    public void setPublisherNickname(String publisherNickname) { this.publisherNickname = publisherNickname; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getPhotos() { return photos; }
    public void setPhotos(String photos) { this.photos = photos; }

    public BigDecimal getLongitude() { return longitude; }
    public void setLongitude(BigDecimal longitude) { this.longitude = longitude; }

    public BigDecimal getLatitude() { return latitude; }
    public void setLatitude(BigDecimal latitude) { this.latitude = latitude; }

    public BigDecimal getRewardAmount() { return rewardAmount; }
    public void setRewardAmount(BigDecimal rewardAmount) { this.rewardAmount = rewardAmount; }

    public Integer getStatus() { return status; }
    public void setStatus(Integer status) { this.status = status; }

    public Long getWinnerClueId() { return winnerClueId; }
    public void setWinnerClueId(Long winnerClueId) { this.winnerClueId = winnerClueId; }

    public Integer getClueCount() { return clueCount; }
    public void setClueCount(Integer clueCount) { this.clueCount = clueCount; }

    public List<YgmLostCatClueVo> getClues() { return clues; }
    public void setClues(List<YgmLostCatClueVo> clues) { this.clues = clues; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }

    public LocalDateTime getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; }
}
