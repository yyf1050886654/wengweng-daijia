package com.netease.daijia.test.starter.chain.paychain;

import com.netease.daijia.framework.starter.designpattern.chain.AbstractChainHandler;

public interface TestPayChain extends AbstractChainHandler<PayChainParam> {
    default String mark(){
        return "TestPayChain";
    }
}
