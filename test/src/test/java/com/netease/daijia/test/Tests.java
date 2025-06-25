package com.netease.daijia.test;

import com.netease.daijia.framework.starter.bases.ApplicationContextHolder;
import com.netease.daijia.framework.starter.designpattern.chain.AbstractChainContext;
import com.netease.daijia.framework.starter.designpattern.chain.AbstractChainHandler;
import com.netease.daijia.test.chain.paychain.PayChainParam;
import com.netease.daijia.test.chain.refundchain.RefundChainParam;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.Map;

@SpringBootTest
public class Tests{
    @Autowired
    private AbstractChainContext<PayChainParam> payChainContext;
    @Autowired
    private AbstractChainContext<RefundChainParam> refundChainContext;

    @Test
    public void designPatternTest(){
        Map<String, AbstractChainHandler> chainFilterMap = ApplicationContextHolder.getBeansOfType(AbstractChainHandler.class);
        System.out.println("<UNK>" + chainFilterMap.size() + "<UNK>");
        payChainContext.executeChain("TestPayChain", new PayChainParam());
//        System.out.println(payChainContext.getInstance().size());
//        System.out.println(refundChainContext.getInstance().size());


    }
}
