package com.netease.daijia.test.starter.chain.refundchain;

import org.springframework.stereotype.Component;

@Component
public class TestRefundChain1 implements TestRefundChain {
    @Override
    public void doChain(RefundChainParam executeChainParam) {
        System.out.println("TestRefundChain1");
    }

    @Override
    public int getOrder() {
        return 1;
    }
}
