package org.dromara.ygm.mjs.service;

import org.dromara.common.core.domain.R;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.ygm.mjs.domain.bo.YgmCleanerBo;
import org.dromara.ygm.mjs.domain.bo.YgmCleanerStatusBo;
import org.dromara.ygm.mjs.domain.vo.YgmCleanerVo;

public interface IYgmCleanerAdminService {

    TableDataInfo<YgmCleanerVo> selectPage(YgmCleanerBo bo, PageQuery pageQuery);

    YgmCleanerVo selectById(Long cleanerId);

    R<Void> changeStatus(YgmCleanerStatusBo bo);
}

