package com.netease.daijia.biz.driverservice.service;


import com.netease.daijia.biz.driverservice.dto.resp.TextAuditingVo;

public interface CiService {

    //图片审核
    Boolean imageAuditing(String path);

    TextAuditingVo textAuditing(String content);
}
