package com.netease.daijia.biz.driverservice.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

/**
 * @author yangyifan
 * @description
 * @date 2025/6/28 19:36
 */
@Data
@Configuration
@ConfigurationProperties(prefix = "tencent.cloud")
public class TencentCloudProperties {
    /**
     * 腾讯云密钥
     */
    private String secretId;

    /**
     * 腾讯云密钥
     */
    private String secretKey;
    /**
     * 地区
     */
    private String region;
    /**
     * 桶名称
     */
    private String bucketPrivate;
    /**
     * persionGroupId
     */
    private String persionGroupId;
}
