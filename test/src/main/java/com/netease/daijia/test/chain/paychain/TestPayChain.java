package com.netease.daijia.test.chain.paychain;

import com.netease.daijia.framework.starter.designpattern.chain.AbstractChainHandler;

public interface TestPayChain extends AbstractChainHandler<PayChainParam> {
    default String mark(){
        return "TestPayChain";
    }
}
