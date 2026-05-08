package org.dromara.ygm.operation.controller;

import cn.dev33.satoken.annotation.SaCheckPermission;
import org.dromara.common.core.domain.R;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.web.core.BaseController;
import org.dromara.ygm.operation.domain.bo.YgmFeedingPointBo;
import org.dromara.ygm.operation.domain.vo.YgmFeedingPointVo;
import org.dromara.ygm.operation.service.IYgmRescueMapAdminService;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@Validated
@RestController
@RequestMapping("/operation/rescue")
public class YgmRescueMapAdminController extends BaseController {

    private final IYgmRescueMapAdminService rescueMapAdminService;

    public YgmRescueMapAdminController(IYgmRescueMapAdminService rescueMapAdminService) {
        this.rescueMapAdminService = rescueMapAdminService;
    }

    @SaCheckPermission("ygm:operation:rescue:list")
    @GetMapping("/list")
    public TableDataInfo<YgmFeedingPointVo> list(YgmFeedingPointBo bo, PageQuery pageQuery) {
        return rescueMapAdminService.queryPageList(bo, pageQuery);
    }

    @SaCheckPermission("ygm:operation:rescue:list")
    @GetMapping("/map")
    public R<List<YgmFeedingPointVo>> mapList(YgmFeedingPointBo bo) {
        return R.ok(rescueMapAdminService.queryMapList(bo));
    }

    @SaCheckPermission("ygm:operation:rescue:query")
    @GetMapping("/{id}")
    public R<YgmFeedingPointVo> getInfo(@PathVariable("id") Long id) {
        return R.ok(rescueMapAdminService.queryById(id));
    }
}
