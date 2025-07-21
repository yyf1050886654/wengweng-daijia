package com.netease.daijia.web.customerservice.service;

import com.netease.daijia.framework.starter.common.model.vo.base.PageVo;
import com.netease.daijia.framework.starter.common.model.vo.coupon.AvailableCouponVo;
import com.netease.daijia.framework.starter.common.model.vo.coupon.NoReceiveCouponVo;
import com.netease.daijia.framework.starter.common.model.vo.coupon.NoUseCouponVo;
import com.netease.daijia.framework.starter.common.model.vo.coupon.UsedCouponVo;

import java.util.List;

public interface CouponService  {

    PageVo<NoReceiveCouponVo> findNoReceivePage(Long customerId, Long page, Long limit);

    PageVo<NoUseCouponVo> findNoUsePage(Long customerId, Long page, Long limit);

    Boolean receive(Long customerId, Long couponId);

    List<AvailableCouponVo> findAvailableCoupon(Long customerId, Long orderId);

    PageVo<UsedCouponVo> findUsedPage(Long customerId, Long page, Long limit);
}
