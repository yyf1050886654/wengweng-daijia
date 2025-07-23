package com.netease.daijia.web.driverservice.controller;

import com.netease.daijia.framework.starter.annotation.login.NetEaseLogin;
import com.netease.daijia.framework.starter.common.model.vo.driver.CosUploadVo;
import com.netease.daijia.framework.starter.convention.result.Result;
import com.netease.daijia.web.driverservice.service.CosService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@Slf4j
@Tag(name = "腾讯云cos上传接口管理")
@RestController
@RequestMapping(value="/cos")
@RequiredArgsConstructor
@SuppressWarnings({"unchecked", "rawtypes"})
public class CosController {
    
    private final CosService cosService;

    //文件上传接口
    @Operation(summary = "上传")
    @NetEaseLogin
    @PostMapping("/upload")
    public Result<CosUploadVo> upload(@RequestPart("file") MultipartFile file,
                                      @RequestParam(name = "path",defaultValue = "auth") String path) {
        CosUploadVo cosUploadVo = cosService.uploadFile(file,path);
        return Result.ok(cosUploadVo);
    }
}

