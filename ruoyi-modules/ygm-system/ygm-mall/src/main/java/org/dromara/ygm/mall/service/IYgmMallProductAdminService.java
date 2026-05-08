package org.dromara.ygm.mall.service;

import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.ygm.mall.domain.bo.YgmMallProductBo;
import org.dromara.ygm.mall.domain.bo.YgmMallProductStatusBo;
import org.dromara.ygm.mall.domain.vo.YgmMallProductVo;

public interface IYgmMallProductAdminService {

    TableDataInfo<YgmMallProductVo> queryPageList(YgmMallProductBo bo, PageQuery pageQuery);

    YgmMallProductVo queryById(Long id);

    boolean changeStatus(YgmMallProductStatusBo bo);

    boolean insert(YgmMallProductBo bo);

    boolean update(YgmMallProductBo bo);

    boolean deleteByIds(Long[] ids);

    boolean batchChangeStatus(Long[] productIds, Integer status);
}

