package com.netease.daijia.biz.ruleservice.controller;

import com.netease.daijia.framework.starter.common.model.form.rules.ProfitSharingRuleRequestForm;
import com.netease.daijia.framework.starter.common.model.vo.rules.ProfitSharingRuleResponseVo;
import com.netease.daijia.biz.ruleservice.service.ProfitSharingRuleService;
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
@RequestMapping("/rules/profitsharing")
@RequiredArgsConstructor
@SuppressWarnings({"unchecked", "rawtypes"})
public class ProfitSharingRuleController {

    private final ProfitSharingRuleService profitSharingRuleService;

    @Operation(summary = "计算系统分账费用")
    @PostMapping("/calculateOrderProfitsharingFee")
    public Result<ProfitSharingRuleResponseVo> calculateOrderProfitSharingFee(@RequestBody ProfitSharingRuleRequestForm profitsharingRuleRequestForm) {
        return Result.ok(profitSharingRuleService.calculateOrderProfitSharingFee(profitsharingRuleRequestForm));
    }
}

