package com.netease.daijia.biz.driverservice.dao.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.netease.daijia.biz.driverservice.dao.entity.DriverAccount;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.math.BigDecimal;

@Mapper
public interface DriverAccountMapper extends BaseMapper<DriverAccount> {

    //2 添加奖励到司机账户表
    void add(@Param("driverId") Long driverId, @Param("amount") BigDecimal amount);
}
