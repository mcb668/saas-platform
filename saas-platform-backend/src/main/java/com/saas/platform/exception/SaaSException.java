package com.saas.platform.exception;

import lombok.Getter;

/**
 * SaaS业务异常
 */
@Getter
public class SaaSException extends RuntimeException {

    private final Integer code;

    public SaaSException(Integer code, String message) {
        super(message);
        this.code = code;
    }

    public SaaSException(Integer code, String message, Throwable cause) {
        super(message, cause);
        this.code = code;
    }
}
