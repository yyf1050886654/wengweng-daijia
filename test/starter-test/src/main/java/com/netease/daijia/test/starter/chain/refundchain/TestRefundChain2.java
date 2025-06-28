package com.netease.daijia.test.starter.chain.refundchain;

import org.springframework.stereotype.Component;

@Component
public class TestRefundChain2 implements TestRefundChain {
    @Override
    public void doChain(RefundChainParam executeChainParam) {
        System.out.println("TestRefundChain2");
    }

    @Override
    public int getOrder() {
        return 2;
    }
}
