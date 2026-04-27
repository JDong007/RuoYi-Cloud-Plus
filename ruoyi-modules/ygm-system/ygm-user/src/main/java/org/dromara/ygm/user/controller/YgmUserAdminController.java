package org.dromara.ygm.user.controller;

import cn.dev33.satoken.annotation.SaCheckPermission;
import lombok.RequiredArgsConstructor;
import org.dromara.common.core.domain.R;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.web.core.BaseController;
import org.dromara.ygm.user.domain.bo.YgmUserBo;
import org.dromara.ygm.user.domain.bo.YgmUserStatusBo;
import org.dromara.ygm.user.domain.vo.YgmUserVo;
import org.dromara.ygm.user.service.IYgmUserAdminService;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/ygm/user")
public class YgmUserAdminController extends BaseController {

    private final IYgmUserAdminService ygmUserAdminService;

    @SaCheckPermission("ygm:user:list")
    @GetMapping("/list")
    public TableDataInfo<YgmUserVo> list(YgmUserBo bo, PageQuery pageQuery) {
        return ygmUserAdminService.selectPage(bo, pageQuery);
    }

    @SaCheckPermission("ygm:user:query")
    @GetMapping("/{userId}")
    public R<YgmUserVo> detail(@PathVariable Long userId) {
        return R.ok(ygmUserAdminService.selectById(userId));
    }

    @SaCheckPermission("ygm:user:edit")
    @PutMapping("/changeStatus")
    public R<Void> changeStatus(@RequestBody YgmUserStatusBo bo) {
        return ygmUserAdminService.changeStatus(bo);
    }
}

