package com.saas.platform.service;

import com.saas.platform.dto.OAuth2Request;
import com.saas.platform.dto.OAuth2Response;

/**
 * OAuth2鉴权服务接口
 */
public interface OAuthService {

    /**
     * OAuth2鉴权
     * 根据授权码获取访问令牌
     *
     * @param request 鉴权请求
     * @return 鉴权响应
     */
    OAuth2Response authorization(OAuth2Request request);
}
