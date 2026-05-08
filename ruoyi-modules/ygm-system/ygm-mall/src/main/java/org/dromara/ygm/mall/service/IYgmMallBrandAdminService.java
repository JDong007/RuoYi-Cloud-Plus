package org.dromara.ygm.mall.service;

import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.ygm.mall.domain.bo.YgmMallBrandBo;
import org.dromara.ygm.mall.domain.vo.YgmMallBrandVo;

public interface IYgmMallBrandAdminService {

    TableDataInfo<YgmMallBrandVo> queryPageList(YgmMallBrandBo bo, PageQuery pageQuery);

    YgmMallBrandVo queryById(Long id);

    boolean insert(YgmMallBrandBo bo);

    boolean update(YgmMallBrandBo bo);

    boolean deleteByIds(Long[] ids);
}
