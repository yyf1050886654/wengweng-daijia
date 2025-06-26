package com.netease.daijia.framework.starter.cache.core;

/**
 * 布隆过滤器的白名单：用于解决布隆过滤器无法删除的问题
 * @author yangyifan
 */
@FunctionalInterface
public interface CacheGetFilter<T> {
    /**
     * 缓存过滤
     *
     * @param param 输出参数
     * @return {@code true} 如果输入参数匹配，否则 {@link Boolean#TRUE}
     */
    boolean filter(T param);
}
