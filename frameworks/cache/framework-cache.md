# framework-cache
## 【重点】safeGet[[RedisTemplateProxy.java](src/main/java/com/netease/daijia/framework/starter/cache/RedisTemplateProxy.java)]
这段代码基本解决了缓存穿透，缓存击穿的问题：
- 缓存穿透：利用布隆过滤器，同时解决了布隆过滤器无法删除的问题，这里给了类似黑名单的机制，能够将不在布隆过滤器的放在另一个函数里，这样也能防止缓存穿透
- 缓存击穿：利用分布式锁+双重校验锁缓存数据，双重校验在获取锁之后，防止的是两次校验中间别的线程已经更新完了
核心逻辑如下：
```java
@Override
public <T> T safeGet(String key, Class<T> clazz, CacheLoader<T> cacheLoader, long timeout, TimeUnit timeUnit,
                     RBloomFilter<String> bloomFilter, CacheGetFilter<String> cacheCheckFilter, CacheGetIfAbsent<String> cacheGetIfAbsent) {
    T result = get(key, clazz);
    // 条件1：如果result非空，直接返回
    // 条件2：如果布隆过滤器认为没有这个key，直接返回空值
    // 条件3：自定义过滤器强制返回空，用于解决布隆过滤器的删除问题。
    // 例如key1原本在布隆过滤器，现在要删除了，条件2肯定是不满足的，这个时候就要自定义一个过滤器去阻止这个key的访问
    if (!CacheUtil.isNullOrBlank(result)
            || Optional.ofNullable(bloomFilter).map(filter -> !filter.contains(key)).orElse(false)
            || Optional.ofNullable(cacheCheckFilter).map(filter -> filter.filter(key)).orElse(false)) {
        return result;
    }
    // 分布式锁
    RLock lock = redissonClient.getLock(SAFE_GET_DISTRIBUTED_LOCK_KEY_PREFIX + key);
    lock.lock();
    try {
        // 双重判定，如果有就直接返回，减少数据库操作
        if (CacheUtil.isNullOrBlank(result = get(key, clazz))) {
            // 通过cacheLoader去获取数据
            result = loadAndSet(key, cacheLoader, timeout, timeUnit, true, bloomFilter);
            // 如果cacheLoader还是没有数据，执行cacheGetIfAbsent定义的后逻辑
            if (!CacheUtil.isNullOrBlank(result)) {
                Optional.ofNullable(cacheGetIfAbsent).ifPresent(each -> each.execute(key));
            }
        }
    } finally {
        lock.unlock();
    }
    return result;
}
```
## Redis的序列化[[RedisKeySerializer.java](src/main/java/com/netease/daijia/framework/starter/cache/RedisKeySerializer.java)]
这里用的是stringRedisTemplate，针对key做了一些模块的序列化，估计是考虑到作为一个中间组件，key不加前缀可能会在redis重复。特意为了加前缀写的自定义序列化：
- 实现了InitializingBean接口：由于序列化模块肯定是要被装配成一个bean的，实现这个接口可以在初始化的中间阶段填入必要属性（例如字符集的设置）
- 实现RedisSerializer<String>接口：重写序列化和反序列化方法，核心都是string -> byte[]的往返。

> @ConfigurationProperties 和 @EnableConfigurationProperties:  
> 这里小提一嘴这两者，ConfigurationProperties是读取当前路径下yml文件，然后装配进config中，他必须要是一个bean，一般用@Configuration注解  
> 今天了解到还可以用EnableConfigurationProperties注解，在另一个bean中就可以用到yml文件的配置

## 泛型类型擦除的解决方法[[FastJson2Util.java](src/main/java/com/netease/daijia/framework/starter/cache/toolkit/FastJson2Util.java)]
诸如List<Map<String, Student>>这种复合泛型在fastjson是没法反序列化的，例如：
```java
List<Map<String, PayChainParam>> list = new ArrayList<>();
Map<String, PayChainParam> map = new HashMap<>();
map.put("key1", new PayChainParam("123456", 1, "yangyifan"));
map.put("key2", new PayChainParam("654321", 2, "yangyifan"));
list.add(map);
redisTemplateProxy.put("test", list, 100, TimeUnit.MINUTES);
// 底层用的JSON.parseObject(value, nestedType)，是无法解包到Map<String, PayChainParam>下的
List<Map<String, PayChainParam>> test = redisTemplateProxy.get("test", List.class);
System.out.println(test.get(0).getClass()); // class com.alibaba.fastjson2.JSONObject
```
test这个list其实是List<JSONObject>，可能Map层就获取不到了，一定是无法装配到PayChainParam这个参数的。但是可以用一个循环去装配这个：
```java
public static Type buildType(Type... types) {
    ParameterizedTypeImpl beforeType = null;
    if (types != null && types.length > 0) {
        if (types.length == 1) {
            return new ParameterizedTypeImpl(new Type[]{null}, null, types[0]);
        }
        for (int i = types.length - 1; i > 0; i--) {
            beforeType = new ParameterizedTypeImpl(new Type[]{beforeType == null ? types[i] : beforeType}, null, types[i - 1]);
        }
    }
    return beforeType;
}
```
我尝试了一下，这个方法本身是没什么毛病的，但是作者在redis里面用的有问题，Type... types只会传一个class，实际上List<Map<String, Student>>这种需要四个参数，例如：
```java
Type nestedType = FastJson2Util.buildType(
        List.class,
        Map.class,
        String.class,
        Student.class
);

// 作者用法：我认为跟原来没有区别，只传递了一个class
@Override
public <T> T get(String key, Class<T> clazz) {
    String value = stringRedisTemplate.opsForValue().get(key);
    // 反序列化，避免擦除类型，使得复杂嵌套类型例如List<Map<String, Student>>也能被装配
    // 但是这里测试了一下，由于参数Class<T> clazz只能装一个，所以只能输入类似List.class，其实和普通的没什么区别
    return JSON.parseObject(value, FastJson2Util.buildType(clazz));
}
```
