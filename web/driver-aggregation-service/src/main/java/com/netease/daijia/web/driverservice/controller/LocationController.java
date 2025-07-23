package com.netease.daijia.web.driverservice.controller;

import com.netease.daijia.framework.starter.annotation.login.NetEaseLogin;
import com.netease.daijia.framework.starter.common.model.form.map.OrderServiceLocationForm;
import com.netease.daijia.framework.starter.common.model.form.map.UpdateDriverLocationForm;
import com.netease.daijia.framework.starter.common.model.form.map.UpdateOrderLocationForm;
import com.netease.daijia.framework.starter.common.util.AuthContextHolder;
import com.netease.daijia.framework.starter.convention.result.Result;
import com.netease.daijia.web.driverservice.service.LocationService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@Slf4j
@Tag(name = "位置API接口管理")
@RestController
@RequestMapping(value="/location")
@RequiredArgsConstructor
@SuppressWarnings({"unchecked", "rawtypes"})
public class LocationController {

    private final LocationService locationService;

    @Operation(summary = "开启接单服务：更新司机经纬度位置")
    @NetEaseLogin
    @PostMapping("/updateDriverLocation")
    public Result<Boolean> updateDriverLocation(@RequestBody UpdateDriverLocationForm updateDriverLocationForm) {
        Long driverId = AuthContextHolder.getUserId();//司机id
        updateDriverLocationForm.setDriverId(driverId);
        return Result.ok(locationService.updateDriverLocation(updateDriverLocationForm));
    }

    @Operation(summary = "司机赶往代驾起始点：更新订单位置到Redis缓存")
    @NetEaseLogin
    @PostMapping("/updateOrderLocationToCache")
    public Result updateOrderLocationToCache(@RequestBody UpdateOrderLocationForm updateOrderLocationForm) {
        return Result.ok(locationService.updateOrderLocationToCache(updateOrderLocationForm));
    }

    @Operation(summary = "开始代驾服务：保存代驾服务订单位置")
    @PostMapping("/saveOrderServiceLocation")
    public Result<Boolean> saveOrderServiceLocation(@RequestBody List<OrderServiceLocationForm> orderLocationServiceFormList) {
        return Result.ok(locationService.saveOrderServiceLocation(orderLocationServiceFormList));
    }
}

