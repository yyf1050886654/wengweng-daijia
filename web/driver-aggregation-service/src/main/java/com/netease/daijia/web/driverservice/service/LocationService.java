package com.netease.daijia.web.driverservice.service;

import com.netease.daijia.framework.starter.common.model.form.map.OrderServiceLocationForm;
import com.netease.daijia.framework.starter.common.model.form.map.UpdateDriverLocationForm;
import com.netease.daijia.framework.starter.common.model.form.map.UpdateOrderLocationForm;

import java.util.List;

public interface LocationService {

    //更新司机位置
    Boolean updateDriverLocation(UpdateDriverLocationForm updateDriverLocationForm);

    Boolean updateOrderLocationToCache(UpdateOrderLocationForm updateOrderLocationForm);

    Boolean saveOrderServiceLocation(List<OrderServiceLocationForm> orderLocationServiceFormList);
}
