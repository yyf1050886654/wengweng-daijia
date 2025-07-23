# framework-idempotent
## 注解与aop[[IdempotentAspect.java](src/main/java/com/netease/daijia/framework/starter/idempotent/core/IdempotentAspect.java)]
纯八股，不多赘述
## 简单工厂模式[[IdempotentExecuteHandlerFactory.java](src/main/java/com/netease/daijia/framework/starter/idempotent/core/IdempotentExecuteHandlerFactory.java)]
注解使用场景有很多，场景和方法组合起来有五种，这里用简单工厂switch就可以了
```
switch (scene) {
    case RESTAPI -> {
        switch (type) {
            // 这里getBean写实现类更好
            case PARAM -> result = ApplicationContextHolder.getBean(IdempotentParamService.class);
            case TOKEN -> result = ApplicationContextHolder.getBean(IdempotentTokenService.class);
            case SPEL -> result = ApplicationContextHolder.getBean(IdempotentSpELByRestAPIExecuteHandler.class);
            default -> {
            }
        }
    }
    case MQ -> result = ApplicationContextHolder.getBean(IdempotentSpELByMQExecuteHandler.class);
    default -> {
    }
}
```
## 【重要】幂等解决方案
### 分布式锁[[IdempotentParamExecuteHandler.java](src/main/java/com/netease/daijia/framework/starter/idempotent/core/param/IdempotentParamExecuteHandler.java)]
同一个接口，先用反射拿到servletPath和入参，再结合jwt去拿到用户id，用这两者就能保证分布式锁key的唯一性。aop逻辑around，处理后或者抛出异常了都要释放分布式锁。

我个人觉得分布式锁这种方法无法处理所有的情况：仅依赖分布式锁无法覆盖“请求间隔大于处理时间”的场景，当第一个请求处理完成并释放锁后，第二个相同参数的请求才到达，此时锁已释放，系统无法识别这是重复请求。
锁机制仅解决并发执行期间的互斥问题，而非业务状态的持久化追踪。因此在用这个方法的时候一定要去看数据库是否落库，尤其是insert类的方法。删如果重复操作了大不了报错；改幂等可以认为是用户改了两次，只有增收的影响可能大
```java
/**
 * 预处理逻辑
 */
@Override
public void handler(IdempotentParamWrapper wrapper) {
    String lockKey = wrapper.getLockKey();
    RLock lock = redissonClient.getLock(lockKey);
    if (!lock.tryLock()) {
        throw new ClientException(wrapper.getIdempotent().message());
    }
    IdempotentContext.put(LOCK, lock);
}

/**
 * 后处理逻辑
 */
@Override
public void postProcessing() {
    RLock lock = null;
    try {
        lock = (RLock) IdempotentContext.getKey(LOCK);
    } finally {
        if (lock != null) {
            lock.unlock();
        }
    }
}
```
### token[[IdempotentTokenExecuteHandler.java](src/main/java/com/netease/daijia/framework/starter/idempotent/core/token/IdempotentTokenExecuteHandler.java)]
在用户的一个会话刚开始的时候去请求一个token，同时后端在redis里面缓存这个token，前端以后的每次请求都带上这个。幂等处理进入业务之前尝试删除redis中这个token，肯定只能删除成功一次，以此来达到幂等。

这个方式也有缺点，如果一个会话内有多个接口要进行幂等处理怎么办。最好是按照业务一次缓存多个token，但是配置成一个注解来说这种有点困难了，可能需要单独处理。

```java
@Override
public void handler(IdempotentParamWrapper wrapper) {
    HttpServletRequest request = ((ServletRequestAttributes) (RequestContextHolder.currentRequestAttributes())).getRequest();
    String token = request.getHeader(TOKEN_KEY);
    // 获取token
    if (StrUtil.isBlank(token)) {
        token = request.getParameter(TOKEN_KEY);
        if (StrUtil.isBlank(token)) {
            throw new ClientException(BaseErrorCode.IDEMPOTENT_TOKEN_NULL_ERROR);
        }
    }
    // 尝试删除redis
    Boolean tokenDelFlag = distributedCache.delete(token);
    if (!tokenDelFlag) {
        // 删除不成功抛异常
        String errMsg = StrUtil.isNotBlank(wrapper.getIdempotent().message())
                ? wrapper.getIdempotent().message()
                : BaseErrorCode.IDEMPOTENT_TOKEN_DELETE_ERROR.message();
        throw new ClientException(errMsg, BaseErrorCode.IDEMPOTENT_TOKEN_DELETE_ERROR);
    }
}
```
### 状态机驱动幂等[[IdempotentSpELByMQExecuteHandler.java](src/main/java/com/netease/daijia/framework/starter/idempotent/core/spel/IdempotentSpELByMQExecuteHandler.java)]
这里主要讲mq中的幂等，学习成分偏多，一般重复消费mq应该有相关的处理方法，例如手动ack。这里用aop做兜底。

处理方式有点像有状态的分布式锁，在业务代码执行前去缓存一个消费中状态，setIfAbsent（如果不存在这个键就缓存，否则返回false），消费中和消费结束两种状态都会返回false，如果是消费结束那直接跳过，完成幂等；如果还在消费，那就抛一个异常，方便rocketmq重新投递重新消费。

处理逻辑如下：
- 首次消费：状态从无→CONSUMING，执行业务后更新为CONSUMED。
- 重复消费：
  - 若状态为CONSUMED → 直接跳过（幂等生效）。
  - 若状态为CONSUMING → 说明前一次消费未完成，抛出RepeatConsumptionException（等待或延迟重试）。
  - 若状态为ERROR → 允许重试或人工干预。

```java
@Override
public void handler(IdempotentParamWrapper wrapper) {
    String uniqueKey = wrapper.getIdempotent().uniqueKeyPrefix() + wrapper.getLockKey();
    // 将setnx和get用lua脚本原子化
    String absentAndGet = this.setIfAbsentAndGet(uniqueKey, IdempotentMQConsumeStatusEnum.CONSUMING.getCode(), TIMEOUT, TimeUnit.SECONDS);

    if (Objects.nonNull(absentAndGet)) {
        boolean error = IdempotentMQConsumeStatusEnum.isError(absentAndGet);
        LogUtil.getLog(wrapper.getJoinPoint()).warn("[{}] MQ repeated consumption, {}.", uniqueKey, error ? "Wait for the client to delay consumption" : "Status is completed");
        throw new RepeatConsumptionException(error);
    }
    IdempotentContext.put(WRAPPER, wrapper);
}

@Override
public void postProcessing() {
    IdempotentParamWrapper wrapper = (IdempotentParamWrapper) IdempotentContext.getKey(WRAPPER);
    if (wrapper != null) {
        Idempotent idempotent = wrapper.getIdempotent();
        String uniqueKey = idempotent.uniqueKeyPrefix() + wrapper.getLockKey();
        try {
            distributedCache.put(uniqueKey, IdempotentMQConsumeStatusEnum.CONSUMED.getCode(), idempotent.keyTimeout(), TimeUnit.SECONDS);
        } catch (Throwable ex) {
            LogUtil.getLog(wrapper.getJoinPoint()).error("[{}] Failed to set MQ anti-heavy token.", uniqueKey);
        }
    }
}
```