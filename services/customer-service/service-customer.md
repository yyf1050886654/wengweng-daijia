# service-customer
## 分库分表[[shardingsphere-config.yaml](src/main/resources/shardingsphere-config.yaml)]
原理详情请见（[framework-database.md](../../frameworks/database/framework-database.md)），这里只强调业务。分库分表主要分的是用户信息，这就涉及到主键和分片键的选择了。
- 首先主键那肯定是id，这里用的id得是前文说的雪花算法分布式id，如果用本地自增id，那就会重复。
- 对于分片键：如果我们要有多种登录方式，例如手机号，邮箱，身份证号，在登录去查询的时候由于分库分表了，肯定没法根据手机号去计算分片到对应的库和表。
如果要用id作为分片键，那就要设计三张表作为分片映射表（有点类似mysql的回表，通过索引找到了映射后的id，再根据主键索引去找），就存手机号、邮箱、身份证和用户id的映射关系；
分片键也是这些。

那么登录的查询过程就是这样的：
- 用户输入手机号、邮箱和密码
- 后端通过判断包不包含@来看是否是邮箱，再通过对应的逻辑去分片映射表去找，通过对分片键（邮箱，手机号）查找id
- 找到id就可以知道存在哪个库哪个表了，去检查有没有
- 设置登录态，redis放jwt生成的token，设置超时时间

## 查询用户的缓存穿透
恶意攻击可能会一直查询一个不存在的用户，导致每次都落库去查询，给mysql造成压力。一般解决方法有两种：缓存空值和布隆过滤器。这里由于前面starter里面定义了布隆过滤器，那就用这个。

由于注销功能的存在，可以删除账号，但是布隆过滤器已经缓存了这部分数据，且不好删除；为了解决这个问题，作者用了redis set来辅助这部分内容。

由于注销的人数也可能很多，为了避免一个set装太多查询效率降低，这里也是用了分片的思想，把注销的用户名通过hash打散。主要程序如下：
```java
/**
 * 注册布隆过滤器bean
 */
@Bean
public RBloomFilter<String> userRegisterCachePenetrationBloomFilter(RedissonClient redissonClient, UserRegisterBloomFilterProperties userRegisterBloomFilterProperties) {
RBloomFilter<String> cachePenetrationBloomFilter = redissonClient.getBloomFilter(userRegisterBloomFilterProperties.getName());
cachePenetrationBloomFilter.tryInit(userRegisterBloomFilterProperties.getExpectedInsertions(), userRegisterBloomFilterProperties.getFalseProbability());
return cachePenetrationBloomFilter;
}

/**
 * 主要业务代码
 */
@Override
public Boolean hasUsername(String username) {
    // 第一步先去布隆过滤器看有没有
    boolean hasUsername = userRegisterCachePenetrationBloomFilter.contains(username);
    if (hasUsername) {
        // 如果布隆过滤器有，再去判断是不是注销用户
        StringRedisTemplate instance = (StringRedisTemplate) distributedCache.getInstance();
        // 如果set里面有那就是注销用户，如果没有就是存在这个用户，所以要取非
        return !instance.opsForSet().isMember(USER_REGISTER_REUSE_SHARDING_KEY + hashShardingIdx(username), username);
    }
    // 如果布隆过滤器没有，那就百分百没有
    return false;
}
```

> set在注销的时候缓存username，在注册的时候删除缓存。换句话说，如果确实存在set里面必然没有注册，如果不存在set那可能有也可能没有，因为布隆过滤器自带误差，有5%可能会被绕过。这里最好做一个查库的动作。

## 责任链校验
逻辑设计见（[framework-designpattern.md](../../frameworks/designpattern/framework-designpattern.md)），这里只讲注册业务下的责任链校验：
- 首先接口扩展原先接口，给了一个默认的mark返回值，标记不同的链，后续实现这个接口的时候可以不用写mark方法
- 第一步是校验参数
- 其次是看是否存在这个username，就调用上面的方法
- 最后看注销次数是否过多，超过五次就不让再注册了（这部分业务有点牵强了，感觉是凑上来的）
调用只用abstractChainContext.handler(UserChainMarkEnum.USER_REGISTER_FILTER.name(), requestParam);