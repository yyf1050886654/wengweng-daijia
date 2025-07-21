package com.netease.daijia.web.driverservice.service.impl;

import com.netease.daijia.client.driverfeign.CiFeignClient;
import com.netease.daijia.client.orderfeign.OrderMonitorFeignClient;
import com.netease.daijia.framework.starter.common.model.entity.order.OrderMonitorRecord;
import com.netease.daijia.framework.starter.common.model.form.order.OrderMonitorForm;
import com.netease.daijia.framework.starter.common.model.vo.order.TextAuditingVo;
import com.netease.daijia.web.driverservice.service.FileService;
import com.netease.daijia.web.driverservice.service.MonitorService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

@Slf4j
@Service
@RequiredArgsConstructor
@SuppressWarnings({"unchecked", "rawtypes"})
public class MonitorServiceImpl implements MonitorService {

    private final FileService fileService;
    private final OrderMonitorFeignClient orderMonitorFeignClient;
    private final CiFeignClient ciFeignClient;

    @Override
    public Boolean upload(MultipartFile file, OrderMonitorForm orderMonitorForm) {
        //上传文件
        String url = fileService.upload(file);

        OrderMonitorRecord orderMonitorRecord = new OrderMonitorRecord();
        orderMonitorRecord.setOrderId(orderMonitorForm.getOrderId());
        orderMonitorRecord.setFileUrl(url);
        orderMonitorRecord.setContent(orderMonitorForm.getContent());
        //增加文本审核
        TextAuditingVo textAuditingVo =
                ciFeignClient.textAuditing(orderMonitorForm.getContent()).getData();
        orderMonitorRecord.setResult(textAuditingVo.getResult());
        orderMonitorRecord.setKeywords(textAuditingVo.getKeywords());

        orderMonitorFeignClient.saveMonitorRecord(orderMonitorRecord);
        return true;
    }
}
