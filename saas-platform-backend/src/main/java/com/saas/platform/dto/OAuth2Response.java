package com.saas.platform.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

/**
 * OAuth2鉴权响应DTO
 */
@Data
public class OAuth2Response {

    /** 访问令牌，调用API接口的凭据，一般有效时间为6小时 */
    @JsonProperty("access_token")
    private String accessToken;

    /** 有效时间 */
    private Long expires;

    /** 刷新令牌，用于access_token过期后重新获取的凭据，一般有效时间为3个月 */
    @JsonProperty("refresh_token")
    private String refreshToken;

    /** 当前登录用户id */
    private Integer uid;

    /** 当前登录用户名 */
    private String username;
}
