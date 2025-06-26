package com.netease.daijia.framework.starter.distributedid.core;

/**
 * Id 生成器
 * @author yangyifan
 */
public interface IdGenerator {
    /**
     * 下一个 ID
     */
    default long nextId() {
        return 0L;
    }

    /**
     * 下一个 ID 字符串
     */
    default String nextIdStr() {
        return "";
    }
}
