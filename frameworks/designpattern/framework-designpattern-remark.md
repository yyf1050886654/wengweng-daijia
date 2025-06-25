# 问题1
我有一个实现了ApplicationContextAware接口，相当于把ApplicationContext保存并且暴露了，另外一个类实现InitializingBean，但是用到了前面实现ApplicationContextAware接口的类，为什么会空指针异常，难道不是aware比InitializingBean先吗。例子如下：
```java
@Component
public class ServiceA implements InitializingBean {
    @Override
    public void afterPropertiesSet() {
        // 假设 ContextHolder 尚未初始化
        ApplicationContext ctx = ContextHolder.getContext(); // 返回 null
        ctx.getBean(...); // 抛出 NullPointerException
    }
}

@Component
public class ContextHolder implements ApplicationContextAware {
    private static ApplicationContext context;

    @Override
    public void setApplicationContext(ApplicationContext ctx) {
        context = ctx; // 实际赋值发生在此
    }
}
```
## 回答

这里有个误区：我认为的bean的初始化是全局的，但其实是单个bean的，只有单个bean里面先Aware再InitializingBean，但是在这个场景中不是，它取决于类扫描顺序，所以有先后初始化。

## 解决方法
解决方法有两种：
- 一个bean同时实现InitializingBean, ApplicationContextAware，这样就可以严格按照bean的生命周期来：
```java
@Component
public class FormSubmitHandlerFactory implements InitializingBean, ApplicationContextAware {

    private static final
    Map<String, FormSubmitHandler<Serializable>> FORM_SUBMIT_HANDLER_MAP = new HashMap<>(8);

    private ApplicationContext appContext;

    /**
     * 根据提交类型获取对应的处理器
     *
     * @param submitType 提交类型
     * @return 提交类型对应的处理器
     */
    public FormSubmitHandler<Serializable> getHandler(String submitType) {
        return FORM_SUBMIT_HANDLER_MAP.get(submitType);
    }

    @Override
    public void afterPropertiesSet() {
        // 将 Spring 容器中所有的 FormSubmitHandler 注册到 FORM_SUBMIT_HANDLER_MAP
        appContext.getBeansOfType(FormSubmitHandler.class)
                  .values()
                  .forEach(handler -> FORM_SUBMIT_HANDLER_MAP.put(handler.getSubmitType(), handler));
    }

    @Override
    public void setApplicationContext(@NonNull ApplicationContext applicationContext) {
        appContext = applicationContext;
    }
}
```
- 用自定义事件来完成，或者CommandLineRunner