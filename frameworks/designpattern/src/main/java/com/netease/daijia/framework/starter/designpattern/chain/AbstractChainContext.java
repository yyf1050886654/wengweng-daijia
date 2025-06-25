package com.netease.daijia.framework.starter.designpattern.chain;

import com.netease.daijia.framework.starter.bases.ApplicationContextHolder;
import com.netease.daijia.framework.starter.convention.exception.ServiceException;
import org.springframework.boot.CommandLineRunner;
import org.springframework.util.CollectionUtils;

import java.util.*;
import java.util.stream.Collectors;

/**
 * 责任链模式抽象上下文
 * @param <T> 由于泛型擦除的原因，这里自动装配只会装配一个bean
 */
public class AbstractChainContext<T> implements CommandLineRunner {
    /**
     * 责任链装配池
     */
    private final Map<String, List<AbstractChainHandler>> abstractChainHandlerContainer = new HashMap<>();

    public void executeChain(String mark, T executeChainParam) {
        List<AbstractChainHandler> abstractChainHandlers = abstractChainHandlerContainer.get(mark);
        if (CollectionUtils.isEmpty(abstractChainHandlers)) {
            throw new ServiceException(String.format("[%s] Chain of Responsibility ID is undefined.", mark));
        }
        abstractChainHandlers.forEach(handler -> handler.doChain(executeChainParam));
    }

    @Override
    public void run(String... args) throws Exception {
        Map<String, AbstractChainHandler> chainFilterMap = ApplicationContextHolder.getBeansOfType(AbstractChainHandler.class);
        chainFilterMap.forEach((beanName, bean) -> {
            List<AbstractChainHandler> abstractChainHandlers = abstractChainHandlerContainer.get(bean.mark());
            if (CollectionUtils.isEmpty(abstractChainHandlers)) {
                abstractChainHandlers = new ArrayList<>();
            }
            abstractChainHandlers.add(bean);
            // 根据继承的Ordered接口排序
            List<AbstractChainHandler> sortedAbstractChainHandlers = abstractChainHandlers.stream()
                    // 重写排序接口
                    .sorted(Comparator.comparingInt(AbstractChainHandler::getOrder))
//                    // 效果等同于下面的
//                    .sorted(new Comparator<>() {
//                        @Override
//                        public int compare(AbstractChainHandler o1, AbstractChainHandler o2) {
//                            return o1.getOrder() - o2.getOrder();
//                        }
//                    })
                    .collect(Collectors.toList());
            abstractChainHandlerContainer.put(bean.mark(), sortedAbstractChainHandlers);
        });
    }
}
