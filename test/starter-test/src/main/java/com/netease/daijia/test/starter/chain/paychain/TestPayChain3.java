package com.netease.daijia.test.starter.chain.paychain;

import org.springframework.stereotype.Component;

@Component
public class TestPayChain3 implements TestPayChain {
    @Override
    public void doChain(PayChainParam executeChainParam) {
        System.out.println("TestPayChain3");
    }

    @Override
    public int getOrder() {
        return 3;
    }
}
