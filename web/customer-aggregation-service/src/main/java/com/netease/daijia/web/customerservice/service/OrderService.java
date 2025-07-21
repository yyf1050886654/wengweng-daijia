package com.netease.daijia.web.customerservice.service;

import com.netease.daijia.framework.starter.common.model.form.customer.ExpectOrderForm;
import com.netease.daijia.framework.starter.common.model.form.customer.SubmitOrderForm;
import com.netease.daijia.framework.starter.common.model.form.map.CalculateDrivingLineForm;
import com.netease.daijia.framework.starter.common.model.form.payment.CreateWxPaymentForm;
import com.netease.daijia.framework.starter.common.model.vo.base.PageVo;
import com.netease.daijia.framework.starter.common.model.vo.customer.ExpectOrderVo;
import com.netease.daijia.framework.starter.common.model.vo.driver.DriverInfoVo;
import com.netease.daijia.framework.starter.common.model.vo.map.DrivingLineVo;
import com.netease.daijia.framework.starter.common.model.vo.map.OrderLocationVo;
import com.netease.daijia.framework.starter.common.model.vo.map.OrderServiceLastLocationVo;
import com.netease.daijia.framework.starter.common.model.vo.order.CurrentOrderInfoVo;
import com.netease.daijia.framework.starter.common.model.vo.order.OrderInfoVo;
import com.netease.daijia.framework.starter.common.model.vo.payment.WxPrepayVo;

public interface OrderService {

    //预估订单数据
    ExpectOrderVo expectOrder(ExpectOrderForm expectOrderForm);

    //乘客下单
    Long submitOrder(SubmitOrderForm submitOrderForm);

    //查询订单状态
    Integer getOrderStatus(Long orderId);

    //乘客查找当前订单
    CurrentOrderInfoVo searchCustomerCurrentOrder(Long customerId);

    OrderInfoVo getOrderInfo(Long orderId, Long customerId);

    DriverInfoVo getDriverInfo(Long orderId, Long customerId);

    OrderLocationVo getCacheOrderLocation(Long orderId);

    DrivingLineVo calculateDrivingLine(CalculateDrivingLineForm calculateDrivingLineForm);

    OrderServiceLastLocationVo getOrderServiceLastLocation(Long orderId);

    PageVo findCustomerOrderPage(Long customerId, Long page, Long limit);

    WxPrepayVo createWxPayment(CreateWxPaymentForm createWxPaymentForm);

    Boolean queryPayStatus(String orderNo);
}
