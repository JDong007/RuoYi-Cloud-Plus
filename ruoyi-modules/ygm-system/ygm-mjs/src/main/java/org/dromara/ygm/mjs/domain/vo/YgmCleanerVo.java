package org.dromara.ygm.mjs.domain.vo;

import lombok.Data;
import org.dromara.ygm.user.api.model.YgmUserSummary;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
public class YgmCleanerVo {

    private Long cleanerId;

    private Long userId;

    private String mjsNo;

    private Integer applyStatus;

    private Integer status;

    private Integer level;

    private BigDecimal rating;

    private Integer totalOrders;

    private LocalDateTime createdAt;

    /**
     * 关联用户摘要（跨模块读取）
     */
    private YgmUserSummary userSummary;
}

