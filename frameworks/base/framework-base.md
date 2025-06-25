# frameworks_base
## 条件装配

- @ConditionalOnBean：如果满足注释里的条件就装配，bean可以按class也可以按name，默认是数组{}
- @ConditionalOnMissingBean：如果有装配了对应的bean就不装配了
- @ConditionalOnClass：用于在类路径中存在指定的类时才会应用相应的配置
- @ConditionalOnMissingClass：如果类路径有对应的class就不装配了
- @ConditionalOnProperty：yml文件有对应属性值来决定是否应用某个配置

原理：最核心的注解来自于@Conditional

```java
@Target({ElementType.TYPE, ElementType.METHOD})
@Retention(RetentionPolicy.RUNTIME)
@Documented
public @interface Conditional {
    Class<? extends Condition>[] value();
}
```

每一个条件装配注解都会带上一个@Conditional，来指定一个条件匹配逻辑类，比如这里springboot给出的就继承自SpringBootCondition，bean的就与OnBeanCondition有关，class的就与OnClassCondition有关。这些类会重写SpringBootCondition的match方法，分别从spring ioc容器、classpath当前路径的类加载器以及yml解析文件中查找，返回一个bool值，表示有没有匹配上。

但是可能会出现问题，这里都实现了aware接口，表示在bean的初始化阶段就会判定条件装配，如果有刻意在bean装入完成后再去装配的就会出现问题。这里有一个先后的问题。解决方法是指定order。

## ApplicationContextHolder

实现了ApplicationContextAware接口，在类加载的第一步就会通过回调函数将其转化为项目内的静态引用（暴露为静态接口），方便后续获取bean的上下文。

根据 Spring 容器的生命周期机制，ApplicationContext 的创建时机早于任何 Bean 的初始化，而 ApplicationContextAware 接口的调用发生在 Bean 生命周期的依赖注入完成后、初始化回调（如 @PostConstruct）之前。此时注入的 ApplicationContext 是容器初始化时创建的同一个实例，后续所有 Bean 的依赖注入均基于此上下文。

> 这里复习一下bean的生命周期：
> 1. 容器启动 -> 通过反射api构建bean的实例
> 2. 依赖注入
> 3. 执行各种aware接口，例如beanname，beanclassloader，也包括上面这个ApplicationContextAware
> 4. 执行实现BeanPostProcessor接口的postProcessBeforeInitialization，表示在真正初始化之前做一些工作
> 5. 自己定义的InitializingBean以及xml文件定义的init-method
> 6. 执行BeanPostProcessor接口的postProcessAfterInitialization，表示初始化后处理
> 7. 使用中
> 8. 销毁：自己定义的DisposableBean以及xml文件定义的destory-method

## ApplicationReadyEvent

ApplicationReadyEvent仅在容器完全启动时触发一次。一般顺序是：
- ApplicationStartingEvent  
- → ApplicationEnvironmentPreparedEvent  
- → ContextRefreshedEvent：在 Spring 容器刷新后触发（Bean 已初始化，但外部服务未完全就绪）
- → ApplicationStartedEvent：在容器刷新后、Runner 接口执行前触发
- → ApplicationReadyEvent  // 最终事件

但是这里ApplicationContentPostProcessor仍然认为可能会触发多次，甚至用了原子类进行cas操作确保只会触发一次。虽然有过度设计的嫌疑，但是还是可以学习和探讨一下的。

有以下场景可能会重复触发ApplicationReadyEvent事件：
- 手动刷新ApplicationContext，调用了Application.refresh
- k8s探针多次试探，这个在实习的时候看到过
- 存在父子容器

