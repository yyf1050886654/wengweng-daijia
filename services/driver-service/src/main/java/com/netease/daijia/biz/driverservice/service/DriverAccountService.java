package com.netease.daijia.biz.driverservice.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.netease.daijia.biz.driverservice.dao.entity.DriverAccount;
import com.netease.daijia.biz.driverservice.dto.req.TransferForm;

public interface DriverAccountService extends IService<DriverAccount> {

    Boolean transfer(TransferForm transferForm);
}
