package org.dromara.ygm.social.controller;

import cn.dev33.satoken.annotation.SaCheckPermission;
import jakarta.validation.Valid;
import org.dromara.common.core.domain.R;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.web.core.BaseController;
import org.dromara.ygm.social.domain.bo.YgmMomentAuditBo;
import org.dromara.ygm.social.domain.bo.YgmMomentBo;
import org.dromara.ygm.social.domain.vo.YgmMomentVo;
import org.dromara.ygm.social.service.IYgmMomentAdminService;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Validated
@RestController
@RequestMapping("/social/moment")
public class YgmMomentAdminController extends BaseController {

    private final IYgmMomentAdminService momentAdminService;

    public YgmMomentAdminController(IYgmMomentAdminService momentAdminService) {
        this.momentAdminService = momentAdminService;
    }

    @SaCheckPermission("ygm:social:moment:list")
    @GetMapping("/list")
    public TableDataInfo<YgmMomentVo> list(@Valid YgmMomentBo bo, PageQuery pageQuery) {
        return momentAdminService.queryPageList(bo, pageQuery);
    }

    @SaCheckPermission("ygm:social:moment:query")
    @GetMapping("/{id}")
    public YgmMomentVo getInfo(@PathVariable("id") Long id) {
        return momentAdminService.queryById(id);
    }

    @SaCheckPermission("ygm:social:moment:audit")
    @PostMapping("/audit")
    public R<Void> audit(@RequestBody YgmMomentAuditBo bo) {
        return toAjax(momentAdminService.audit(bo));
    }
}

