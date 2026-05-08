package org.dromara.ygm.social.service;

import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.ygm.social.domain.bo.YgmMomentAuditBo;
import org.dromara.ygm.social.domain.bo.YgmMomentBo;
import org.dromara.ygm.social.domain.vo.YgmMomentVo;

public interface IYgmMomentAdminService {

    TableDataInfo<YgmMomentVo> queryPageList(YgmMomentBo bo, PageQuery pageQuery);

    YgmMomentVo queryById(Long id);

    boolean audit(YgmMomentAuditBo bo);
}

