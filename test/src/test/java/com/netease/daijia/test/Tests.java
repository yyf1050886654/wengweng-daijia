package com.netease.daijia.test;

import com.alibaba.fastjson2.JSON;
import com.netease.daijia.framework.starter.bases.ApplicationContextHolder;
import com.netease.daijia.framework.starter.cache.RedisTemplateProxy;
import com.netease.daijia.framework.starter.cache.toolkit.FastJson2Util;
import com.netease.daijia.framework.starter.designpattern.chain.AbstractChainContext;
import com.netease.daijia.framework.starter.designpattern.chain.AbstractChainHandler;
import com.netease.daijia.framework.starter.distributedid.toolkit.SnowflakeIdUtil;
import com.netease.daijia.test.chain.paychain.PayChainParam;
import com.netease.daijia.test.chain.refundchain.RefundChainParam;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.data.redis.core.StringRedisTemplate;

import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;

@SpringBootTest
public class Tests{
    @Autowired
    private AbstractChainContext<PayChainParam> payChainContext;
    @Autowired
    private AbstractChainContext<RefundChainParam> refundChainContext;

    @Autowired
    private RedisTemplateProxy redisTemplateProxy;

    @Autowired
    private StringRedisTemplate stringRedisTemplate;

    @Test
    public void designPatternTest(){
        Map<String, AbstractChainHandler> chainFilterMap = ApplicationContextHolder.getBeansOfType(AbstractChainHandler.class);
        System.out.println("<UNK>" + chainFilterMap.size() + "<UNK>");
        payChainContext.executeChain("TestPayChain", new PayChainParam());
//        System.out.println(payChainContext.getInstance().size());
//        System.out.println(refundChainContext.getInstance().size());


    }

    @Test
    public void cacheTest(){
        List<Map<String, PayChainParam>> list = new ArrayList<>();
        Map<String, PayChainParam> map = new HashMap<>();
        map.put("key1", new PayChainParam("123456", 1, "yangyifan"));
        map.put("key2", new PayChainParam("654321", 2, "yangyifan"));
        list.add(map);
        redisTemplateProxy.put("test", list, 100, TimeUnit.MINUTES);

        List<Map<String, PayChainParam>> test = redisTemplateProxy.get("test", List.class);
        System.out.println(test.get(0).getClass()); // class com.alibaba.fastjson2.JSONObject

        Type nestedType = FastJson2Util.buildType(
                List.class,
                Map.class
        );
        String value = stringRedisTemplate.opsForValue().get("test");
        // 反序列化，避免擦除类型，使得复杂嵌套类型例如List<Map<String, Student>>也能被装配
        // 但是这里测试了一下，由于参数Class<T> clazz只能装一个，所以只能输入类似List.class，其实和普通的没什么区别
        List<Map> tes1t = JSON.parseObject(value, nestedType);
        System.out.println(tes1t.getClass()); // class java.util.ArrayList
        System.out.println(tes1t.get(0).getClass()); // class jdk.proxy1.$Proxy123

    }
    @Test
    public void snowflakeTest(){
        for (int i = 0; i < 100; i++) {
            System.out.println(SnowflakeIdUtil.nextIdStr());
        }
    }
}
