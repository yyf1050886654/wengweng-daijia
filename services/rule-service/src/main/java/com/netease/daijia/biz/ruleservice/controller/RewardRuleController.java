package com.netease.daijia.biz.ruleservice.controller;

import com.netease.daijia.framework.starter.common.model.form.rules.RewardRuleRequestForm;
import com.netease.daijia.framework.starter.common.model.vo.rules.RewardRuleResponseVo;
import com.netease.daijia.biz.ruleservice.service.RewardRuleService;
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
@RequestMapping("/rules/reward")
@RequiredArgsConstructor
@SuppressWarnings({"unchecked", "rawtypes"})
public class RewardRuleController {

    private final RewardRuleService rewardRuleService;

    @Operation(summary = "计算订单奖励费用")
    @PostMapping("/calculateOrderRewardFee")
    public Result<RewardRuleResponseVo>
            calculateOrderRewardFee(@RequestBody RewardRuleRequestForm rewardRuleRequestForm) {
        return Result.ok(rewardRuleService.calculateOrderRewardFee(rewardRuleRequestForm));
    }
}

