package org.dromara.ygm.mall.controller;

import jakarta.validation.Valid;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.web.core.BaseController;
import org.dromara.ygm.mall.domain.bo.YgmMallCategoryBo;
import org.dromara.ygm.mall.domain.vo.YgmMallCategoryVo;
import org.dromara.ygm.mall.service.IYgmMallCategoryAdminService;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import cn.dev33.satoken.annotation.SaCheckPermission;

@Validated
@RestController
@RequestMapping("/ygm/mall/category")
public class YgmMallCategoryAdminController extends BaseController {

    private final IYgmMallCategoryAdminService categoryAdminService;

    public YgmMallCategoryAdminController(IYgmMallCategoryAdminService categoryAdminService) {
        this.categoryAdminService = categoryAdminService;
    }

    @SaCheckPermission("ygm:mall:category:list")
    @GetMapping("/list")
    public TableDataInfo<YgmMallCategoryVo> list(@Valid YgmMallCategoryBo bo, PageQuery pageQuery) {
        return categoryAdminService.queryPageList(bo, pageQuery);
    }

    @SaCheckPermission("ygm:mall:category:query")
    @GetMapping("/{id}")
    public YgmMallCategoryVo getInfo(@PathVariable("id") Long id) {
        return categoryAdminService.queryById(id);
    }
}

