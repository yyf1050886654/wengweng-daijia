package com.netease.daijia.biz.customerservice.controller;

import com.netease.daijia.biz.customerservice.dto.req.UpdateWxPhoneFormReq;
import com.netease.daijia.biz.customerservice.dto.resp.CustomerLoginResp;
import com.netease.daijia.biz.customerservice.service.CustomerInfoService;
import com.netease.daijia.framework.starter.convention.result.Result;
import com.netease.daijia.framework.starter.convention.result.Results;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/customer/info")

public class CustomerInfoController {

    private final CustomerInfoService customerInfoService;

    /**
     * 更新客户微信手机号码
     */
    @PostMapping("/updateWxPhoneNumber")
    public Result<Boolean> updateWxPhoneNumber(@RequestBody UpdateWxPhoneFormReq updateWxPhoneForm) {
        return Results.success(customerInfoService.updateWxPhoneNumber(updateWxPhoneForm));
    }

    /**
     * 获取客户OpenId
     */
    @GetMapping("/getCustomerOpenId/{customerId}")
    public Result<String> getCustomerOpenId(@PathVariable Long customerId) {
        return Results.success(customerInfoService.getCustomerOpenId(customerId));
    }

    /**
     * 获取客户登录信息
     */
    @GetMapping("/getCustomerLoginInfo/{customerId}")
    public Result<CustomerLoginResp> getCustomerLoginInfo(@PathVariable Long customerId) {
        CustomerLoginResp customerLoginVo = customerInfoService.getCustomerInfo(customerId);
        return Results.success(customerLoginVo);
    }
}
