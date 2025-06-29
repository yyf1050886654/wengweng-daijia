package com.netease.daijia.biz.driverservice.service.impl;

import cn.binarywang.wx.miniapp.api.WxMaService;
import cn.binarywang.wx.miniapp.bean.WxMaJscode2SessionResult;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.netease.daijia.biz.driverservice.common.constants.SystemConstant;
import com.netease.daijia.biz.driverservice.config.TencentCloudProperties;
import com.netease.daijia.biz.driverservice.dao.entity.DriverAccount;
import com.netease.daijia.biz.driverservice.dao.entity.DriverInfo;
import com.netease.daijia.biz.driverservice.dao.entity.DriverLoginLog;
import com.netease.daijia.biz.driverservice.dao.entity.DriverSet;
import com.netease.daijia.biz.driverservice.dao.mapper.*;
import com.netease.daijia.biz.driverservice.dto.req.DriverFaceModelForm;
import com.netease.daijia.biz.driverservice.dto.req.UpdateDriverAuthInfoForm;
import com.netease.daijia.biz.driverservice.dto.resp.DriverAuthInfoVo;
import com.netease.daijia.biz.driverservice.dto.resp.DriverInfoVo;
import com.netease.daijia.biz.driverservice.dto.resp.DriverLoginVo;
import com.netease.daijia.biz.driverservice.service.DriverInfoService;
import com.netease.daijia.framework.starter.convention.exception.ServiceException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import me.chanjar.weixin.common.error.WxErrorException;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

/**
 * @author yangyifan
 * @description 司机信息服务层
 * @date 2025/6/28 20:43
 */
@Service
@Slf4j
@RequiredArgsConstructor
public class DriverServiceImpl extends ServiceImpl<DriverInfoMapper, DriverInfo> implements DriverInfoService {

    private final WxMaService wxMaService;
    private final DriverInfoMapper driverInfoMapper;
    private final DriverSetMapper driverSetMapper;
    private final DriverAccountMapper driverAccountMapper;
    private final DriverLoginLogMapper driverLoginLogMapper;
    private final DriverFaceRecognitionMapper driverFaceRecognitionMapper;
//    private final CosService cosService;
    private final TencentCloudProperties tencentCloudProperties;

    @Override
    public Long login(String code) {
        try {
            //根据code + 小程序id + 秘钥请求微信接口，返回openid
            WxMaJscode2SessionResult sessionInfo =
                    wxMaService.getUserService().getSessionInfo(code);
            String openid = sessionInfo.getOpenid();

            //根据openid查询是否第一次登录
            LambdaQueryWrapper<DriverInfo> wrapper = new LambdaQueryWrapper<>();
            wrapper.eq(DriverInfo::getWxOpenId,openid);
            DriverInfo driverInfo = driverInfoMapper.selectOne(wrapper);

            if(driverInfo == null) {
                //添加司机基本信息
                driverInfo = new DriverInfo();
                driverInfo.setNickname(String.valueOf(System.currentTimeMillis()));
                driverInfo.setAvatarUrl("https://oss.aliyuncs.com/aliyun_id_photo_bucket/default_handsome.jpg");
                driverInfo.setWxOpenId(openid);
                driverInfoMapper.insert(driverInfo);

                //初始化司机设置
                DriverSet driverSet = new DriverSet();
                driverSet.setDriverId(driverInfo.getId());
                driverSet.setOrderDistance(new BigDecimal(0));//0：无限制
                driverSet.setAcceptDistance(new BigDecimal(SystemConstant.ACCEPT_DISTANCE));//默认接单范围：5公里
                driverSet.setIsAutoAccept(0);//0：否 1：是
                driverSetMapper.insert(driverSet);

                //初始化司机账户信息
                DriverAccount driverAccount = new DriverAccount();
                driverAccount.setDriverId(driverInfo.getId());
                driverAccountMapper.insert(driverAccount);
            }

            //记录司机登录信息
            DriverLoginLog driverLoginLog = new DriverLoginLog();
            driverLoginLog.setDriverId(driverInfo.getId());
            driverLoginLog.setMsg("小程序登录");
            driverLoginLogMapper.insert(driverLoginLog);

            //返回司机id
            return driverInfo.getId();
        } catch (WxErrorException e) {
            throw new ServiceException("ResultCodeEnum.DATA_ERROR");
        }
    }

    @Override
    public DriverLoginVo getDriverInfo(Long driverId) {
        return null;
    }

    @Override
    public DriverAuthInfoVo getDriverAuthInfo(Long driverId) {
        return null;
    }

    @Override
    public Boolean updateDriverAuthInfo(UpdateDriverAuthInfoForm updateDriverAuthInfoForm) {
        return null;
    }

    @Override
    public Boolean creatDriverFaceModel(DriverFaceModelForm driverFaceModelForm) {
        return null;
    }

    @Override
    public DriverSet getDriverSet(Long driverId) {
        return null;
    }

    @Override
    public Boolean isFaceRecognition(Long driverId) {
        return null;
    }

    @Override
    public Boolean verifyDriverFace(DriverFaceModelForm driverFaceModelForm) {
        return null;
    }

    @Override
    public Boolean updateServiceStatus(Long driverId, Integer status) {
        return null;
    }

    @Override
    public DriverInfoVo getDriverInfoOrder(Long driverId) {
        return null;
    }

    @Override
    public String getDriverOpenId(Long driverId) {
        return "";
    }
}
