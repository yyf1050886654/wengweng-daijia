package com.netease.daijia.biz.customerservice.service.handler.chain;

import com.netease.daijia.biz.customerservice.common.enums.UserRegisterErrorCodeEnum;
import com.netease.daijia.biz.customerservice.dto.req.UserRegisterReqDTO;
import com.netease.daijia.biz.customerservice.dto.resp.CustomerLoginResp;
import com.netease.daijia.biz.customerservice.service.CustomerInfoService;
import com.netease.daijia.framework.starter.convention.exception.ClientException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.Optional;

/**
 * @author yangyifan
 * @description
 * @date 2025/6/29 11:28
 */
@Component
@RequiredArgsConstructor
public class CustomerRegisterHasUsernameChainHandler implements CustomerRegisterCreateChainFilter<UserRegisterReqDTO>{

    private final CustomerInfoService customerInfoService;

    @Override
    public void doChain(UserRegisterReqDTO executeChainParam) {
        CustomerLoginResp customerInfo = customerInfoService.getCustomerInfo(Long.parseLong(executeChainParam.getUsername()));
        Optional.ofNullable(customerInfo).orElseThrow(() -> new ClientException(UserRegisterErrorCodeEnum.HAS_USERNAME_NOTNULL));
    }

    @Override
    public int getOrder() {
        return 1;
    }
}
