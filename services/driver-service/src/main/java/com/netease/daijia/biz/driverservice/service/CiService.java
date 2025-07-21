package com.netease.daijia.biz.driverservice.service;

import com.netease.daijia.framework.starter.common.model.vo.order.TextAuditingVo;

public interface CiService {

    //图片审核
    Boolean imageAuditing(String path);

    TextAuditingVo textAuditing(String content);
}
