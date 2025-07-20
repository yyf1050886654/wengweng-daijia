package com.netease.daijia.biz.orderservice.service;

import com.netease.daijia.framework.starter.common.model.entity.order.OrderMonitor;
import com.netease.daijia.framework.starter.common.model.entity.order.OrderMonitorRecord;
import com.baomidou.mybatisplus.extension.service.IService;

public interface OrderMonitorService extends IService<OrderMonitor> {

    Boolean saveOrderMonitorRecord(OrderMonitorRecord orderMonitorRecord);
}
