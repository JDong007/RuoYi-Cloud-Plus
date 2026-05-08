package org.dromara.ygm.operation.service;

import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.ygm.operation.domain.bo.YgmEvaluationBo;
import org.dromara.ygm.operation.domain.vo.YgmEvaluationVo;

public interface IYgmEvaluationAdminService {

    TableDataInfo<YgmEvaluationVo> queryPageList(YgmEvaluationBo bo, PageQuery pageQuery);

    YgmEvaluationVo queryById(Long id);
}
