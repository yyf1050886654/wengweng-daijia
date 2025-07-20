package com.netease.daijia.biz.ruleservice.service;

import com.netease.daijia.biz.ruleservice.dto.req.FeeRuleRequestForm;
import com.netease.daijia.biz.ruleservice.dto.resp.FeeRuleResponseVo;

public interface FeeRuleService {

    //计算订单费用
    FeeRuleResponseVo calculateOrderFee(FeeRuleRequestForm calculateOrderFeeForm);
}
