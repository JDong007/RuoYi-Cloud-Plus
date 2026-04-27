package org.dromara.ygm.mjs.controller;

import cn.dev33.satoken.annotation.SaCheckPermission;
import lombok.RequiredArgsConstructor;
import org.dromara.common.core.domain.R;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.web.core.BaseController;
import org.dromara.ygm.mjs.domain.bo.YgmCleanerBo;
import org.dromara.ygm.mjs.domain.bo.YgmCleanerStatusBo;
import org.dromara.ygm.mjs.domain.vo.YgmCleanerVo;
import org.dromara.ygm.mjs.service.IYgmCleanerAdminService;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/ygm/mjs")
public class YgmCleanerAdminController extends BaseController {

    private final IYgmCleanerAdminService ygmCleanerAdminService;

    @SaCheckPermission("ygm:mjs:list")
    @GetMapping("/list")
    public TableDataInfo<YgmCleanerVo> list(YgmCleanerBo bo, PageQuery pageQuery) {
        return ygmCleanerAdminService.selectPage(bo, pageQuery);
    }

    @SaCheckPermission("ygm:mjs:query")
    @GetMapping("/{cleanerId}")
    public R<YgmCleanerVo> detail(@PathVariable Long cleanerId) {
        return R.ok(ygmCleanerAdminService.selectById(cleanerId));
    }

    @SaCheckPermission("ygm:mjs:edit")
    @PutMapping("/changeStatus")
    public R<Void> changeStatus(@RequestBody YgmCleanerStatusBo bo) {
        return ygmCleanerAdminService.changeStatus(bo);
    }
}

