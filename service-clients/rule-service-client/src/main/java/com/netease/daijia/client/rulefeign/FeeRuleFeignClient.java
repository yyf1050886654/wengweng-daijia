package com.netease.daijia.client.rulefeign;

import com.netease.daijia.framework.starter.common.model.form.rules.FeeRuleRequestForm;
import com.netease.daijia.framework.starter.common.model.vo.rules.FeeRuleResponseVo;
import com.netease.daijia.framework.starter.convention.result.Result;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@FeignClient(value = "service-rules")
public interface FeeRuleFeignClient {

    /**
     * 计算订单费用
     * @param calculateOrderFeeForm
     * @return
     */
    @PostMapping("/rules/fee/calculateOrderFee")
    Result<FeeRuleResponseVo> calculateOrderFee(@RequestBody FeeRuleRequestForm calculateOrderFeeForm);
}