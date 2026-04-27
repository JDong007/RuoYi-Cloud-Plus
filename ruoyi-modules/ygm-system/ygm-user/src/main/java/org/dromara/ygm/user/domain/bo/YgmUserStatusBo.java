package org.dromara.ygm.user.domain.bo;

import lombok.Data;

@Data
public class YgmUserStatusBo {

    private Long userId;

    /**
     * 0禁用 1正常 2黑名单
     */
    private Integer status;

    private String reason;
}

