package com.netease.daijia.framework.starter.distributedid.core.snowflake;

import cn.hutool.core.date.SystemClock;
import com.netease.daijia.framework.starter.distributedid.toolkit.SnowflakeIdUtil;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;

/**
 * 雪花算法 WorkId 抽象类
 * @author yangyifan
 */
@Slf4j
public abstract class AbstractWorkIdChooseTemplate {
    /**
     * 是否使用 {@link SystemClock} 获取当前时间戳
     */
    @Value("${framework.distributed.id.snowflake.is-use-system-clock:false}")
    private boolean isUseSystemClock;

    /**
     * 根据自定义策略获取 WorkId 生成器
     * 1. 【twitter原始方式】Mac地址+PID进程号
     * 2. 【{@link }】随机生成，只适合低速测试
     * 3. 【{@link }】redis+lua脚本生成
     * @return
     */
    protected abstract WorkIdWrapper chooseWorkId();

    public void chooseAndInit(){
        WorkIdWrapper workIdWrapper = chooseWorkId();
        long workId = workIdWrapper.getWorkId();
        long dataCenterId = workIdWrapper.getDataCenterId();
        // 用抽象方法实现的workId作为雪花算法的标识位
        Snowflake snowflake = new Snowflake(workId, dataCenterId, isUseSystemClock);
        log.info("Snowflake type: {}, workId: {}, dataCenterId: {}", this.getClass().getSimpleName(), workId, dataCenterId);
        // 装配给工具类
        SnowflakeIdUtil.initSnowflake(snowflake);
    }
}
