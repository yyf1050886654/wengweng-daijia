package com.netease.daijia.web.driverservice.service.impl;

import com.netease.daijia.client.driverfeign.DriverInfoFeignClient;
import com.netease.daijia.client.mapservice.LocationFeignClient;
import com.netease.daijia.framework.starter.common.model.entity.driver.DriverSet;
import com.netease.daijia.framework.starter.common.model.form.map.OrderServiceLocationForm;
import com.netease.daijia.framework.starter.common.model.form.map.UpdateDriverLocationForm;
import com.netease.daijia.framework.starter.common.model.form.map.UpdateOrderLocationForm;
import com.netease.daijia.framework.starter.convention.exception.RemoteException;
import com.netease.daijia.framework.starter.convention.result.ResultCodeEnum;
import com.netease.daijia.web.driverservice.service.LocationService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
@SuppressWarnings({"unchecked", "rawtypes"})
public class LocationServiceImpl implements LocationService {

    private final LocationFeignClient locationFeignClient;
    private final DriverInfoFeignClient driverInfoFeignClient;

    //更新司机位置
    @Override
    public Boolean updateDriverLocation(UpdateDriverLocationForm updateDriverLocationForm) {
        //开启接单了才能更新司机接单位置
        DriverSet driverSet = driverInfoFeignClient.getDriverSet(updateDriverLocationForm.getDriverId()).getData();
        if(driverSet.getServiceStatus().intValue() == 1) {
            return locationFeignClient.updateDriverLocation(updateDriverLocationForm).getData();
        } else {
            throw new RemoteException(ResultCodeEnum.NO_START_SERVICE.getMessage());
        }
        //根据司机id获取司机个性化设置信息
//        Long driverId = updateDriverLocationForm.getDriverId();
//        Result<DriverSet> driverSetResult = driverInfoFeignClient.getDriverSet(driverId);
//        DriverSet driverSet = driverSetResult.getData();
//
//        //判断：如果司机开始接单，更新位置信息
//        if(driverSet.getServiceStatus() == 1) {
//            Result<Boolean> booleanResult = locationFeignClient.updateDriverLocation(updateDriverLocationForm);
//            return booleanResult.getData();
//        } else {
//            //没有接单
//            throw new GuiguException(ResultCodeEnum.NO_START_SERVICE);
//        }
    }

    @Override
    public Boolean updateOrderLocationToCache(UpdateOrderLocationForm updateOrderLocationForm) {
        return locationFeignClient.updateOrderLocationToCache(updateOrderLocationForm).getData();
    }

    @Override
    public Boolean saveOrderServiceLocation(List<OrderServiceLocationForm> orderLocationServiceFormList) {
        return locationFeignClient.saveOrderServiceLocation(orderLocationServiceFormList).getData();
    }
}
