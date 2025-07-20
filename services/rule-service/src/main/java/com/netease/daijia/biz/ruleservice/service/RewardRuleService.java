package com.netease.daijia.biz.ruleservice.service;


import com.netease.daijia.biz.ruleservice.dto.req.RewardRuleRequestForm;
import com.netease.daijia.biz.ruleservice.dto.resp.RewardRuleResponseVo;

public interface RewardRuleService {

    RewardRuleResponseVo calculateOrderRewardFee(RewardRuleRequestForm rewardRuleRequestForm);
}
