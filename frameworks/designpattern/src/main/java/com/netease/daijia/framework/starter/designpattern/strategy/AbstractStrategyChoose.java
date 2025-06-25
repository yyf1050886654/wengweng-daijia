package com.netease.daijia.framework.starter.designpattern.strategy;

import com.netease.daijia.framework.starter.bases.ApplicationContextHolder;
import com.netease.daijia.framework.starter.bases.init.ApplicationInitializingEvent;
import com.netease.daijia.framework.starter.convention.exception.ServiceException;
import org.springframework.context.ApplicationListener;
import org.springframework.lang.NonNull;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

/**
 * 策略选择器：底层原理还是用哈希表来优化大量的if-else结构，形成策略模式
 * @author yangyifan
 */
public class AbstractStrategyChoose implements ApplicationListener<ApplicationInitializingEvent> {
    /**
     * 执行策略集合
     */
    private final Map<String, AbstractExecuteStrategy> abstractExecuteStrategyMap = new HashMap<>();

    /**
     * 在自定义事件ApplicationInitializingEvent后，也就是容器完成初始化有且只执行一次
     * 通过ioc容器组装abstractExecuteStrategyMap
     * @see ApplicationInitializingEvent
     * @param event ApplicationInitializingEvent
     */
    @Override
    public void onApplicationEvent(@NonNull ApplicationInitializingEvent event) {
        // 从ioc容器中找到AbstractExecuteStrategy所有的实现
        Map<String, AbstractExecuteStrategy> actualStrategy = ApplicationContextHolder.getBeansOfType(AbstractExecuteStrategy.class);
        actualStrategy.forEach((beanName, bean) -> {
            AbstractExecuteStrategy beanExist = abstractExecuteStrategyMap.get(bean.mark());
            if (beanExist != null) {
                throw new ServiceException(String.format("[%s] Duplicate execution policy", bean.mark()));
            }
            abstractExecuteStrategyMap.put(bean.mark(), bean);
        });
    }

    /**
     * 选择策略
     * @param mark 策略标识
     * @return
     */
    public AbstractExecuteStrategy choose(String mark) {
        return Optional.ofNullable(abstractExecuteStrategyMap.get(mark))
                .orElseThrow(() -> new ServiceException(String.format("[%s strategy did not define]", mark)));
    }

    /**
     * 根据 mark 查询具体策略并执行
     *
     * @param mark         策略标识
     * @param requestParam 执行策略入参
     * @param <REQUEST>    执行策略入参范型
     */
    public <REQUEST> void chooseAndExecute(String mark, REQUEST requestParam) {
        AbstractExecuteStrategy executeStrategy = choose(mark);
        executeStrategy.execute(requestParam);
    }

    /**
     * 根据 mark 查询具体策略并执行，带返回结果
     *
     * @param mark         策略标识
     * @param requestParam 执行策略入参
     * @param <REQUEST>    执行策略入参范型
     * @param <RESPONSE>   执行策略出参范型
     * @return
     */
    public <REQUEST, RESPONSE> RESPONSE chooseAndExecuteResp(String mark, REQUEST requestParam) {
        AbstractExecuteStrategy executeStrategy = choose(mark);
        return (RESPONSE) executeStrategy.executeResp(requestParam);
    }
}
