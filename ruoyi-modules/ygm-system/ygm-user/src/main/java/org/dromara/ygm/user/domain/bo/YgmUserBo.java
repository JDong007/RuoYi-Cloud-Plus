package org.dromara.ygm.user.domain.bo;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class YgmUserBo {

    private Long id;

    private String phone;

    /**
     * 0禁用 1正常 2黑名单
     */
    private Integer status;

    /**
     * 1铲屎官 2喵洁士 3双重身份
     */
    private String userType;

    private LocalDateTime createdAtBegin;

    private LocalDateTime createdAtEnd;
}

