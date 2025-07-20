package com.netease.daijia.biz.couponservice;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.cloud.openfeign.EnableFeignClients;

/**
 * @author yangyifan
 * @description 优惠卷启动器
 * @date 2025/7/20 21:08
 */
@SpringBootApplication
@EnableFeignClients
@EnableDiscoveryClient
public class CouponServiceApplication {
    public static void main(String[] args) {
        SpringApplication.run(CouponServiceApplication.class, args);
    }
}
