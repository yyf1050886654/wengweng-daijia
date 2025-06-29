package com.netease.daijia.biz.customerservice.service;


import com.baomidou.mybatisplus.extension.service.IService;
import com.netease.daijia.biz.customerservice.dao.entity.CustomerInfoDO;
import com.netease.daijia.biz.customerservice.dto.req.UpdateWxPhoneFormReq;
import com.netease.daijia.biz.customerservice.dto.resp.CustomerLoginResp;

public interface CustomerInfoService extends IService<CustomerInfoDO> {

    /**
     * 微信小程序登录接口
     * @param code wx.login()返回的值
     * @return openId
     */
    Long login(String code);

    /**
     * 获取客户登录信息
     * @param customerId 用户分布式id
     */
    CustomerLoginResp getCustomerInfo(Long customerId);

    /**
     * 更新客户微信手机号码
     * @param updateWxPhoneForm 从wx获取手机号的code
     * @return 是否更新成功
     */
    Boolean updateWxPhoneNumber(UpdateWxPhoneFormReq updateWxPhoneForm);

    String getCustomerOpenId(Long customerId);
}
