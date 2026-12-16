package cn.iocoder.yudao.module.trade.controller.admin.order;

import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.module.trade.controller.app.order.vo.AppTradeOrderCreateReqVO;
import cn.iocoder.yudao.module.trade.dal.dataobject.order.TradeOrderDO;
import cn.iocoder.yudao.module.trade.service.order.TradeOrderUpdateService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import javax.validation.Valid;
import javax.validation.constraints.NotNull;

import static cn.iocoder.yudao.framework.common.pojo.CommonResult.success;

@Tag(name = "管理后台 - 订单下单")
@RestController
@RequestMapping("/trade/order")
@Validated
public class TradeOrderCreateAdminController {

    @Resource
    private TradeOrderUpdateService tradeOrderUpdateService;

    @PostMapping("/create-admin")
    @Operation(summary = "后台为指定会员创建订单，库存校验和扣减复用交易服务")
    @PreAuthorize("@ss.hasPermission('trade:order:create')")
    public CommonResult<Long> createOrder(@RequestParam("userId") @NotNull Long userId,
                                          @Valid @RequestBody AppTradeOrderCreateReqVO reqVO) {
        TradeOrderDO order = tradeOrderUpdateService.createOrder(userId, reqVO);
        return success(order.getId());
    }
}
