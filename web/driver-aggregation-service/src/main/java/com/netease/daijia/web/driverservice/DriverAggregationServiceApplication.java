package com.netease.daijia.web.driverservice;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.jdbc.DataSourceAutoConfiguration;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.cloud.openfeign.EnableFeignClients;

/**
 * @author yangyifan
 * @description 司机聚合服务启动器
 * @date 2025/7/21 13:51
 */
@SpringBootApplication(exclude = {DataSourceAutoConfiguration.class})
@EnableFeignClients("com.netease.daijia.client")
@EnableDiscoveryClient
public class DriverAggregationServiceApplication {
    public static void main(String[] args) {
        SpringApplication.run(DriverAggregationServiceApplication.class, args);
    }
}
