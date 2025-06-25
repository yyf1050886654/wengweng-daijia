package com.netease.daijia.framework.starter.bases;


import org.springframework.beans.BeansException;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ApplicationContextAware;
import org.springframework.lang.NonNull;

import java.util.Map;

/**
 * Application Context Holder
 * @author yangyifan
 * @see org.springframework.context.ApplicationContextAware bean的初始化阶段（创建->依赖注入->各种aware，这是其中一个）
 */
public class ApplicationContextHolder implements ApplicationContextAware {

    /**
     * 在bean初始化的开始阶段，通过静态变量保存IOC容器，暴露上下文
     */
    private static ApplicationContext CONTEXT;

    @Override
    public void setApplicationContext(@NonNull ApplicationContext applicationContext) throws BeansException {
        ApplicationContextHolder.CONTEXT = applicationContext;
    }

    /**
     * 根据class获取bean，底层用的还是ApplicationContext的方法
     */
    public static <T> T getBean(Class<T> clazz) {
        return CONTEXT.getBean(clazz);
    }

    /**
     * 根据name获取bean，底层用的还是ApplicationContext的方法
     */
    public static Object getBean(String name) {
        return CONTEXT.getBean(name);
    }

    /**
     * 根据class和name获取bean，底层用的还是ApplicationContext的方法
     */
    public static <T> T getBean(String name, Class<T> clazz) {
        return CONTEXT.getBean(name, clazz);
    }

    /**
     * 返回容器
     */
    public static ApplicationContext getInstance() {
        return CONTEXT;
    }

    /**
     * 返回对应class的所有bean，可能接口有多个实现类都作为bean，返回所有实现类的bean
     * @param clazz 通常是接口
     */
    public static <T> Map<String, T> getBeansOfType(Class<T> clazz) {
        return CONTEXT.getBeansOfType(clazz);
    }
}
