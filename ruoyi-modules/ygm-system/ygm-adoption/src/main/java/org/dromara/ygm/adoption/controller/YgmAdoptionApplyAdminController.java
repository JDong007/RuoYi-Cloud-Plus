package org.dromara.ygm.adoption.controller;

import cn.dev33.satoken.annotation.SaCheckPermission;
import jakarta.validation.Valid;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.web.core.BaseController;
import org.dromara.ygm.adoption.domain.bo.YgmAdoptionApplyBo;
import org.dromara.ygm.adoption.domain.vo.YgmAdoptionApplyVo;
import org.dromara.ygm.adoption.service.IYgmAdoptionApplyAdminService;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Validated
@RestController
@RequestMapping("/adoption/apply")
public class YgmAdoptionApplyAdminController extends BaseController {

    private final IYgmAdoptionApplyAdminService applyAdminService;

    public YgmAdoptionApplyAdminController(IYgmAdoptionApplyAdminService applyAdminService) {
        this.applyAdminService = applyAdminService;
    }

    @SaCheckPermission("ygm:adoption:apply:list")
    @GetMapping("/list")
    public TableDataInfo<YgmAdoptionApplyVo> list(@Valid YgmAdoptionApplyBo bo, PageQuery pageQuery) {
        return applyAdminService.queryPageList(bo, pageQuery);
    }

    @SaCheckPermission("ygm:adoption:apply:query")
    @GetMapping("/{id}")
    public YgmAdoptionApplyVo getInfo(@PathVariable("id") Long id) {
        return applyAdminService.queryById(id);
    }
}
