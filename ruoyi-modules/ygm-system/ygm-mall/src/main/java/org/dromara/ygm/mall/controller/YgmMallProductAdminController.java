package org.dromara.ygm.mall.controller;

import jakarta.validation.Valid;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.web.core.BaseController;
import org.dromara.common.web.core.domain.R;
import org.dromara.ygm.mall.domain.bo.YgmMallProductBo;
import org.dromara.ygm.mall.domain.bo.YgmMallProductStatusBo;
import org.dromara.ygm.mall.domain.vo.YgmMallProductVo;
import org.dromara.ygm.mall.service.IYgmMallProductAdminService;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import cn.dev33.satoken.annotation.SaCheckPermission;

@Validated
@RestController
@RequestMapping("/ygm/mall/product")
public class YgmMallProductAdminController extends BaseController {

    private final IYgmMallProductAdminService productAdminService;

    public YgmMallProductAdminController(IYgmMallProductAdminService productAdminService) {
        this.productAdminService = productAdminService;
    }

    @SaCheckPermission("ygm:mall:product:list")
    @GetMapping("/list")
    public TableDataInfo<YgmMallProductVo> list(@Valid YgmMallProductBo bo, PageQuery pageQuery) {
        return productAdminService.queryPageList(bo, pageQuery);
    }

    @SaCheckPermission("ygm:mall:product:query")
    @GetMapping("/{id}")
    public YgmMallProductVo getInfo(@PathVariable("id") Long id) {
        return productAdminService.queryById(id);
    }

    @SaCheckPermission("ygm:mall:product:edit")
    @PostMapping("/changeStatus")
    public R<Void> changeStatus(@RequestBody YgmMallProductStatusBo bo) {
        return toAjax(productAdminService.changeStatus(bo));
    }
}

