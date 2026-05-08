package org.dromara.ygm.operation.domain.vo;

import java.time.LocalDateTime;

public class YgmLostCatClueVo {

    private Long id;
    private Long lostCatId;
    private Long userId;
    private String providerNickname;
    private String content;
    private String photos;
    private Integer rewardPaid;
    private Integer status;
    private LocalDateTime createdAt;

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Long getLostCatId() { return lostCatId; }
    public void setLostCatId(Long lostCatId) { this.lostCatId = lostCatId; }

    public Long getUserId() { return userId; }
    public void setUserId(Long userId) { this.userId = userId; }

    public String getProviderNickname() { return providerNickname; }
    public void setProviderNickname(String providerNickname) { this.providerNickname = providerNickname; }

    public String getContent() { return content; }
    public void setContent(String content) { this.content = content; }

    public String getPhotos() { return photos; }
    public void setPhotos(String photos) { this.photos = photos; }

    public Integer getRewardPaid() { return rewardPaid; }
    public void setRewardPaid(Integer rewardPaid) { this.rewardPaid = rewardPaid; }

    public Integer getStatus() { return status; }
    public void setStatus(Integer status) { this.status = status; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
}
