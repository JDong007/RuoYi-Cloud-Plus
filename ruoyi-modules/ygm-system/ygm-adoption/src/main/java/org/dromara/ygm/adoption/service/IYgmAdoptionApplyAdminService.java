package org.dromara.ygm.adoption.service;

import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.ygm.adoption.domain.bo.YgmAdoptionApplyBo;
import org.dromara.ygm.adoption.domain.vo.YgmAdoptionApplyVo;

public interface IYgmAdoptionApplyAdminService {

    TableDataInfo<YgmAdoptionApplyVo> queryPageList(YgmAdoptionApplyBo bo, PageQuery pageQuery);

    YgmAdoptionApplyVo queryById(Long id);
}
