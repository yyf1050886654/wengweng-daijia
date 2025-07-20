package com.netease.daijia.biz.ruleservice.service;


import com.netease.daijia.biz.ruleservice.dto.req.ProfitSharingRuleRequestForm;
import com.netease.daijia.biz.ruleservice.dto.resp.ProfitSharingRuleResponseVo;

public interface ProfitSharingRuleService {

    ProfitSharingRuleResponseVo calculateOrderProfitSharingFee(ProfitSharingRuleRequestForm profitsharingRuleRequestForm);
}
