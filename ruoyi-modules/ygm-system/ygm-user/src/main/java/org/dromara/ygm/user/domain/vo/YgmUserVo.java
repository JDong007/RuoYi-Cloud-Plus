package org.dromara.ygm.user.domain.vo;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class YgmUserVo {

    private Long id;

    private String userNo;

    private String phone;

    private String nickname;

    private String userType;

    private Integer status;

    private LocalDateTime lastLoginTime;

    private LocalDateTime createdAt;
}

