package com.netease.daijia.test.chain.paychain;

import com.netease.daijia.framework.starter.designpattern.chain.AbstractChainHandler;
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
