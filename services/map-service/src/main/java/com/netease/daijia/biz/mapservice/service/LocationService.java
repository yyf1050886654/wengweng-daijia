package com.netease.daijia.biz.mapservice.service;


import com.netease.daijia.framework.starter.common.model.form.map.OrderServiceLocationForm;
import com.netease.daijia.framework.starter.common.model.form.map.SearchNearByDriverForm;
import com.netease.daijia.framework.starter.common.model.form.map.UpdateDriverLocationForm;
import com.netease.daijia.framework.starter.common.model.form.map.UpdateOrderLocationForm;
import com.netease.daijia.framework.starter.common.model.vo.map.NearByDriverVo;
import com.netease.daijia.framework.starter.common.model.vo.map.OrderLocationVo;
import com.netease.daijia.framework.starter.common.model.vo.map.OrderServiceLastLocationVo;

import java.math.BigDecimal;
import java.util.List;

public interface LocationService {

    //更新司机位置信息
    Boolean updateDriverLocation(UpdateDriverLocationForm updateDriverLocationForm);

    //删除司机位置信息
    Boolean removeDriverLocation(Long driverId);

    //搜索附近满足条件的司机
    List<NearByDriverVo> searchNearByDriver(SearchNearByDriverForm searchNearByDriverForm);

    Boolean updateOrderLocationToCache(UpdateOrderLocationForm updateOrderLocationForm);

    OrderLocationVo getCacheOrderLocation(Long orderId);

    Boolean saveOrderServiceLocation(List<OrderServiceLocationForm> orderLocationServiceFormList);

    OrderServiceLastLocationVo getOrderServiceLastLocation(Long orderId);

    BigDecimal calculateOrderRealDistance(Long orderId);
}
