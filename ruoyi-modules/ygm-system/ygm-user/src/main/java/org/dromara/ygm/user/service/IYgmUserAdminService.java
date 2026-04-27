package org.dromara.ygm.user.service;

import org.dromara.common.core.domain.R;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.ygm.user.domain.bo.YgmUserBo;
import org.dromara.ygm.user.domain.bo.YgmUserStatusBo;
import org.dromara.ygm.user.domain.vo.YgmUserVo;

public interface IYgmUserAdminService {

    TableDataInfo<YgmUserVo> selectPage(YgmUserBo bo, PageQuery pageQuery);

    YgmUserVo selectById(Long userId);

    R<Void> changeStatus(YgmUserStatusBo bo);
}

