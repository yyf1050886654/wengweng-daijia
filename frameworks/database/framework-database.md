# framework-database
## sharding-sphere自定义哈希分片算法[[CustomDbHashModShardingAlgorithm.java](src/main/java/com/netease/daijia/framework/starter/database/algorithm/sharding/CustomDbHashModShardingAlgorithm.java)]
### 算法本身
CustomDbHashModShardingAlgorithm继承StandardShardingAlgorithm<Comparable<?>>，需要重写doSharding方法，这里使用了Comparable<?>这个泛型有以下几个原因：
- 数据库分片键类型是多样的，Integer，String，Date都是可能的，用这个保证最大兼容可能
- 实现了这个接口的字面意思也都是可比较的，才能直接使用 compareTo() 方法进行大小比较，例如一些范围查询

重写doSharding方法：
- 取值哈希 hash % shardingCount → 确定数据在全局分片中的位置
- 结果 / tableShardingCount → 定位到具体数据库（如 0~15 → 库0, 16~31 → 库1）
- 通过后缀匹配可用的数据源名称

```java
/**
 * @param availableTargetNames 数据库名列表
 * @param shardingValue 分片算法的动态输入参数，在 SQL 执行时由 ShardingSphere 解析生成，包含分片键的实时取值和上下文
 * @return 匹配的数据库名
 */
@Override
public String doSharding(final Collection<String> availableTargetNames, final PreciseShardingValue<Comparable<?>> shardingValue) {
    String suffix = String.valueOf(hashShardingValue(shardingValue.getValue()) % shardingCount / tableShardingCount);
    return ShardingAutoTableAlgorithmUtil.findMatchedTargetName(availableTargetNames, suffix, shardingValue.getDataNodeInfo()).orElse(null);
}
```
> 上面这个仅仅是分库算法，对于shardingValue做了哈希；分表算法定义的是预定义的hash，逻辑同样是shardingValue.getValue()) % shardingCount。
### sharding-sphere如何配置

#### 数据库列表配置
```yaml
spring:
  shardingsphere:
    datasource:
      names: ds0, ds1  # 数据源逻辑名称
      ds0:  # 第一个物理库
        type: com.zaxxer.hikari.HikariDataSource
        driver-class-name: com.mysql.cj.jdbc.Driver
        jdbc-url: jdbc:mysql://localhost:3306/db0?useSSL=false&serverTimezone=UTC
        username: root
        password: root
      ds1:  # 第二个物理库（结构同 ds0）
        jdbc-url: jdbc:mysql://localhost:3306/db1?useSSL=false&serverTimezone=UTC
        driver-class-name: com.mysql.cj.jdbc.Driver
        username: root
        password: root
```

#### 分片规则定义
| **路由目标**  | **配置位置**           | **算法实现**                       | **输出结果**  |
|-----------|--------------------|--------------------------------|-----------|
| 数据库（分库）   | `databaseStrategy` | 返回数据库名（如 `ds0`）                | 定位物理数据库实例 |
| 数据表（分表）   | `tableStrategy`    | 返回表名（如 `t_order_1`）            | 定位物理表     |
| 库+表（复合策略） | `complex`          | 返回 `数据库.表名`（如 `ds0.t_order_1`） | 完整物理节点定位  |
分片键选择高频查询字段（如 user_id），避免跨分片查询

算法类型：INLINE：
- INLINE：行表达式（灵活简洁），例如ds$->{user_id % 2} 
- HASH_MOD：哈希取模（等价于 INLINE 的 % 操作）
- COMPLEX：多字段组合分片（如 user_id + order_id）
- 自定义：需要继承对应算法接口，重写getType方法
```yaml
rules:
  sharding:
    tables:
      t_order:
        actual-data-nodes: ds$->{0..1}.t_order_$->{0..1}  # 物理节点：2库 × 2表
        # 分库策略（按 user_id 取模）
        database-strategy:
          standard:
            sharding-column: user_id  # 分片键
            sharding-algorithm-name: db-inline  # 分片算法，可以是预定义的也可以用自己重写的
        # 分表策略（按 order_id 取模）
        table-strategy:
          standard:
            sharding-column: order_id
            sharding-algorithm-name: table-inline
    # 分片算法定义
    sharding-algorithms:
      db-inline:
        type: INLINE
        props:
          algorithm-expression: ds$->{user_id % 2}  # 结果 0 → ds0，1 → ds1
      table-inline:
        type: INLINE
        props:
          algorithm-expression: t_order_$->{order_id % 2}  # 结果 0 → t_order_0，1 → t_order_1
    # 分布式主键生成（Snowflake）
    key-generators:
      snowflake:
        type: SNOWFLAKE
        props:
          worker-id: 123
```

#### 读写分离配置
sharding-sphere作为一个路由中间件，只负责配置读写路由，但是主从同步本身依靠的是mysql自身实现，例如通过binlog
```yaml
rules:
  readwrite-splitting:
    data-sources:
      ds0:  # 读写分离逻辑数据源名
        dynamic: true  # 动态感知主从状态
        write-data-source-name: ds0-write  # 主库
        read-data-source-names: ds0-read1, ds0-read2  # 从库
      ds1:  # 第二个逻辑数据源（配置同 ds0）
        write-data-source-name: ds1-write
        read-data-source-names: ds1-read1, ds1-read2
    load-balancers:  # 从库负载均衡策略
      ds0:
        type: ROUND_ROBIN  # 轮询
      ds1:
        type: RANDOM  # 随机
```

## 元数据处理器[[MyMetaObjectHandler.java](src/main/java/com/netease/daijia/framework/starter/database/handler/MyMetaObjectHandler.java)]
bo实体有一些共同字段，例如create_time,update_time,is_del这种，可以写一个基类，别的实体类都来继承。为了方便业务逻辑，不用时时刻刻都写业务代码来更新这几个字段，可以配置一个bean:

```java
public class MyMetaObjectHandler implements MetaObjectHandler {

    /**
     * 数据新增时填充
     *
     * @param metaObject
     */
    @Override
    public void insertFill(MetaObject metaObject) {
        this.strictInsertFill(metaObject, "createTime", Date.class, new Date());
        this.strictInsertFill(metaObject, "updateTime", Date.class, new Date());
        this.strictInsertFill(metaObject, "isDeleted", Integer.class, 0);
    }

    /**
     * 数据修改时填充
     *
     * @param metaObject
     */
    @Override
    public void updateFill(MetaObject metaObject) {
        this.strictInsertFill(metaObject, "updateTime", Date.class, new Date());
    }
}
```