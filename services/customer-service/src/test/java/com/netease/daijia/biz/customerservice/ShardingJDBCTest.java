package com.netease.daijia.biz.customerservice;

import com.netease.daijia.biz.customerservice.dao.entity.CustomerInfoBo;
import com.netease.daijia.biz.customerservice.dao.mapper.CustomerInfoMapper;
import com.netease.daijia.framework.starter.distributedid.toolkit.SnowflakeIdUtil;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest(classes = CustomerServiceApplication.class)
public class ShardingJDBCTest {

    @Autowired
    private CustomerInfoMapper customerInfoMapper;

    @Test
    public void dbTest(){
        CustomerInfoBo customerInfoBo = new CustomerInfoBo();
        customerInfoBo.setId(SnowflakeIdUtil.nextId());
        customerInfoBo.setNickname("test");
        customerInfoMapper.insert(customerInfoBo);
    }
}
