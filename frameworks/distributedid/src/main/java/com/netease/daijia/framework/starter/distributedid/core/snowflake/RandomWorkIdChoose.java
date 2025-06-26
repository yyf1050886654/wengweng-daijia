package com.netease.daijia.framework.starter.distributedid.core.snowflake;

import org.springframework.beans.factory.InitializingBean;

import java.util.Random;

/**
 * 雪花算法随机 WorkId生成：该方法仅做学习，实际无法使用
 */
public class RandomWorkIdChoose extends AbstractWorkIdChooseTemplate implements InitializingBean {
    @Override
    protected WorkIdWrapper chooseWorkId() {
        int start = 0, end = 31;
        // 随机生成数据中心号和主机号
        return new WorkIdWrapper(getRandom(start, end), getRandom(start, end));
    }

    private static long getRandom(int start, int end){
        Random random = new Random();
        return start + random.nextLong(end-start);
    }

    /**
     * bean初始化直接装填SnowflakeUtil工具类
     */
    @Override
    public void afterPropertiesSet() throws Exception {
        chooseAndInit();
    }
}
