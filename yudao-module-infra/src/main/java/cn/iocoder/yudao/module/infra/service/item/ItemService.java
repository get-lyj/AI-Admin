package cn.iocoder.yudao.module.infra.service.item;

import java.util.*;
import javax.validation.*;
import cn.iocoder.yudao.module.infra.controller.admin.item.vo.*;
import cn.iocoder.yudao.module.infra.dal.dataobject.item.ItemDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.pojo.PageParam;

/**
 * 物品 Service 接口
 *
 * @author 芋道源码
 */
public interface ItemService {

    /**
     * 创建物品
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createItem(@Valid ItemSaveReqVO createReqVO);

    /**
     * 更新物品
     *
     * @param updateReqVO 更新信息
     */
    void updateItem(@Valid ItemSaveReqVO updateReqVO);

    /**
     * 删除物品
     *
     * @param id 编号
     */
    void deleteItem(Long id);

    /**
    * 批量删除物品
    *
    * @param ids 编号
    */
    void deleteItemList(List<Long> ids);

    /**
     * 获得物品
     *
     * @param id 编号
     * @return 物品
     */
    ItemDO getItem(Long id);

    /**
     * 获得物品分页
     *
     * @param pageReqVO 分页查询
     * @return 物品分页
     */
    PageResult<ItemDO> getItemPage(ItemPageReqVO pageReqVO);

}