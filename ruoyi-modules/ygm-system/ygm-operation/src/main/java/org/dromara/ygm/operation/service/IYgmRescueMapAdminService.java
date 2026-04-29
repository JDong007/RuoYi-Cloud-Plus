package org.dromara.ygm.operation.service;

import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.ygm.operation.domain.bo.YgmFeedingPointBo;
import org.dromara.ygm.operation.domain.vo.YgmFeedingPointVo;

import java.util.List;

public interface IYgmRescueMapAdminService {

    TableDataInfo<YgmFeedingPointVo> queryPageList(YgmFeedingPointBo bo, PageQuery pageQuery);

    List<YgmFeedingPointVo> queryMapList(YgmFeedingPointBo bo);

    YgmFeedingPointVo queryById(Long id);
}
