package com.netease.daijia.biz.driverservice.controller;

import com.netease.daijia.biz.driverservice.service.CiService;
import com.netease.daijia.framework.starter.common.model.vo.order.TextAuditingVo;
import com.netease.daijia.framework.starter.convention.result.Result;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@Tag(name = "腾讯云CI审核接口管理")
@RestController
@RequestMapping(value="/cos")
@RequiredArgsConstructor
@SuppressWarnings({"unchecked", "rawtypes"})
public class CiController {

    private final CiService ciService;

    @Operation(summary = "文本审核")
    @PostMapping("/textAuditing")
    public Result<TextAuditingVo> textAuditing(@RequestBody String content) {
        return Result.ok(ciService.textAuditing(content));
    }

}

