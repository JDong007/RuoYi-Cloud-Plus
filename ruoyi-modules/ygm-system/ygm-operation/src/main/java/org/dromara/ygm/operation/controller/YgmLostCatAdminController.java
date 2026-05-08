package org.dromara.ygm.operation.controller;

import cn.dev33.satoken.annotation.SaCheckPermission;
import org.dromara.common.core.domain.R;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.web.core.BaseController;
import org.dromara.ygm.operation.domain.bo.YgmLostCatBo;
import org.dromara.ygm.operation.domain.vo.YgmLostCatVo;
import org.dromara.ygm.operation.service.IYgmLostCatAdminService;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Validated
@RestController
@RequestMapping("/operation/lost-cat")
public class YgmLostCatAdminController extends BaseController {

    private final IYgmLostCatAdminService lostCatAdminService;

    public YgmLostCatAdminController(IYgmLostCatAdminService lostCatAdminService) {
        this.lostCatAdminService = lostCatAdminService;
    }

    @SaCheckPermission("ygm:operation:lostCat:list")
    @GetMapping("/list")
    public TableDataInfo<YgmLostCatVo> list(YgmLostCatBo bo, PageQuery pageQuery) {
        return lostCatAdminService.queryPageList(bo, pageQuery);
    }

    @SaCheckPermission("ygm:operation:lostCat:query")
    @GetMapping("/{id}")
    public R<YgmLostCatVo> getInfo(@PathVariable("id") Long id) {
        return R.ok(lostCatAdminService.queryById(id));
    }
}
