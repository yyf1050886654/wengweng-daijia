package com.netease.daijia.biz.mapservice.service;

import com.netease.daijia.framework.starter.common.model.form.map.CalculateDrivingLineForm;
import com.netease.daijia.framework.starter.common.model.vo.map.DrivingLineVo;

public interface MapService {

    //计算驾驶线路
    DrivingLineVo calculateDrivingLine(CalculateDrivingLineForm calculateDrivingLineForm);
}
