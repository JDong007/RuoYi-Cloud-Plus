package org.dromara.ygm.mjs.domain.bo;

import lombok.Data;

@Data
public class YgmCleanerBo {

    private Long cleanerId;

    private String mjsNo;

    private Integer applyStatus;

    private Integer status;

    private Integer level;

    private Long userId;

    private String phone;
}

