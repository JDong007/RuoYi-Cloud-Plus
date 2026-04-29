package org.dromara.ygm.operation.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import org.dromara.common.core.utils.StringUtils;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.ygm.operation.domain.YgmLostCat;
import org.dromara.ygm.operation.domain.YgmLostCatClue;
import org.dromara.ygm.operation.domain.bo.YgmLostCatBo;
import org.dromara.ygm.operation.domain.vo.YgmLostCatClueVo;
import org.dromara.ygm.operation.domain.vo.YgmLostCatVo;
import org.dromara.ygm.operation.mapper.YgmLostCatClueMapper;
import org.dromara.ygm.operation.mapper.YgmLostCatMapper;
import org.dromara.ygm.operation.remote.YgmUserRemoteClient;
import org.dromara.ygm.operation.service.IYgmLostCatAdminService;
import org.dromara.ygm.user.api.model.YgmUserSummary;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class YgmLostCatAdminServiceImpl implements IYgmLostCatAdminService {

    private final YgmLostCatMapper lostCatMapper;
    private final YgmLostCatClueMapper lostCatClueMapper;
    private final YgmUserRemoteClient userRemoteClient;

    public YgmLostCatAdminServiceImpl(YgmLostCatMapper lostCatMapper, YgmLostCatClueMapper lostCatClueMapper, YgmUserRemoteClient userRemoteClient) {
        this.lostCatMapper = lostCatMapper;
        this.lostCatClueMapper = lostCatClueMapper;
        this.userRemoteClient = userRemoteClient;
    }

    @Override
    public TableDataInfo<YgmLostCatVo> queryPageList(YgmLostCatBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<YgmLostCat> lqw = new LambdaQueryWrapper<>();
        if (bo != null) {
            lqw.eq(bo.getStatus() != null, YgmLostCat::getStatus, bo.getStatus());
            lqw.like(StringUtils.isNotBlank(bo.getKeyword()), YgmLostCat::getTitle, bo.getKeyword());
            lqw.ge(bo.getStartTime() != null, YgmLostCat::getCreatedAt, bo.getStartTime());
            lqw.le(bo.getEndTime() != null, YgmLostCat::getCreatedAt, bo.getEndTime());
        }
        lqw.isNull(YgmLostCat::getDeletedAt);
        lqw.orderByDesc(YgmLostCat::getCreatedAt);

        IPage<YgmLostCat> page = lostCatMapper.selectPage(pageQuery.build(), lqw);
        return TableDataInfo.build(page.convert(this::toVo));
    }

    @Override
    public YgmLostCatVo queryById(Long id) {
        YgmLostCat entity = lostCatMapper.selectById(id);
        if (entity == null || entity.getDeletedAt() != null) {
            return null;
        }
        YgmLostCatVo vo = toVo(entity);

        // Load clues
        LambdaQueryWrapper<YgmLostCatClue> clueLqw = new LambdaQueryWrapper<>();
        clueLqw.eq(YgmLostCatClue::getLostCatId, id);
        clueLqw.orderByDesc(YgmLostCatClue::getCreatedAt);
        List<YgmLostCatClue> clues = lostCatClueMapper.selectList(clueLqw);
        vo.setClues(clues.stream().map(this::toClueVo).collect(Collectors.toList()));
        vo.setClueCount(vo.getClues().size());

        return vo;
    }

    private YgmLostCatVo toVo(YgmLostCat entity) {
        if (entity == null) {
            return null;
        }
        YgmLostCatVo vo = new YgmLostCatVo();
        vo.setId(entity.getId());
        vo.setUserId(entity.getUserId());
        vo.setTitle(entity.getTitle());
        vo.setDescription(entity.getDescription());
        vo.setPhotos(entity.getPhotos());
        vo.setLongitude(entity.getLongitude());
        vo.setLatitude(entity.getLatitude());
        vo.setRewardAmount(entity.getRewardAmount());
        vo.setStatus(entity.getStatus());
        vo.setWinnerClueId(entity.getWinnerClueId());
        vo.setCreatedAt(entity.getCreatedAt());
        vo.setUpdatedAt(entity.getUpdatedAt());

        // Fill publisher nickname
        if (entity.getUserId() != null) {
            YgmUserSummary summary = userRemoteClient.getSummaryById(entity.getUserId());
            if (summary != null) {
                vo.setPublisherNickname(summary.getNickname());
            }
        }

        return vo;
    }

    private YgmLostCatClueVo toClueVo(YgmLostCatClue entity) {
        if (entity == null) {
            return null;
        }
        YgmLostCatClueVo vo = new YgmLostCatClueVo();
        vo.setId(entity.getId());
        vo.setLostCatId(entity.getLostCatId());
        vo.setUserId(entity.getUserId());
        vo.setContent(entity.getContent());
        vo.setPhotos(entity.getPhotos());
        vo.setRewardPaid(entity.getRewardPaid());
        vo.setStatus(entity.getStatus());
        vo.setCreatedAt(entity.getCreatedAt());

        // Fill provider nickname
        if (entity.getUserId() != null) {
            YgmUserSummary summary = userRemoteClient.getSummaryById(entity.getUserId());
            if (summary != null) {
                vo.setProviderNickname(summary.getNickname());
            }
        }

        return vo;
    }
}
