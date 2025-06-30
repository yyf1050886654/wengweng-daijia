# 嗡嗡代驾
1. 微服务层：服务发现用eureka，配置保存用apollo，服务调用用grpc；限流熔断用sentinel；分布式事务用seata
2. orm层：redis作为缓存和地理搜索工具，mongodb记录路线，mysql+sharingsphere分库分表用来保存结构化数据，canal用来做数据一致性。
3. mq：rocketmq做流量削峰，做订单延迟删除，做合并多个mongodb写请求变为一次写入
4. 分布式id：雪花算法+美团leaf
5. websocket解决司机抢单后乘客端的消息推送、minio处理上传、腾讯云解锁识别等功能
6. 动态线程池

[framework-base.md](frameworks/base/framework-base.md)

[framework-designpattern.md](frameworks/designpattern/framework-designpattern.md)

[framework-cache.md](frameworks/cache/framework-cache.md)

[framework-distributedid.md](frameworks/distributedid/framework-distributedid.md)

[framework-database.md](frameworks/database/framework-database.md)

[framework-idempotent.md](frameworks/idempotent/framework-idempotent.md)

[service-customer.md](services/customer-service/service-customer.md)