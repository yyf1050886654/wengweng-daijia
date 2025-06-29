package com.netease.daijia.biz.driverservice.dao.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.netease.daijia.biz.driverservice.dao.entity.DriverInfo;
import org.apache.ibatis.annotations.Mapper;

/**
 * @author yangyifan
 * @description 司机信息表持久层
 * @date 2025/6/28 20:39
 */
@Mapper
public interface DriverInfoMapper extends BaseMapper<DriverInfo> {
}
