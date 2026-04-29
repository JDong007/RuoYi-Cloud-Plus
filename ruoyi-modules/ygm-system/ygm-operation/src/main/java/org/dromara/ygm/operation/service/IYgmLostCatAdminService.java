package org.dromara.ygm.operation.service;

import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.ygm.operation.domain.bo.YgmLostCatBo;
import org.dromara.ygm.operation.domain.vo.YgmLostCatVo;

public interface IYgmLostCatAdminService {

    TableDataInfo<YgmLostCatVo> queryPageList(YgmLostCatBo bo, PageQuery pageQuery);

    YgmLostCatVo queryById(Long id);
}
