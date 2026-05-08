package org.dromara.ygm.operation.controller;

import cn.dev33.satoken.annotation.SaCheckPermission;
import org.dromara.common.core.domain.R;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.web.core.BaseController;
import org.dromara.ygm.operation.domain.bo.YgmAiScoreBo;
import org.dromara.ygm.operation.domain.vo.YgmAiScoreVo;
import org.dromara.ygm.operation.service.IYgmAiScoreAdminService;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Validated
@RestController
@RequestMapping("/operation/ai-score")
public class YgmAiScoreAdminController extends BaseController {

    private final IYgmAiScoreAdminService aiScoreAdminService;

    public YgmAiScoreAdminController(IYgmAiScoreAdminService aiScoreAdminService) {
        this.aiScoreAdminService = aiScoreAdminService;
    }

    @SaCheckPermission("ygm:operation:aiScore:list")
    @GetMapping("/list")
    public TableDataInfo<YgmAiScoreVo> list(YgmAiScoreBo bo, PageQuery pageQuery) {
        return aiScoreAdminService.queryPageList(bo, pageQuery);
    }

    @SaCheckPermission("ygm:operation:aiScore:query")
    @GetMapping("/{id}")
    public R<YgmAiScoreVo> getInfo(@PathVariable("id") Long id) {
        return R.ok(aiScoreAdminService.queryById(id));
    }
}
