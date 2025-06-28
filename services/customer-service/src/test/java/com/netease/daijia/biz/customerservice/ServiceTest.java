package com.netease.daijia.biz.customerservice;

import com.netease.daijia.biz.customerservice.dto.resp.CustomerLoginResp;
import com.netease.daijia.biz.customerservice.service.CustomerInfoService;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

/**
 * @author yangyifan
 * @description
 * @date 2025/6/28 16:38
 */
@SpringBootTest
@Slf4j
public class ServiceTest {

    @Autowired
    private CustomerInfoService customerInfoService;

    @Test
    public void getUserInfo(){
        CustomerLoginResp customerInfo = customerInfoService.getCustomerInfo(1938864978425696256L);
        log.info("customerInfo:{}",customerInfo);
    }

}
