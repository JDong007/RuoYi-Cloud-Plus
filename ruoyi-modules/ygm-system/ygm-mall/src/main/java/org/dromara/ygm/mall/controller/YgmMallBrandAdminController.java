package org.dromara.ygm.mall.controller;

import cn.dev33.satoken.annotation.SaCheckPermission;
import jakarta.validation.Valid;
import org.dromara.common.core.domain.R;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.web.core.BaseController;
import org.dromara.ygm.mall.domain.bo.YgmMallBrandBo;
import org.dromara.ygm.mall.domain.vo.YgmMallBrandVo;
import org.dromara.ygm.mall.service.IYgmMallBrandAdminService;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Validated
@RestController
@RequestMapping("/mall/brand")
public class YgmMallBrandAdminController extends BaseController {

    private final IYgmMallBrandAdminService brandAdminService;

    public YgmMallBrandAdminController(IYgmMallBrandAdminService brandAdminService) {
        this.brandAdminService = brandAdminService;
    }

    @SaCheckPermission("ygm:mall:brand:list")
    @GetMapping("/list")
    public TableDataInfo<YgmMallBrandVo> list(@Valid YgmMallBrandBo bo, PageQuery pageQuery) {
        return brandAdminService.queryPageList(bo, pageQuery);
    }

    @SaCheckPermission("ygm:mall:brand:query")
    @GetMapping("/{id}")
    public YgmMallBrandVo getInfo(@PathVariable("id") Long id) {
        return brandAdminService.queryById(id);
    }

    @SaCheckPermission("ygm:mall:brand:add")
    @PostMapping("/create")
    public R<Void> create(@RequestBody YgmMallBrandBo bo) {
        return toAjax(brandAdminService.insert(bo));
    }

    @SaCheckPermission("ygm:mall:brand:edit")
    @PostMapping("/update")
    public R<Void> update(@RequestBody YgmMallBrandBo bo) {
        return toAjax(brandAdminService.update(bo));
    }

    @SaCheckPermission("ygm:mall:brand:remove")
    @PostMapping("/delete")
    public R<Void> delete(@RequestBody Long[] ids) {
        return toAjax(brandAdminService.deleteByIds(ids));
    }
}
