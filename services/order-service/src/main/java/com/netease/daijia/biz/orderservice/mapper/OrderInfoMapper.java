package com.netease.daijia.biz.orderservice.mapper;

import com.netease.daijia.framework.starter.common.model.entity.order.OrderInfo;
import com.netease.daijia.framework.starter.common.model.vo.order.OrderListVo;
import com.netease.daijia.framework.starter.common.model.vo.order.OrderPayVo;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

@Mapper
public interface OrderInfoMapper extends BaseMapper<OrderInfo> {

    ////获取乘客订单分页列表
    IPage<OrderListVo> selectCustomerOrderPage(Page<OrderInfo> pageParam,
                                               @Param("customerId") Long customerId);

    IPage<OrderListVo> selectDriverOrderPage(Page<OrderInfo> pageParam,
                                             @Param("driverId") Long driverId);

    OrderPayVo selectOrderPayVo(@Param("orderNo") String orderNo,
                                @Param("customerId") Long customerId);
}
