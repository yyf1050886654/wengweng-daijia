package com.netease.daijia.web.driverservice.service;

import com.netease.daijia.framework.starter.common.model.form.order.OrderMonitorForm;
import org.springframework.web.multipart.MultipartFile;

public interface MonitorService {

    Boolean upload(MultipartFile file, OrderMonitorForm orderMonitorForm);
}
