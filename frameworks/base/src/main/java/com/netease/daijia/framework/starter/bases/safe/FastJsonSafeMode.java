package com.netease.daijia.framework.starter.bases.safe;

import org.springframework.beans.factory.InitializingBean;

/**
 * FastJson安全模式，开启后关闭类型隐式传递
 * 主要用来熟悉@ConditionalOnProperty注解
 * @author yangyifan
 * @see InitializingBean 在aware、BeanPostProcessor后面执行
 * 执行顺序：@PostConstruct → afterPropertiesSet() → init-method
 */
public class FastJsonSafeMode implements InitializingBean {
    @Override
    public void afterPropertiesSet() throws Exception {
        System.setProperty("fastjson2.parser.safeMode", "true");
    }
}
