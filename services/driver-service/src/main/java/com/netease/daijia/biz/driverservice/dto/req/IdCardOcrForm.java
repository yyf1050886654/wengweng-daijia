package com.netease.daijia.biz.driverservice.dto.req;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
public class IdCardOcrForm {

    @Schema(description = "身份证Base64字符串")
    private String idCardBase64;
}
