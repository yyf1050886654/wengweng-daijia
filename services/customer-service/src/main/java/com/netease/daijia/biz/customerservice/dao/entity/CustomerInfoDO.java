package com.netease.daijia.biz.customerservice.dao.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.netease.daijia.framework.starter.database.base.BaseDO;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 乘客信息实体类
 * @author yangyifan
 */
@EqualsAndHashCode(callSuper = true)
@Data
@TableName("customer_info")
public class CustomerInfoDO extends BaseDO {

    /**
     * 分布式id
     */
    private Long id;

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
     * 电话
     */
    private String phone;

    /**
     * 1有效，2禁用
     */
    private Integer status;
}
