# framework-design-pattern
## 策略模式[[AbstractStrategyChoose.java](src/main/java/com/netease/daijia/framework/starter/designpattern/strategy/AbstractStrategyChoose.java)]
策略模式核心思想就是用Map去省略大量的if-else对于策略的判断逻辑，更加符合程序的开放封闭原则，对于扩展只需要继承，不需要修改已有逻辑。这里的策略模式也用了同样的思想，只不过更加花哨：
- 抽象策略[[AbstractExecuteStrategy.java](src/main/java/com/netease/daijia/framework/starter/designpattern/strategy/AbstractExecuteStrategy.java)]：作为策略的基类，保存了每个策略的唯一标识方便去策略池里面找，同时要提供不带返回值和带返回值的执行逻辑
- 策略工厂：维护了一个策略Map，通过监听自定义的bean初始化完成事件，只装入一次；根据每个策略的标识执行相应逻辑

```java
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
```
> 这里由于用了很多泛型，由于类型擦除，爆了很多warning
## Optional

比较优雅的NPE解决方案，比原来的判断==null要更高级。

### Optional创建方式
| 方法                             | 说明               | 示例                          | 适用场景                 |
|--------------------------------|------------------|-----------------------------|----------------------|
| `Optional.of(T value)`         | 创建非空值的 Optional  | `Optional.of("Hello")`      | **值一定非空**（空则抛 `NPE`） |
| `Optional.ofNullable(T value)` | 创建可能为空的 Optional | `Optional.ofNullable(null)` | **值可能为空**（最常用）       |
| `Optional.empty()`             | 创建空 Optional     | `Optional.empty()`          | 表示无值                 |

### Optional空值处理方式
| 方法                                           | 作用            | 示例                                               |
|----------------------------------------------|---------------|--------------------------------------------------|
| `orElse(T other)`                            | 值为空时返回默认值     | `opt.orElse("default")`                          |
| `orElseGet(Supplier<T> supplier)`            | 值为空时通过函数生成默认值 | `opt.orElseGet(() -> generateDefault())`         |
| `orElseThrow(Supplier<X> exceptionSupplier)` | 值为空时抛自定义异常    | `opt.orElseThrow(() -> new NotFoundException())` |
| `ifPresent(Consumer<T> action)`              | 值非空时执行操作      | `opt.ifPresent(System.out::println)`             |

### 链式方案

```
// 不优雅的逻辑
if (user != null && user.getAddress() != null) {
    String city = user.getAddress().getCity();
    if (city != null) System.out.println(city);
}
// 优雅处理
Optional.ofNullable(user)
    .map(User::getAddress)
    .map(Address::getCity)
    .ifPresent(System.out::println);
```

## 责任链模式[[AbstractChainContext.java](src/main/java/com/netease/daijia/framework/starter/designpattern/chain/AbstractChainContext.java)]
将多个顺序处理逻辑变成链状，也满足开闭原则，只要继承不用硬编码：
- 抽象责任链模板：每个责任链有固定的mark，如果有多条责任链，需要接口继承抽象责任链模板，给mark方法一个默认值，这样从这个接口实现的都会是一个责任链mark下的。
- 责任链执行逻辑：保存一个责任链对象池，直接顺序调用对应mark的责任链。

这里责任链执行逻辑用了几个小技巧：
- CommandLineRunner：在bean全部初始化就会执行，相比较于监听ApplicationReadyEvent更早，因为这个事件是在准备接受controller请求前才发布的；但对于责任链模型来说，这两者确实没什么区别，你甚至可以用@PostConstruct来替代。（这里有点问题需要讨论，在[framework-designpattern-remark.md](framework-designpattern-remark.md)）
- AbstractChainHandler<T> 继承了 Ordered：后续用这个值来比较从而给责任链执行排序，实际上跟springboot本身没什么关系
- 泛型擦除：我注意到这里public class AbstractChainContext<T> implements CommandLineRunner，泛型会不会影响bean的装载，虽然java在编译的时候会对泛型进行擦除，但是我不清楚springboot有没有保存的功能。于是我试了一下，搞了两条责任链，测试结果确实是只有一个bean。
- 用了前面定义的ApplicationContextHolder，所以责任链组件一定要定义为bean，加上@Component注解
```java
@Autowired
private AbstractChainContext<PayChainParam> payChainContext;  // 指定不同的泛型
@Autowired
private AbstractChainContext<RefundChainParam> refundChainContext;

@Test
public void designPatternTest(){
    Map<String, AbstractChainHandler> chainFilterMap = ApplicationContextHolder.getBeansOfType(AbstractChainHandler.class);
    System.out.println("<UNK>" + chainFilterMap.size() + "<UNK>");
    payChainContext.executeChain("TestPayChain", new PayChainParam());
    // 下面这两个是相同的
//        System.out.println(payChainContext.getInstance().size());
//        System.out.println(refundChainContext.getInstance().size());


}
```