package cn.iocoder.yudao.module.infra.dal.dataobject.item;

import lombok.*;
import java.util.*;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import com.baomidou.mybatisplus.annotation.*;
import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;

/**
 * 物品 DO
 *
 * @author 芋道源码
 */
@TableName("admin_item")
@KeySequence("admin_item_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ItemDO extends BaseDO {

    /**
     * 物品编号
     */
    @TableId
    private Long id;
    /**
     * 名称
     */
    private String name;
    /**
     * 分类
     */
    private String category;
    /**
     * 单价，单位：分
     */
    private Integer price;
    /**
     * 库存
     */
    private Integer stock;
    /**
     * 图片地址
     */
    private String imageUrl;
    /**
     * 描述
     */
    private String description;
    /**
     * 状态：0下架，1上架
     */
    private Integer status;


}