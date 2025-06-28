package com.netease.daijia.biz.customerservice.dto.req;

import lombok.Data;

@Data
public class UpdateWxPhoneFormReq {
    /**
     * 客户id
     */
    private Long customerId;

    private String code;
}
