package com.netease.daijia.test.chain.paychain;

import com.netease.daijia.framework.starter.designpattern.chain.AbstractChainHandler;
import org.springframework.stereotype.Component;

@Component
public class TestPayChain2 implements TestPayChain {
    @Override
    public void doChain(PayChainParam executeChainParam) {
        System.out.println("TestPayChain2");
    }

    @Override
    public int getOrder() {
        return 2;
    }
}
