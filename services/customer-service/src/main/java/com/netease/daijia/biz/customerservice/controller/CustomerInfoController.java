package com.netease.daijia.biz.customerservice.controller;

import com.netease.daijia.biz.customerservice.service.CustomerInfoService;
import com.netease.daijia.framework.starter.common.model.form.customer.UpdateWxPhoneForm;
import com.netease.daijia.framework.starter.common.model.vo.customer.CustomerLoginVo;
import com.netease.daijia.framework.starter.convention.result.Result;
import io.swagger.v3.oas.annotations.Operation;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

@Slf4j
@RestController
@RequestMapping("/customer/info")
@RequiredArgsConstructor
public class CustomerInfoController {

	private final CustomerInfoService customerInfoService;


	@Operation(summary = "获取客户登录信息")
	@GetMapping("/getCustomerLoginInfo/{customerId}")
	public Result<CustomerLoginVo> getCustomerLoginInfo(@PathVariable("customerId") Long customerId) {
		CustomerLoginVo customerLoginVo = customerInfoService.getCustomerInfo(customerId);
		return Result.ok(customerLoginVo);
	}

	//微信小程序登录接口
	@Operation(summary = "小程序授权登录")
	@GetMapping("/login/{code}")
	public Result<Long> login(@PathVariable("code") String code) {
		return Result.ok(customerInfoService.login(code));
	}

	@Operation(summary = "更新客户微信手机号码")
	@PostMapping("/updateWxPhoneNumber")
	public Result<Boolean> updateWxPhoneNumber(@RequestBody UpdateWxPhoneForm updateWxPhoneForm) {
		return Result.ok(customerInfoService.updateWxPhoneNumber(updateWxPhoneForm));
	}

	@Operation(summary = "获取客户OpenId")
	@GetMapping("/getCustomerOpenId/{customerId}")
	public Result<String> getCustomerOpenId(@PathVariable("customerId") Long customerId) {
		return Result.ok(customerInfoService.getCustomerOpenId(customerId));
	}
}

