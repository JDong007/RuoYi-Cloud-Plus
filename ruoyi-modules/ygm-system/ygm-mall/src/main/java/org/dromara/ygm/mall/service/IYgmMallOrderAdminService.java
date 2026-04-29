package org.dromara.ygm.mall.service;

import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.ygm.mall.domain.bo.YgmMallOrderBo;
import org.dromara.ygm.mall.domain.bo.YgmMallOrderStatusBo;
import org.dromara.ygm.mall.domain.vo.YgmMallOrderVo;

public interface IYgmMallOrderAdminService {

    TableDataInfo<YgmMallOrderVo> queryPageList(YgmMallOrderBo bo, PageQuery pageQuery);

    YgmMallOrderVo queryById(Long id);

    boolean updateStatus(YgmMallOrderStatusBo bo);
}

