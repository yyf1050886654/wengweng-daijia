package com.netease.daijia.biz.orderservice.controller;

import com.netease.daijia.framework.starter.common.model.entity.order.OrderMonitorRecord;
import com.netease.daijia.biz.orderservice.service.OrderMonitorService;
import com.netease.daijia.framework.starter.convention.result.Result;
import io.swagger.v3.oas.annotations.Operation;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/order/monitor")
@RequiredArgsConstructor
@SuppressWarnings({"unchecked", "rawtypes"})
public class OrderMonitorController {

    private final OrderMonitorService orderMonitorService;

    @Operation(summary = "保存订单监控记录数据")
    @PostMapping("/saveOrderMonitorRecord")
    public Result<Boolean> saveMonitorRecord(@RequestBody OrderMonitorRecord orderMonitorRecord) {
        return Result.ok(orderMonitorService.saveOrderMonitorRecord(orderMonitorRecord));
    }
}

