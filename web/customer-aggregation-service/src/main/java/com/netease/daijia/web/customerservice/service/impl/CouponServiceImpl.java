package com.netease.daijia.web.customerservice.service.impl;

import com.netease.daijia.client.couponfeign.CouponFeignClient;
import com.netease.daijia.client.orderfeign.OrderInfoFeignClient;
import com.netease.daijia.framework.starter.common.model.vo.base.PageVo;
import com.netease.daijia.framework.starter.common.model.vo.coupon.AvailableCouponVo;
import com.netease.daijia.framework.starter.common.model.vo.coupon.NoReceiveCouponVo;
import com.netease.daijia.framework.starter.common.model.vo.coupon.NoUseCouponVo;
import com.netease.daijia.framework.starter.common.model.vo.coupon.UsedCouponVo;
import com.netease.daijia.framework.starter.common.model.vo.order.OrderBillVo;
import com.netease.daijia.web.customerservice.service.CouponService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
@SuppressWarnings({"unchecked", "rawtypes"})
public class CouponServiceImpl implements CouponService {

    private final CouponFeignClient couponFeignClient;
    private final OrderInfoFeignClient orderInfoFeignClient;

    @Override
    public Boolean receive(Long customerId, Long couponId) {
        return couponFeignClient.receive(customerId, couponId).getData();
    }

    @Override
    public List<AvailableCouponVo> findAvailableCoupon(Long customerId, Long orderId) {
        OrderBillVo orderBillVo = orderInfoFeignClient.getOrderBillInfo(orderId).getData();
        return couponFeignClient.findAvailableCoupon(customerId,
                orderBillVo.getPayAmount()).getData();
    }

    @Override
    public PageVo<NoReceiveCouponVo> findNoReceivePage(Long customerId, Long page, Long limit) {
        return couponFeignClient.findNoReceivePage(customerId, page, limit).getData();
    }

    @Override
    public PageVo<NoUseCouponVo> findNoUsePage(Long customerId, Long page, Long limit) {
        return couponFeignClient.findNoUsePage(customerId, page, limit).getData();
    }

    @Override
    public PageVo<UsedCouponVo> findUsedPage(Long customerId, Long page, Long limit) {
        return couponFeignClient.findUsedPage(customerId, page, limit).getData();
    }
}
