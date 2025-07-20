package com.netease.daijia.biz.driverservice.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.netease.daijia.framework.starter.common.model.entity.driver.DriverAccount;
import com.netease.daijia.framework.starter.common.model.form.driver.TransferForm;

public interface DriverAccountService extends IService<DriverAccount> {

    Boolean transfer(TransferForm transferForm);
}
