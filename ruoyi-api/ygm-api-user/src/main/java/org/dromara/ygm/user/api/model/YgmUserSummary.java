package org.dromara.ygm.user.api.model;

import java.io.Serial;
import java.io.Serializable;

/**
 * 约个喵用户摘要信息（跨模块使用）
 */
public class YgmUserSummary implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    private Long userId;

    private String phone;

    private String nickname;

    /**
     * 0禁用 1正常 2黑名单
     */
    private Integer status;

    /**
     * 1铲屎官 2喵洁士 3双重身份
     */
    private String userType;

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getNickname() {
        return nickname;
    }

    public void setNickname(String nickname) {
        this.nickname = nickname;
    }

    public Integer getStatus() {
        return status;
    }

    public void setStatus(Integer status) {
        this.status = status;
    }

    public String getUserType() {
        return userType;
    }

    public void setUserType(String userType) {
        this.userType = userType;
    }
}

