package com.netease.daijia.framework.starter.convention.exception;

import com.netease.daijia.framework.starter.convention.errorCode.IErrorCode;
import lombok.Getter;
import org.springframework.util.StringUtils;

import java.util.Optional;

/**
 * 服务端异常抽象类
 * 分为三部分异常：服务端异常（service），客户端异常（web），调用异常（grpc，feign）
 * @see ClientException
 * @see RemoteException
 * @see ServiceException
 * @author yangyifan
 */
@Getter
public abstract class AbstractException extends RuntimeException{
     public final String errorCode;
     public final String errorMessage;


    public AbstractException(String message, Throwable throwable, IErrorCode errorCode) {
        super(message, throwable);
        this.errorCode = errorCode.code();
        this.errorMessage = Optional.ofNullable(StringUtils.hasLength(message) ? message : null).orElse(errorCode.message());
    }
}
