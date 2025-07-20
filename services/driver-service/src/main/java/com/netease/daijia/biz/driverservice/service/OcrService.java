package com.netease.daijia.biz.driverservice.service;

import com.netease.daijia.biz.driverservice.dto.resp.DriverLicenseOcrVo;
import com.netease.daijia.biz.driverservice.dto.resp.IdCardOcrVo;
import org.springframework.web.multipart.MultipartFile;

public interface OcrService {

    //身份证识别
    IdCardOcrVo idCardOcr(MultipartFile file);

    //驾驶证识别
    DriverLicenseOcrVo driverLicenseOcr(MultipartFile file);
}
