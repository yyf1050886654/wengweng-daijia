package com.netease.daijia.framework.starter.cache;


import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.util.Collection;

/**
 * 缓存接口
 * @author yangyifan
 */
public interface Cache {

    /**
     * 查找缓存
     */
    <T> T get(@NotNull String key, Class<T> clazz);

    /**
     * 添加缓存
     */
    void put(@NotBlank String key, Object value);

    /**
     * 删除缓存
     */
    Boolean delete(@NotNull String key);

    /**
     * 删除 keys，返回删除数量
     */
    Long delete(@NotNull Collection<String> keys);

    /**
     * 判断 key 是否存在
     */
    Boolean hasKey(@NotBlank String key);

    /**
     * 获取缓存组件实例
     */
    Object getInstance();
}
