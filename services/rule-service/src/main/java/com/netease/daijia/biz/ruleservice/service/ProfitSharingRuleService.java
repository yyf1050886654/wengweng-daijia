package com.netease.daijia.biz.ruleservice.service;


import com.netease.daijia.framework.starter.common.model.form.rules.ProfitSharingRuleRequestForm;
import com.netease.daijia.framework.starter.common.model.vo.rules.ProfitSharingRuleResponseVo;

public interface ProfitSharingRuleService {

    ProfitSharingRuleResponseVo calculateOrderProfitSharingFee(ProfitSharingRuleRequestForm profitsharingRuleRequestForm);
}
