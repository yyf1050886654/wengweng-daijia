# framework-distributed-id
## 推特雪花算法[[Snowflake.java](src/main/java/com/netease/daijia/framework/starter/distributedid/core/snowflake/Snowflake.java)]
分布式id出现是为了解决多个服务器用uuid可能冲突的问题，例如一个服务集群两个jvm都UUID随机到了一样的，这样持久化到数据库就会有问题，而且uuid太长了，也无法控制自增。
雪花算法的优点：
- 趋势自增，对于mysql的b+树效率更高
- 吞吐量大
- 不依赖数据库的自增，完全由内存生成
### 基本思想
![img.png](assets/QQ_1750940374635.png)

符号位+时间戳+机房号+主机号+序列号
- 时间戳作为高位确保了一定是自增的
- 序列号为10位，意味着一毫秒的qps为4096，如果高于这个值雪花算法会失效
- 机房号+主机号作为标识号：可以分为预分配和动态分配，像这种机房号+主机号就是预分配，但是由于服务是不断变化的就需要别的方法。
在Mybatis-Plus中，用的是MAC地址+pid进程号来实现的[[MacAndPidWorkIdChoose.java](src/main/java/com/netease/daijia/framework/starter/distributedid/core/snowflake/MacAndPidWorkIdChoose.java)]。
查了资料这种情况仍可能会冲突，因为k8s在扩容的时候可能会复制进程，使得pid相同，当在同一台正在扩容的k8s机器上时序列号也相同就重复了，虽然概率很小但不为0。要实现完全不冲突，就要用中间件例如zookeeper或redis做一些类似分布式锁的操作获取标识号。

### 核心实现

```java
public synchronized long nextId() {
    long timestamp = genTime();
    // 由于服务器端时钟原因发生倒退
    if (timestamp < this.lastTimestamp) {
        if (this.lastTimestamp - timestamp < timeOffset) {
            // 容忍指定的回拨，避免NTP校时造成的异常
            timestamp = lastTimestamp;
        } else {
            // 如果服务器时间有问题(时钟后退) 报错。
            throw new IllegalStateException(StrUtil.format("Clock moved backwards. Refusing to generate id for {}ms", lastTimestamp - timestamp));
        }
    }
    // 并发量极高，与上一个id的时间戳相同
    if (timestamp == this.lastTimestamp) {
        // 序列号递增，与SEQUENCE_MASK=4095逐位与，超过了4096就会溢出，sequence为0
        final long sequence = (this.sequence + 1) & SEQUENCE_MASK;
        // 溢出了就要等一毫秒到下一个时间戳，这种情况单机qps得超过4096*60=25w，并发量要求非常高
        if (sequence == 0) {
            timestamp = tilNextMillis(lastTimestamp);
        }
        this.sequence = sequence;
    } else {
        // 在低速模式下，序列号都会为0，所以总是偶数，可以随机一个
        if (randomSequenceLimit > 1) {
            sequence = RandomUtil.randomLong(randomSequenceLimit);
        } else {
            sequence = 0L;
        }
    }
    lastTimestamp = timestamp;
    // 位运算拼接
    return ((timestamp - twepoch) << TIMESTAMP_LEFT_SHIFT) | (dataCenterId << DATA_CENTER_ID_SHIFT) | (workerId << WORKER_ID_SHIFT) | sequence;
}
```

### redis+lua脚本处理标识号[[LocalRedisWorkIdChoose.java](src/main/java/com/netease/daijia/framework/starter/distributedid/core/snowflake/LocalRedisWorkIdChoose.java)]
标识同样是机房号5位+主机号5位，从0和0开始算起，一个服务启动了就为0，1。当主机号满了31就增加机房，以此类推。满了1024就从头开始。通过lua脚本来满足原子性，但是还是有问题，标识号的无法回收，服务是否下线也无法感知。

例如两个服务，一个重启了1024次，那就又重复了，但是这种思想可以参考。


## 美团Leaf