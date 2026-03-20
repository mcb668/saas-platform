package com.saas.platform.dto;

import lombok.Data;

/**
 * OAuth2鉴权请求DTO
 */
@Data
public class OAuth2Request {

    /** 鉴权类型，默认为：authorization_code */
    private String grantType;

    /** 消费者公钥，应用接入时平台提供 */
    private String clientId;

    /** 保留参数 */
    private String scope;

    /** CallbackUrl，传入应用的使用地址或者url scheme */
    private String redirectUri;

    /** 用户授权码 */
    private String code;
}
