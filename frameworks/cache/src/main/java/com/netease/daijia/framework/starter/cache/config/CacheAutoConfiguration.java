package com.netease.daijia.framework.starter.cache.config;

import com.netease.daijia.framework.starter.cache.RedisKeySerializer;
import com.netease.daijia.framework.starter.cache.RedisTemplateProxy;
import lombok.RequiredArgsConstructor;
import org.redisson.api.RedissonClient;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.data.redis.core.StringRedisTemplate;

@EnableConfigurationProperties({BloomFilterPenetrateProperties.class, RedisDistributedProperties.class})
@RequiredArgsConstructor
public class CacheAutoConfiguration {

    private final RedisDistributedProperties redisDistributedProperties;

    /**
     * 创建 Redis Key 序列化器，可自定义 Key Prefix
     */
    @Bean
    public RedisKeySerializer redisKeySerializer() {
        String prefix = redisDistributedProperties.getPrefix();
        String prefixCharset = redisDistributedProperties.getPrefixCharset();
        return new RedisKeySerializer(prefix, prefixCharset);
    }


    @Bean
    // 静态代理模式: Redis 客户端代理类增强
    public RedisTemplateProxy stringRedisTemplateProxy(RedisKeySerializer redisKeySerializer,
                                                       StringRedisTemplate stringRedisTemplate,
                                                       RedissonClient redissonClient) {
        stringRedisTemplate.setKeySerializer(redisKeySerializer);
        return new RedisTemplateProxy(stringRedisTemplate, redisDistributedProperties, redissonClient);
    }
}
