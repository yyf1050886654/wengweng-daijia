package com.netease.daijia.framework.starter.designpattern.chain;

import org.springframework.core.Ordered;

/**
 * 责任链抽象接口
 * @author yangyifan
 * @see Ordered 子类需要给一个getOrder数值
 * Spring在启动时（通过 CommandLineRunner）扫描所有实现 Ordered 的Bean，按 getOrder() 排序后存入容器，后续直接按序执行
 */
public interface AbstractChainHandler<T> extends Ordered {

    /**
     * 执行责任链逻辑
     *
     * @param executeChainParam 责任链执行入参
     */
    void doChain(T executeChainParam);

    /**
     * @return 责任链组件标识
     */
    String mark();
}
