package com.netease.daijia.biz.customerservice.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

/**
 * 微信小程序配置类
 * 具体配置见nacos->common-account.yaml
 * @author yangyifan
 */
@Data
@Configuration
@ConfigurationProperties(prefix = "wx.miniapp")
public class WxConfigProperties {
    private String appid;
    private String secret;
}
