package com.netease.daijia.framework.starter.common.model.vo.map;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.io.Serializable;
import java.math.BigDecimal;

@Data
public class OrderLocationVo implements Serializable {

    private static final long serialVersionUID = 1L; // 版本标识符

    @Schema(description = "经度")
    private BigDecimal longitude;

    @Schema(description = "伟度")
    private BigDecimal latitude;
}
