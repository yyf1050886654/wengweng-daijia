package com.netease.daijia.biz.paymentservice.service;

import com.netease.daijia.framework.starter.common.model.form.payment.PaymentInfoForm;
import com.netease.daijia.framework.starter.common.model.vo.payment.WxPrepayVo;
import jakarta.servlet.http.HttpServletRequest;

public interface WxPayService {

    WxPrepayVo createWxPayment(PaymentInfoForm paymentInfoForm);

    Boolean queryPayStatus(String orderNo);

    void wxnotify(HttpServletRequest request);

    //支付成功后续处理
    void handleOrder(String orderNo);
}
