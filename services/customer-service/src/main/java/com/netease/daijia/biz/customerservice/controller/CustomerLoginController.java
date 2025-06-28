package com.netease.daijia.biz.customerservice.controller;

import com.netease.daijia.biz.customerservice.service.CustomerInfoService;
import com.netease.daijia.framework.starter.convention.result.Result;
import com.netease.daijia.framework.starter.convention.result.Results;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/customer/info")
public class CustomerLoginController {

    private final CustomerInfoService customerInfoService;
    /**
     * 微信小程序登录接口
     */
    @GetMapping("/login/{code}")
    public Result<Long> login(@PathVariable String code) {
        return Results.success(customerInfoService.login(code));
    }
}
