package com.netease.daijia.biz.ruleservice.service.impl;

import com.netease.daijia.biz.ruleservice.dao.mapper.ProfitSharingRuleMapper;
import com.netease.daijia.biz.ruleservice.dto.req.ProfitsharingRuleRequest;
import com.netease.daijia.biz.ruleservice.dto.req.ProfitSharingRuleRequestForm;
import com.netease.daijia.biz.ruleservice.dto.resp.ProfitSharingRuleResponse;
import com.netease.daijia.biz.ruleservice.dto.resp.ProfitSharingRuleResponseVo;
import com.netease.daijia.biz.ruleservice.service.ProfitSharingRuleService;
import com.netease.daijia.biz.ruleservice.utils.DroolsHelper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.kie.api.runtime.KieSession;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
@SuppressWarnings({"unchecked", "rawtypes"})
public class ProfitSharingRuleServiceImpl implements ProfitSharingRuleService {

    private static final String RULES_CUSTOMER_RULES_DRL = "rules/ProfitSharingRule.drl";

    @Override
    public ProfitSharingRuleResponseVo calculateOrderProfitSharingFee(ProfitSharingRuleRequestForm profitsharingRuleRequestForm) {
        //传入参数对象封装
        ProfitsharingRuleRequest profitsharingRuleRequest = new ProfitsharingRuleRequest();
        profitsharingRuleRequest.setOrderAmount(profitsharingRuleRequestForm.getOrderAmount());
        profitsharingRuleRequest.setOrderNum(profitsharingRuleRequestForm.getOrderNum());

        //创建kieSession
        KieSession kieSession = DroolsHelper.loadForRule(RULES_CUSTOMER_RULES_DRL);

        //封装返回对象
        ProfitSharingRuleResponse profitSharingRuleResponse = new ProfitSharingRuleResponse();
        kieSession.setGlobal("profitsharingRuleResponse",profitSharingRuleResponse);

        //触发规则，返回vo对象
        kieSession.insert(profitsharingRuleRequest);
        kieSession.fireAllRules();
        kieSession.dispose();

        ProfitSharingRuleResponseVo profitsharingRuleResponseVo = new ProfitSharingRuleResponseVo();
        BeanUtils.copyProperties(profitSharingRuleResponse,profitsharingRuleResponseVo);

        return profitsharingRuleResponseVo;
    }
}
