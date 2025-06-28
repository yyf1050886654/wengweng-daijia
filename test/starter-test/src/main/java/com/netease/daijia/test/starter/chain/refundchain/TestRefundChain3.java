package com.netease.daijia.test.starter.chain.refundchain;

import org.springframework.stereotype.Component;

@Component
public class TestRefundChain3 implements TestRefundChain {
    @Override
    public void doChain(RefundChainParam executeChainParam) {
        System.out.println("TestRefundChain3");
    }

    @Override
    public int getOrder() {
        return 3;
    }
}
