package com.netease.daijia.framework.starter.distributedid.core.snowflake;

import cn.hutool.core.exceptions.UtilException;
import cn.hutool.core.net.NetUtil;
import cn.hutool.core.util.RuntimeUtil;
import jakarta.annotation.PostConstruct;

public class MacAndPidWorkIdChoose extends AbstractWorkIdChooseTemplate{
    @Override
    protected WorkIdWrapper chooseWorkId() {
        long maxDatacenterId = 31L, maxWorkerId = 31L;
        long dataCenterId = getDataCenterId(maxDatacenterId);
        return new WorkIdWrapper(getWorkerId(dataCenterId, maxWorkerId), dataCenterId);
    }
    public static long getDataCenterId(long maxDatacenterId) {
        long id = 1L;
        final byte[] mac = NetUtil.getLocalHardwareAddress();
        if (null != mac) {
            id = ((0x000000FF & (long) mac[mac.length - 2])
                    | (0x0000FF00 & (((long) mac[mac.length - 1]) << 8))) >> 6;
            id = id % (maxDatacenterId + 1);
        }

        return id;
    }

    public static long getWorkerId(long datacenterId, long maxWorkerId) {
        final StringBuilder mpid = new StringBuilder();
        mpid.append(datacenterId);
        try {
            mpid.append(RuntimeUtil.getPid());
        } catch (UtilException igonre) {
            //ignore
        }
        return (mpid.toString().hashCode() & 0xffff) % (maxWorkerId + 1);
    }

    @PostConstruct
    public void init(){
        chooseAndInit();
    }
}
