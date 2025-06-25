package com.netease.daijia.framework.starter.designpattern.config;

import com.netease.daijia.framework.starter.designpattern.chain.AbstractChainContext;
import com.netease.daijia.framework.starter.designpattern.strategy.AbstractStrategyChoose;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.context.annotation.Bean;

public class DesignPatternAutoConfiguration {

    /**
     * 策略模式选择器
     */
    @Bean
    @ConditionalOnMissingBean
    public AbstractStrategyChoose abstractExecuteStrategy() {
        return new AbstractStrategyChoose();
    }

    @Bean
    @ConditionalOnMissingBean
    public AbstractChainContext abstractChainContext(){return new AbstractChainContext();}
}
