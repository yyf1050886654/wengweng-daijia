package com.netease.daijia.framework.starter.designpattern.builder;

import java.io.Serializable;

/**
 * 建造者模式
 * 主要应用于线程池参数的链式构造
 * @author yangyifan
 * @param <T>
 */
public interface Builder<T> extends Serializable {

    /**
     * 构建方法
     *
     * @return 构建后的对象
     */
    T build();
}
