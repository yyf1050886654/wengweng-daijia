package com.netease.daijia.test.starter.chain.paychain;

import org.springframework.stereotype.Component;

@Component
public class TestPayChain1 implements TestPayChain {

    @Override
    public void doChain(PayChainParam executeChainParam) {
        System.out.println("TestPayChain1");
    }

    @Override
    public int getOrder() {
        return 1;
    }
}
