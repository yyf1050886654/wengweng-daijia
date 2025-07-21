package com.netease.daijia.web.customerservice;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.jdbc.DataSourceAutoConfiguration;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.cloud.openfeign.EnableFeignClients;

/**
 * @author yangyifan
 * @description 乘客聚合服务启动器
 * @date 2025/7/21 13:36
 */
@SpringBootApplication(exclude = {DataSourceAutoConfiguration.class})
@EnableDiscoveryClient
@EnableFeignClients("com.netease.daijia.client")
public class CustomerAggregationServiceApplication {
    public static void main(String[] args) {
        SpringApplication.run(CustomerAggregationServiceApplication.class, args);
    }
}
