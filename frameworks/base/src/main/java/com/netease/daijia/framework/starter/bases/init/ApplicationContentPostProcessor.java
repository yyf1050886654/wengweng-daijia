package com.netease.daijia.framework.starter.bases.init;

import lombok.RequiredArgsConstructor;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ApplicationListener;
import org.springframework.lang.NonNull;

import java.util.concurrent.atomic.AtomicBoolean;

/**
 * 自定义Event，防止Spring事件多次执行，主要与后面的设计模式重复注册有关
 */
@RequiredArgsConstructor
public class ApplicationContentPostProcessor implements ApplicationListener<ApplicationReadyEvent> {
    /**
     * 构造器注入容器上下文，用于发布事件
     */
    private final ApplicationContext applicationContext;
    /**
     * 原子类cas保证线程安全，确保Spring事件{@link ApplicationReadyEvent}执行一次
     */
    private final AtomicBoolean executeOnlyOnce = new AtomicBoolean(false);

    @Override
    public void onApplicationEvent(@NonNull ApplicationReadyEvent event) {
        //cas操作
        if (!executeOnlyOnce.compareAndSet(false, true)) {
            return;
        }
        applicationContext.publishEvent(new ApplicationInitializingEvent(this));
    }
}
