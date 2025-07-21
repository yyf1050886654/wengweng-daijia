package com.netease.daijia.web.driverservice.service;

import com.netease.daijia.framework.starter.common.model.form.map.CalculateDrivingLineForm;
import com.netease.daijia.framework.starter.common.model.form.order.OrderFeeForm;
import com.netease.daijia.framework.starter.common.model.form.order.StartDriveForm;
import com.netease.daijia.framework.starter.common.model.form.order.UpdateOrderCartForm;
import com.netease.daijia.framework.starter.common.model.vo.base.PageVo;
import com.netease.daijia.framework.starter.common.model.vo.map.DrivingLineVo;
import com.netease.daijia.framework.starter.common.model.vo.order.CurrentOrderInfoVo;
import com.netease.daijia.framework.starter.common.model.vo.order.NewOrderDataVo;
import com.netease.daijia.framework.starter.common.model.vo.order.OrderInfoVo;

import java.util.List;

public interface OrderService {

    Integer getOrderStatus(Long orderId);

    List<NewOrderDataVo> findNewOrderQueueData(Long driverId);

    Boolean robNewOrder(Long driverId, Long orderId);

    CurrentOrderInfoVo searchDriverCurrentOrder(Long driverId);

    OrderInfoVo getOrderInfo(Long orderId, Long driverId);

    DrivingLineVo calculateDrivingLine(CalculateDrivingLineForm calculateDrivingLineForm);

    Boolean driverArriveStartLocation(Long orderId, Long driverId);

    Boolean updateOrderCart(UpdateOrderCartForm updateOrderCartForm);

    Boolean startDrive(StartDriveForm startDriveForm);

    Boolean endDrive(OrderFeeForm orderFeeForm);

    PageVo findDriverOrderPage(Long driverId, Long page, Long limit);

    Boolean sendOrderBillInfo(Long orderId, Long driverId);
}
