package org.dromara.ygm.operation.controller;

import cn.dev33.satoken.annotation.SaCheckPermission;
import org.dromara.common.core.domain.R;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.web.core.BaseController;
import org.dromara.ygm.operation.domain.bo.YgmEvaluationBo;
import org.dromara.ygm.operation.domain.vo.YgmEvaluationVo;
import org.dromara.ygm.operation.service.IYgmEvaluationAdminService;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Validated
@RestController
@RequestMapping("/operation/evaluation")
public class YgmEvaluationAdminController extends BaseController {

    private final IYgmEvaluationAdminService evaluationAdminService;

    public YgmEvaluationAdminController(IYgmEvaluationAdminService evaluationAdminService) {
        this.evaluationAdminService = evaluationAdminService;
    }

    @SaCheckPermission("ygm:operation:evaluation:list")
    @GetMapping("/list")
    public TableDataInfo<YgmEvaluationVo> list(YgmEvaluationBo bo, PageQuery pageQuery) {
        return evaluationAdminService.queryPageList(bo, pageQuery);
    }

    @SaCheckPermission("ygm:operation:evaluation:query")
    @GetMapping("/{id}")
    public R<YgmEvaluationVo> getInfo(@PathVariable("id") Long id) {
        return R.ok(evaluationAdminService.queryById(id));
    }
}
