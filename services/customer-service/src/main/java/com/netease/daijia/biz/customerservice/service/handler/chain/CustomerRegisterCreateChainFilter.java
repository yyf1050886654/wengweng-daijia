package com.netease.daijia.biz.customerservice.service.handler.chain;

import com.netease.daijia.biz.customerservice.common.enums.UserChainMarkEnum;
import com.netease.daijia.biz.customerservice.dto.req.UserRegisterReqDTO;
import com.netease.daijia.framework.starter.designpattern.chain.AbstractChainHandler;

/**
 * @author yangyifan
 * @description
 * @date 2025/6/29 10:59
 */
public interface CustomerRegisterCreateChainFilter<T extends UserRegisterReqDTO> extends AbstractChainHandler<UserRegisterReqDTO> {

    default String mark() {
        return UserChainMarkEnum.USER_REGISTER_FILTER.name();
    }
}
