package org.dromara.ygm.mall.service;

import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.ygm.mall.domain.bo.YgmMallCategoryBo;
import org.dromara.ygm.mall.domain.vo.YgmMallCategoryVo;

public interface IYgmMallCategoryAdminService {

    TableDataInfo<YgmMallCategoryVo> queryPageList(YgmMallCategoryBo bo, PageQuery pageQuery);

    YgmMallCategoryVo queryById(Long id);

    boolean insert(YgmMallCategoryBo bo);

    boolean update(YgmMallCategoryBo bo);

    boolean deleteByIds(Long[] ids);
}

