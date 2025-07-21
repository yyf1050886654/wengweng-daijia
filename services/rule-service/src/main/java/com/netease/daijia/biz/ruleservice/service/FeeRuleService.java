package com.netease.daijia.biz.ruleservice.service;

import com.netease.daijia.framework.starter.common.model.form.rules.FeeRuleRequestForm;
import com.netease.daijia.framework.starter.common.model.vo.rules.FeeRuleResponseVo;

public interface FeeRuleService {

    //计算订单费用
    FeeRuleResponseVo calculateOrderFee(FeeRuleRequestForm calculateOrderFeeForm);
}
