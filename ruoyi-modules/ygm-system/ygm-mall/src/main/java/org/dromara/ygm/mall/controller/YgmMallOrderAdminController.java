package org.dromara.ygm.mall.controller;

import cn.dev33.satoken.annotation.SaCheckPermission;
import jakarta.validation.Valid;
import org.dromara.common.core.domain.R;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.web.core.BaseController;
import org.dromara.ygm.mall.domain.bo.YgmMallOrderBo;
import org.dromara.ygm.mall.domain.bo.YgmMallOrderStatusBo;
import org.dromara.ygm.mall.domain.vo.YgmMallOrderVo;
import org.dromara.ygm.mall.service.IYgmMallOrderAdminService;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Validated
@RestController
@RequestMapping("/mall/order")
public class YgmMallOrderAdminController extends BaseController {

    private final IYgmMallOrderAdminService orderAdminService;

    public YgmMallOrderAdminController(IYgmMallOrderAdminService orderAdminService) {
        this.orderAdminService = orderAdminService;
    }

    @SaCheckPermission("ygm:mall:order:list")
    @GetMapping("/list")
    public TableDataInfo<YgmMallOrderVo> list(@Valid YgmMallOrderBo bo, PageQuery pageQuery) {
        return orderAdminService.queryPageList(bo, pageQuery);
    }

    @SaCheckPermission("ygm:mall:order:query")
    @GetMapping("/{id}")
    public YgmMallOrderVo getInfo(@PathVariable("id") Long id) {
        return orderAdminService.queryById(id);
    }

    @SaCheckPermission("ygm:mall:order:edit")
    @PostMapping("/changeStatus")
    public R<Void> changeStatus(@RequestBody YgmMallOrderStatusBo bo) {
        return toAjax(orderAdminService.updateStatus(bo));
    }
}

