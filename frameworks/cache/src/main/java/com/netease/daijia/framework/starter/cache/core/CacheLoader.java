package com.netease.daijia.framework.starter.cache.core;

@FunctionalInterface
public interface CacheLoader<T> {

    /**
     * 重写的加载缓存方法
     */
    T load();
}
