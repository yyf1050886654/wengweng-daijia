package com.netease.daijia.biz.customerservice.dao.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.netease.daijia.framework.starter.database.base.BaseDO;
import lombok.Data;
import lombok.EqualsAndHashCode;

@EqualsAndHashCode(callSuper = true)
@Data
@TableName("customer_login_log")
public class CustomerLoginLogDO extends BaseDO {

    /**
     * 日志分布式id
     */
    private Long id;

    /**
     * 客户id
     */
    private Long customerId;

    /**
     * 登录IP地址
     */
    private String ipaddr;

    /**
     * 登录状态（0成功 1失败）
     */
    private Boolean status;

    /**
     * 提示信息
     */
    private String msg;
}
