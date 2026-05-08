package org.dromara.ygm.operation.service;

import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.ygm.operation.domain.bo.YgmAiScoreBo;
import org.dromara.ygm.operation.domain.vo.YgmAiScoreVo;

public interface IYgmAiScoreAdminService {

    TableDataInfo<YgmAiScoreVo> queryPageList(YgmAiScoreBo bo, PageQuery pageQuery);

    YgmAiScoreVo queryById(Long id);
}
