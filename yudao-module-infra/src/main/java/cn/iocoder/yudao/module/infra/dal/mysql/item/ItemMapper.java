package cn.iocoder.yudao.module.infra.dal.mysql.item;

import java.util.*;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.module.infra.dal.dataobject.item.ItemDO;
import org.apache.ibatis.annotations.Mapper;
import cn.iocoder.yudao.module.infra.controller.admin.item.vo.*;

/**
 * 物品 Mapper
 *
 * @author 芋道源码
 */
@Mapper
public interface ItemMapper extends BaseMapperX<ItemDO> {

    default PageResult<ItemDO> selectPage(ItemPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<ItemDO>()
                .likeIfPresent(ItemDO::getName, reqVO.getName())
                .eqIfPresent(ItemDO::getCategory, reqVO.getCategory())
                .eqIfPresent(ItemDO::getPrice, reqVO.getPrice())
                .eqIfPresent(ItemDO::getStock, reqVO.getStock())
                .eqIfPresent(ItemDO::getImageUrl, reqVO.getImageUrl())
                .eqIfPresent(ItemDO::getDescription, reqVO.getDescription())
                .eqIfPresent(ItemDO::getStatus, reqVO.getStatus())
                .betweenIfPresent(ItemDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(ItemDO::getId));
    }

}