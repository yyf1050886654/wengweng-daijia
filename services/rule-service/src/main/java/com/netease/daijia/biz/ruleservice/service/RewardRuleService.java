package com.netease.daijia.biz.ruleservice.service;


import com.netease.daijia.framework.starter.common.model.form.rules.RewardRuleRequestForm;
import com.netease.daijia.framework.starter.common.model.vo.rules.RewardRuleResponseVo;

public interface RewardRuleService {

    RewardRuleResponseVo calculateOrderRewardFee(RewardRuleRequestForm rewardRuleRequestForm);
}
