package cn.iocoder.yudao.module.infra.controller.admin.item.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;
import org.apache.fesod.sheet.annotation.*;

@Schema(description = "管理后台 - 物品 Response VO")
@Data
@ExcelIgnoreUnannotated
public class ItemRespVO {

    @Schema(description = "物品编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "22146")
    @ExcelProperty("物品编号")
    private Long id;

    @Schema(description = "名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "李四")
    @ExcelProperty("名称")
    private String name;

    @Schema(description = "分类", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("分类")
    private String category;

    @Schema(description = "单价，单位：分", requiredMode = Schema.RequiredMode.REQUIRED, example = "135")
    @ExcelProperty("单价，单位：分")
    private Integer price;

    @Schema(description = "库存", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("库存")
    private Integer stock;

    @Schema(description = "图片地址", example = "https://www.iocoder.cn")
    @ExcelProperty("图片地址")
    private String imageUrl;

    @Schema(description = "描述", example = "你说的对")
    @ExcelProperty("描述")
    private String description;

    @Schema(description = "状态：0下架，1上架", requiredMode = Schema.RequiredMode.REQUIRED, example = "2")
    @ExcelProperty("状态：0下架，1上架")
    private Integer status;

    @Schema(description = "创建时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

}