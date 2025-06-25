package com.netease.daijia.framework.starter.bases;


import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Supplier;

/**
 * 单例对象容器
 * @author yangyifan
 * {@code @refer} 单例模式
 */
public final class Singleton {
    /**
     * 单例对象池，ConcurrentHashMap保证线程安全。因为可能有多个线程同时操作这个对象池的单例对象
     */
    private static final ConcurrentHashMap<String, Object> SINGLE_OBJECT_POOL = new ConcurrentHashMap<>();

    /**
     * 根据 key 获取单例对象
     */
    public static <T> T get(String key) {
        Object result = SINGLE_OBJECT_POOL.get(key);
        return result == null ? null : (T) result;
    }

    /**
     * 根据 key 获取单例对象
     */
    public static <T> T get(String key, Class<T> targetType) {
        Object result = SINGLE_OBJECT_POOL.get(key);
        if (result == null) {
            return null;
        }
        return targetType.isInstance(result) ? targetType.cast(result) : null;
    }

    /**
     * 根据 key 获取单例对象
     * 后续的lua脚本都会用到这个
     * <p> 为空时，通过 supplier 构建单例对象并放入容器
     */
    public static <T> T get(String key, Supplier<T> supplier) {
        Object result = SINGLE_OBJECT_POOL.get(key);
        // 这里局部变量result其实并没有双重校验锁，线程安全是依靠ConcurrentHashMap
        // 所以当并发高的时候，supplier.get()仍然可能创造出多个对象
        if (result == null && (result = supplier.get()) != null) {
            SINGLE_OBJECT_POOL.put(key, result);
        }
        return result != null ? (T) result : null;
    }

    /**
     * 【改进版】双重校验锁
     * 这里无法用volatile关键词，因此没法防止指令重排序
     * <p> 为空时，通过 supplier 构建单例对象并放入容器，并且根据targetType进行校验
     */
    public static <T> T get(String key, Supplier<T> supplier, Class<T> targetType) {
        Object result = SINGLE_OBJECT_POOL.get(key);
        if (result == null) {
            synchronized (SINGLE_OBJECT_POOL) {
                result = SINGLE_OBJECT_POOL.get(key);
                if (result == null) {
                    result = supplier.get();
                    if ((targetType.isInstance(result))) {
                        throw new IllegalStateException("Supplier returned invalid type");
                    }
                    SINGLE_OBJECT_POOL.put(key, result);
                }
            }
        }
        // 安全转换：运行时类型校验
        return targetType.isInstance(result) ? targetType.cast(result) : null;
    }

    /**
     * 对象放入容器
     */
    public static void put(Object value) {
        put(value.getClass().getName(), value);
    }

    /**
     * 对象放入容器
     */
    public static void put(String key, Object value) {
        SINGLE_OBJECT_POOL.put(key, value);
    }

}
