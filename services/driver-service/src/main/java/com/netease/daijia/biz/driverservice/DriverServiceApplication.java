package com.netease.daijia.biz.driverservice;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

/**
 * @author yangyifan
 * @description 司机服务启动器
 * @date 2025/6/28 19:33
 */
@SpringBootApplication
@EnableDiscoveryClient
public class DriverServiceApplication {
    public static void main(String[] args) {
        SpringApplication.run(DriverServiceApplication.class, args);
    }
}
