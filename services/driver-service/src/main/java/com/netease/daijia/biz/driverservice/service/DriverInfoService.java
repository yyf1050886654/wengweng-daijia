package com.netease.daijia.biz.driverservice.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.netease.daijia.biz.driverservice.dao.entity.DriverInfo;
import com.netease.daijia.biz.driverservice.dao.entity.DriverSet;
import com.netease.daijia.biz.driverservice.dto.req.DriverFaceModelForm;
import com.netease.daijia.biz.driverservice.dto.req.UpdateDriverAuthInfoForm;
import com.netease.daijia.biz.driverservice.dto.resp.DriverAuthInfoVo;
import com.netease.daijia.biz.driverservice.dto.resp.DriverInfoVo;
import com.netease.daijia.biz.driverservice.dto.resp.DriverLoginVo;

/**
 * @author yangyifan
 * @description 司机信息服务层
 * @date 2025/6/28 20:41
 */
public interface DriverInfoService extends IService<DriverInfo> {
    //小程序授权登录
    Long login(String code);

    //获取司机登录信息
    DriverLoginVo getDriverInfo(Long driverId);

    //获取司机认证信息
    DriverAuthInfoVo getDriverAuthInfo(Long driverId);

    ////更新司机认证信息
    Boolean updateDriverAuthInfo(UpdateDriverAuthInfoForm updateDriverAuthInfoForm);

    //创建司机人脸模型
    Boolean creatDriverFaceModel(DriverFaceModelForm driverFaceModelForm);

    //获取司机设置信息
    DriverSet getDriverSet(Long driverId);

    //判断司机当日是否进行过人脸识别
    Boolean isFaceRecognition(Long driverId);

    //人脸识别
    Boolean verifyDriverFace(DriverFaceModelForm driverFaceModelForm);

    ////更新接单状态
    Boolean updateServiceStatus(Long driverId, Integer status);

    //获取司机基本信息
    DriverInfoVo getDriverInfoOrder(Long driverId);

    String getDriverOpenId(Long driverId);
}
