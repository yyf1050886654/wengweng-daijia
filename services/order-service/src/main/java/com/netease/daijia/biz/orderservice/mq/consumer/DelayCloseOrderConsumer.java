package com.netease.daijia.biz.orderservice.mq.consumer;

import com.alibaba.fastjson2.JSON;
import com.netease.daijia.biz.orderservice.common.constant.OrderRocketMQConstant;
import com.netease.daijia.biz.orderservice.mq.domain.MessageWrapper;
import com.netease.daijia.biz.orderservice.mq.event.DelayCloseOrderEvent;
import com.netease.daijia.biz.orderservice.service.OrderInfoService;
import com.netease.daijia.framework.starter.idempotent.annotation.Idempotent;
import com.netease.daijia.framework.starter.idempotent.enums.IdempotentSceneEnum;
import com.netease.daijia.framework.starter.idempotent.enums.IdempotentTypeEnum;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.rocketmq.spring.annotation.RocketMQMessageListener;
import org.apache.rocketmq.spring.core.RocketMQListener;
import org.springframework.stereotype.Component;


/**
 * 延迟关闭订单消费者
 */
@Slf4j
@Component
@RequiredArgsConstructor
@RocketMQMessageListener(
        topic = OrderRocketMQConstant.ORDER_DELAY_CLOSE_TOPIC_KEY,
        selectorExpression = OrderRocketMQConstant.ORDER_DELAY_CLOSE_TAG_KEY,
        consumerGroup = OrderRocketMQConstant.TICKET_DELAY_CLOSE_CG_KEY
)
public class DelayCloseOrderConsumer implements RocketMQListener<MessageWrapper<DelayCloseOrderEvent>> {

    private final OrderInfoService orderInfoService;

    @Idempotent(
            uniqueKeyPrefix = "daijia-ticket:delay_close_order:",
            key = "#delayCloseOrderEventMessageWrapper.getKeys()+'_'+#delayCloseOrderEventMessageWrapper.hashCode()",
            type = IdempotentTypeEnum.SPEL,
            scene = IdempotentSceneEnum.MQ,
            keyTimeout = 7200L
    )
    @Override
    public void onMessage(MessageWrapper<DelayCloseOrderEvent> delayCloseOrderEventMessageWrapper) {
        log.info("[延迟关闭订单] 开始消费：{}", JSON.toJSONString(delayCloseOrderEventMessageWrapper));
        DelayCloseOrderEvent delayCloseOrderEvent = delayCloseOrderEventMessageWrapper.getMessage();
        //取消订单
        if(delayCloseOrderEvent.getOrderId() != null) {
            //调用方法取消订单
            orderInfoService.orderCancel(delayCloseOrderEvent.getOrderId());
        }
        log.info("[延迟关闭订单] 结束消费：{}", JSON.toJSONString(delayCloseOrderEventMessageWrapper));
    }
}
