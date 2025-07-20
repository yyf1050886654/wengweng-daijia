package com.netease.daijia.biz.driverservice.service;

import com.netease.daijia.framework.starter.common.model.vo.driver.CosUploadVo;
import org.springframework.web.multipart.MultipartFile;

public interface CosService {

    CosUploadVo upload(MultipartFile file, String path);

    //获取临时签名URL
    String getImageUrl(String path);

}
