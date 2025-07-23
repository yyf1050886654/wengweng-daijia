package com.netease.daijia.biz.orderservice.common.constant;

/**
 * RocketMQ 订单服务常量类
 */
public final class OrderRocketMQConstant {

    /**
     * 订单服务相关业务 Topic Key
     */
    public static final String ORDER_DELAY_CLOSE_TOPIC_KEY = "daijia_order-service_delay-close-order_topic${unique-name:}";

    /**
     * 购票服务创建订单后延时关闭业务 Tag Key
     */
    public static final String ORDER_DELAY_CLOSE_TAG_KEY = "daijia_order-service_delay-close-order_tag${unique-name:}";

    /**
     * 购票服务创建订单后延时关闭业务消费者组 Key
     */
    public static final String TICKET_DELAY_CLOSE_CG_KEY = "daijia_order-service_delay-close-order_cg${unique-name:}";
}
