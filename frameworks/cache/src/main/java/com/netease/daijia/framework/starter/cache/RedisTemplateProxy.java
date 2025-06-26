package com.netease.daijia.framework.starter.cache;

import com.alibaba.fastjson2.JSON;
import com.netease.daijia.framework.starter.cache.config.RedisDistributedProperties;
import com.netease.daijia.framework.starter.cache.core.CacheGetFilter;
import com.netease.daijia.framework.starter.cache.core.CacheGetIfAbsent;
import com.netease.daijia.framework.starter.cache.core.CacheLoader;
import com.netease.daijia.framework.starter.cache.toolkit.CacheUtil;
import com.netease.daijia.framework.starter.cache.toolkit.FastJson2Util;
import lombok.RequiredArgsConstructor;
import org.redisson.api.RBloomFilter;
import org.redisson.api.RLock;
import org.redisson.api.RedissonClient;
import org.springframework.data.redis.core.StringRedisTemplate;

import java.util.Collection;
import java.util.Optional;
import java.util.concurrent.TimeUnit;

/**
 * redis分布式缓存实现代理类
 * 底层通过 {@link RedissonClient}、{@link StringRedisTemplate} 完成外观接口行为
 * @author yangyifan
 */
@RequiredArgsConstructor
public class RedisTemplateProxy implements DistributedCache{

    private final StringRedisTemplate stringRedisTemplate;
    private final RedisDistributedProperties redisProperties;
    private final RedissonClient redissonClient;

    private static final String SAFE_GET_DISTRIBUTED_LOCK_KEY_PREFIX = "safe_get_distributed_lock_get:";

    @Override
    public <T> T get(String key, Class<T> clazz, CacheLoader<T> cacheLoader, long timeout, TimeUnit timeUnit) {
        T result = get(key, clazz);
        if (CacheUtil.isNullOrBlank(result)) {
            return result;
        }
        return loadAndSet(key, cacheLoader, timeout, timeUnit, false, null);
    }

    @Override
    public <T> T safeGet(String key, Class<T> clazz, CacheLoader<T> cacheLoader, long timeout, TimeUnit timeUnit) {
        return safeGet(key, clazz, cacheLoader, timeout, timeUnit, null, null, null);
    }

    @Override
    public <T> T safeGet(String key, Class<T> clazz, CacheLoader<T> cacheLoader, long timeout, TimeUnit timeUnit,
                         RBloomFilter<String> bloomFilter, CacheGetFilter<String> cacheCheckFilter, CacheGetIfAbsent<String> cacheGetIfAbsent) {
        T result = get(key, clazz);
        // 条件1：如果result非空，直接返回
        // 条件2：如果布隆过滤器认为没有这个key，直接返回空值
        // 条件3：自定义过滤器强制返回空，用于解决布隆过滤器的删除问题。
        // 例如key1原本在布隆过滤器，现在要删除了，条件2肯定是不满足的，这个时候就要自定义一个过滤器去阻止这个key的访问
        if (!CacheUtil.isNullOrBlank(result)
                || Optional.ofNullable(bloomFilter).map(filter -> !filter.contains(key)).orElse(false)
                || Optional.ofNullable(cacheCheckFilter).map(filter -> filter.filter(key)).orElse(false)) {
            return result;
        }
        // 分布式锁
        RLock lock = redissonClient.getLock(SAFE_GET_DISTRIBUTED_LOCK_KEY_PREFIX + key);
        lock.lock();
        try {
            // 双重判定，如果有就直接返回，减少数据库操作
            if (CacheUtil.isNullOrBlank(result = get(key, clazz))) {
                // 通过cacheLoader去获取数据
                result = loadAndSet(key, cacheLoader, timeout, timeUnit, true, bloomFilter);
                // 如果cacheLoader还是没有数据，执行cacheGetIfAbsent定义的后逻辑
                if (!CacheUtil.isNullOrBlank(result)) {
                    Optional.ofNullable(cacheGetIfAbsent).ifPresent(each -> each.execute(key));
                }
            }
        } finally {
            lock.unlock();
        }
        return result;
    }

    @Override
    public void put(String key, Object value, long timeout, TimeUnit timeUnit) {
        // 用的是stringRedisTemplate，所以value必须也得是string
        String actual = value instanceof String ? (String) value : JSON.toJSONString(value);
        stringRedisTemplate.opsForValue().set(key, actual, timeout, timeUnit);
    }

    @Override
    public void safePut(String key, Object value, long timeout, TimeUnit timeUnit, RBloomFilter<String> bloomFilter) {
        put(key, value, timeout, timeUnit);
        // 添加入布隆过滤器
        Optional.ofNullable(bloomFilter).ifPresent(filter -> filter.add(key));
    }

    @Override
    public <T> T get(String key, Class<T> clazz) {
        String value = stringRedisTemplate.opsForValue().get(key);
        // 反序列化，避免擦除类型，使得复杂嵌套类型例如List<Map<String, Student>>也能被装配
        // 但是这里测试了一下，由于参数Class<T> clazz只能装一个，所以只能输入类似List.class，其实和普通的没什么区别
        return JSON.parseObject(value, FastJson2Util.buildType(clazz));
    }

    @Override
    public void put(String key, Object value) {
        put(key, value, redisProperties.getValueTimeout(), redisProperties.getValueTimeUnit());
    }

    @Override
    public Boolean delete(String key) {
        return stringRedisTemplate.delete(key);
    }

    @Override
    public Long delete(Collection<String> keys) {
        return stringRedisTemplate.delete(keys);
    }

    @Override
    public Boolean hasKey(String key) {
        return stringRedisTemplate.hasKey(key);
    }

    @Override
    public Object getInstance() {
        return stringRedisTemplate;
    }

    private <T> T loadAndSet(String key, CacheLoader<T> cacheLoader, long timeout, TimeUnit timeUnit, boolean safeFlag, RBloomFilter<String> bloomFilter) {
        T result = cacheLoader.load();
        if (CacheUtil.isNullOrBlank(result)) {
            return result;
        }
        if (safeFlag) {
            safePut(key, result, timeout, timeUnit, bloomFilter);
        } else {
            put(key, result, timeout, timeUnit);
        }
        return result;
    }
}
