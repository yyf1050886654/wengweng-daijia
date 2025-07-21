package com.netease.daijia.biz.ruleservice;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.cloud.openfeign.EnableFeignClients;

/**
 * @author yangyifan
 * @description 规则引擎服务启动器
 * @date 2025/7/20 13:53
 */
@SpringBootApplication
@EnableDiscoveryClient
@EnableFeignClients
public class RuleServiceApplication {
    public static void main(String[] args) {
        SpringApplication.run(RuleServiceApplication.class, args);
    }
}
