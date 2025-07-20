package com.netease.daijia.biz.ruleservice.controller;

import com.netease.daijia.framework.starter.common.model.form.rules.FeeRuleRequestForm;
import com.netease.daijia.framework.starter.common.model.vo.rules.FeeRuleResponseVo;
import com.netease.daijia.biz.ruleservice.service.FeeRuleService;
import com.netease.daijia.framework.starter.convention.result.Result;
import io.swagger.v3.oas.annotations.Operation;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RestController
@RequestMapping("/rules/fee")
@RequiredArgsConstructor
@SuppressWarnings({"unchecked", "rawtypes"})
public class FeeRuleController {

    private final FeeRuleService feeRuleService;

    @Operation(summary = "计算订单费用")
    @PostMapping("/calculateOrderFee")
    public Result<FeeRuleResponseVo> calculateOrderFee(@RequestBody FeeRuleRequestForm calculateOrderFeeForm) {
        FeeRuleResponseVo feeRuleResponseVo = feeRuleService.calculateOrderFee(calculateOrderFeeForm);
        return Result.ok(feeRuleResponseVo);
    }

}

