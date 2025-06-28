package com.netease.daijia.biz.customerservice.dto.resp;

import lombok.Data;

@Data
public class CustomerLoginResp {
    /**
     * 微信openId
     */
    private String wxOpenId;

    /**
     * 客户昵称
     */
    private String nickname;

    /**
     * 性别
     */
    private String gender;

    /**
     * 头像
     */
    private String avatarUrl;

    /**
     * 是否绑定手机号码
     */
    private Boolean isBindPhone;
}
