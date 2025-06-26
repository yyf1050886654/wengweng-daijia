package com.netease.daijia.framework.starter.distributedid.config;

import com.netease.daijia.framework.starter.distributedid.core.snowflake.LocalRedisWorkIdChoose;
import com.netease.daijia.framework.starter.distributedid.core.snowflake.MacAndPidWorkIdChoose;
import com.netease.daijia.framework.starter.distributedid.core.snowflake.RandomWorkIdChoose;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.Bean;

/**
 * 分布式id自动装配
 * 优先用redis实现的workid方式，没有redis就用随机
 * @author yangyifan
 */
public class DistributedIdAutoConfiguration {

    /**
     * 本地 Redis 构建雪花 WorkId 选择器
     */
    @Bean
    @ConditionalOnProperty("spring.data.redis.host")
    public LocalRedisWorkIdChoose redisWorkIdChoose() {
        return new LocalRedisWorkIdChoose();
    }

    /**
     * 随机数构建雪花 WorkId 选择器。如果项目未使用 Redis，使用该选择器
     */
//    @Bean
//    @ConditionalOnMissingBean(LocalRedisWorkIdChoose.class)
//    public RandomWorkIdChoose randomWorkIdChoose(){
//        return new RandomWorkIdChoose();
//    }

    /**
     * 随机数构建雪花 WorkId 选择器。如果项目未使用 Redis，使用该选择器
     */
    @Bean
    @ConditionalOnMissingBean(LocalRedisWorkIdChoose.class)
    public MacAndPidWorkIdChoose macAndPidWorkIdChoose(){
        return new MacAndPidWorkIdChoose();
    }


}
