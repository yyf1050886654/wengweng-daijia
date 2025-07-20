package com.netease.daijia.client.rulefeign;

import com.netease.daijia.framework.starter.common.model.form.rules.ProfitSharingRuleRequestForm;
import com.netease.daijia.framework.starter.common.model.vo.rules.ProfitSharingRuleResponseVo;
import com.netease.daijia.framework.starter.convention.result.Result;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@FeignClient(value = "service-rules")
public interface ProfitSharingRuleFeignClient {

    /**
     * 计算订单分账数据
     * @param profitsharingRuleRequestForm
     * @return
     */
    @PostMapping("/rules/profitsharing/calculateOrderProfitsharingFee")
    Result<ProfitSharingRuleResponseVo> calculateOrderProfitsharingFee(@RequestBody ProfitSharingRuleRequestForm profitsharingRuleRequestForm);
}