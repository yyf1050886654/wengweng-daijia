package com.netease.daijia.test.starter.chain.refundchain;

import com.netease.daijia.framework.starter.designpattern.chain.AbstractChainHandler;

public interface TestRefundChain extends AbstractChainHandler<RefundChainParam> {
    default String mark(){
        return "TestRefundChain";
    }
}
