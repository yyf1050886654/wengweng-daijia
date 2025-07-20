package com.netease.daijia.biz.customerservice.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.netease.daijia.biz.customerservice.dao.entity.CustomerInfo;
import com.netease.daijia.biz.customerservice.dto.req.UpdateWxPhoneForm;
import com.netease.daijia.biz.customerservice.dto.resp.CustomerLoginVo;

public interface CustomerInfoService extends IService<CustomerInfo> {

    //微信小程序登录接口
    Long login(String code);

    //获取客户登录信息
    CustomerLoginVo getCustomerInfo(Long customerId);

    //更新客户微信手机号码
    Boolean updateWxPhoneNumber(UpdateWxPhoneForm updateWxPhoneForm);

    String getCustomerOpenId(Long customerId);
}
