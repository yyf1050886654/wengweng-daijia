package com.netease.daijia.biz.orderservice.service.impl;

import com.netease.daijia.framework.starter.common.model.entity.order.OrderMonitor;
import com.netease.daijia.framework.starter.common.model.entity.order.OrderMonitorRecord;
import com.netease.daijia.biz.orderservice.mapper.OrderMonitorMapper;
import com.netease.daijia.biz.orderservice.repository.OrderMonitorRecordRepository;
import com.netease.daijia.biz.orderservice.service.OrderMonitorService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@SuppressWarnings({"unchecked", "rawtypes"})
public class OrderMonitorServiceImpl extends ServiceImpl<OrderMonitorMapper, OrderMonitor> implements OrderMonitorService {
    private final OrderMonitorRecordRepository orderMonitorRecordRepository;

    @Override
    public Boolean saveOrderMonitorRecord(OrderMonitorRecord orderMonitorRecord) {
        orderMonitorRecordRepository.save(orderMonitorRecord);
        return true;
    }
}
