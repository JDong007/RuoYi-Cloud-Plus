package org.dromara.ygm.adoption.service;

import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.ygm.adoption.domain.bo.YgmAdoptionBo;
import org.dromara.ygm.adoption.domain.vo.YgmAdoptionVo;

public interface IYgmAdoptionAdminService {

    TableDataInfo<YgmAdoptionVo> queryPageList(YgmAdoptionBo bo, PageQuery pageQuery);

    YgmAdoptionVo queryById(Long id);
}
