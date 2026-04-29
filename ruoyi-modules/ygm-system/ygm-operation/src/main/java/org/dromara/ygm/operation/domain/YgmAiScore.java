package org.dromara.ygm.operation.domain;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;

import java.time.LocalDateTime;

@TableName("ygm_ai_score")
public class YgmAiScore {

    @TableId
    private Long id;

    private Long userId;

    private Long catId;

    private String photoUrl;

    private Integer appearanceScore;

    private Integer cutenessScore;

    private Integer healthScore;

    private Integer activityScore;

    private Integer overallScore;

    private String breedRankHint;

    private String reportCardUrl;

    private String compareResult;

    private LocalDateTime createdAt;

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Long getUserId() { return userId; }
    public void setUserId(Long userId) { this.userId = userId; }

    public Long getCatId() { return catId; }
    public void setCatId(Long catId) { this.catId = catId; }

    public String getPhotoUrl() { return photoUrl; }
    public void setPhotoUrl(String photoUrl) { this.photoUrl = photoUrl; }

    public Integer getAppearanceScore() { return appearanceScore; }
    public void setAppearanceScore(Integer appearanceScore) { this.appearanceScore = appearanceScore; }

    public Integer getCutenessScore() { return cutenessScore; }
    public void setCutenessScore(Integer cutenessScore) { this.cutenessScore = cutenessScore; }

    public Integer getHealthScore() { return healthScore; }
    public void setHealthScore(Integer healthScore) { this.healthScore = healthScore; }

    public Integer getActivityScore() { return activityScore; }
    public void setActivityScore(Integer activityScore) { this.activityScore = activityScore; }

    public Integer getOverallScore() { return overallScore; }
    public void setOverallScore(Integer overallScore) { this.overallScore = overallScore; }

    public String getBreedRankHint() { return breedRankHint; }
    public void setBreedRankHint(String breedRankHint) { this.breedRankHint = breedRankHint; }

    public String getReportCardUrl() { return reportCardUrl; }
    public void setReportCardUrl(String reportCardUrl) { this.reportCardUrl = reportCardUrl; }

    public String getCompareResult() { return compareResult; }
    public void setCompareResult(String compareResult) { this.compareResult = compareResult; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
}
