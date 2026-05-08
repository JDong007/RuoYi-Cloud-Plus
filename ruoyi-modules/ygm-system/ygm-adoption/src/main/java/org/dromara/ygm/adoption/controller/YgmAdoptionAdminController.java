package org.dromara.ygm.adoption.controller;

import cn.dev33.satoken.annotation.SaCheckPermission;
import jakarta.validation.Valid;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.web.core.BaseController;
import org.dromara.ygm.adoption.domain.bo.YgmAdoptionBo;
import org.dromara.ygm.adoption.domain.vo.YgmAdoptionVo;
import org.dromara.ygm.adoption.service.IYgmAdoptionAdminService;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Validated
@RestController
@RequestMapping("/adoption/listing")
public class YgmAdoptionAdminController extends BaseController {

    private final IYgmAdoptionAdminService adoptionAdminService;

    public YgmAdoptionAdminController(IYgmAdoptionAdminService adoptionAdminService) {
        this.adoptionAdminService = adoptionAdminService;
    }

    @SaCheckPermission("ygm:adoption:listing:list")
    @GetMapping("/list")
    public TableDataInfo<YgmAdoptionVo> list(@Valid YgmAdoptionBo bo, PageQuery pageQuery) {
        return adoptionAdminService.queryPageList(bo, pageQuery);
    }

    @SaCheckPermission("ygm:adoption:listing:query")
    @GetMapping("/{id}")
    public YgmAdoptionVo getInfo(@PathVariable("id") Long id) {
        return adoptionAdminService.queryById(id);
    }
}
