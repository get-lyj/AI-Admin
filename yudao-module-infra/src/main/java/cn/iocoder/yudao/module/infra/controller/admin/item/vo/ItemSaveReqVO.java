package cn.iocoder.yudao.module.infra.controller.admin.item.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import javax.validation.constraints.*;

@Schema(description = "管理后台 - 物品新增/修改 Request VO")
@Data
public class ItemSaveReqVO {

    @Schema(description = "物品编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "22146")
    private Long id;

    @Schema(description = "名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "李四")
    @NotEmpty(message = "名称不能为空")
    private String name;

    @Schema(description = "分类", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "分类不能为空")
    private String category;

    @Schema(description = "单价，单位：分", requiredMode = Schema.RequiredMode.REQUIRED, example = "135")
    @NotNull(message = "单价，单位：分不能为空")
    private Integer price;

    @Schema(description = "库存", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "库存不能为空")
    private Integer stock;

    @Schema(description = "图片地址", example = "https://www.iocoder.cn")
    private String imageUrl;

    @Schema(description = "描述", example = "你说的对")
    private String description;

    @Schema(description = "状态：0下架，1上架", requiredMode = Schema.RequiredMode.REQUIRED, example = "2")
    @NotNull(message = "状态：0下架，1上架不能为空")
    private Integer status;

}