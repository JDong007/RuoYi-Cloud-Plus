package org.dromara.ygm.mjs.domain.bo;

import lombok.Data;

@Data
public class YgmCleanerStatusBo {

    private Long cleanerId;

    private Integer status;

    private Integer applyStatus;

    private String reason;
}

