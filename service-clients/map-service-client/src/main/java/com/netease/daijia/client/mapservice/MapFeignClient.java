package com.netease.daijia.client.mapservice;

import com.netease.daijia.framework.starter.common.model.form.map.CalculateDrivingLineForm;
import com.netease.daijia.framework.starter.common.model.vo.map.DrivingLineVo;
import com.netease.daijia.framework.starter.convention.result.Result;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@FeignClient(value = "service-map")
public interface MapFeignClient {

    /**
     * 计算驾驶线路
     * @param calculateDrivingLineForm
     * @return
     */
    @PostMapping("/map/calculateDrivingLine")
    Result<DrivingLineVo> calculateDrivingLine(@RequestBody CalculateDrivingLineForm calculateDrivingLineForm);
}