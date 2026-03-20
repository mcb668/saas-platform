package com.saas.platform.controller;

import com.saas.platform.dto.ApiResponse;
import com.saas.platform.dto.OAuth2Request;
import com.saas.platform.dto.OAuth2Response;
import com.saas.platform.service.OAuthService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

/**
 * OAuth2鉴权控制器
 * SaaS1001接口
 */
@Slf4j
@RestController
@RequestMapping("/restful/services")
@RequiredArgsConstructor
@Tag(name = "OAuth2鉴权接口", description = "SaaS1001接口")
public class OAuthController {

    private final OAuthService oauthService;

    @PostMapping("/oauth2/authorization")
    @Operation(summary = "OAuth2单点鉴权", description = "用户在SaaS平台登陆后，根据用户的应用授权管理关系，用户可以直接单点使用应用")
    public ApiResponse<OAuth2Response> authorization(
            @RequestParam(required = false) String grant_type,
            @RequestParam(required = false) String client_id,
            @RequestParam(required = false) String scope,
            @RequestParam(required = false) String redirect_uri,
            @RequestParam(required = false) String code) {
        
        log.info("OAuth2鉴权请求: grant_type={}, client_id={}, code={}", grant_type, client_id, code);
        
        OAuth2Request request = new OAuth2Request();
        request.setGrantType(grant_type);
        request.setClientId(client_id);
        request.setScope(scope);
        request.setRedirectUri(redirect_uri);
        request.setCode(code);
        
        OAuth2Response response = oauthService.authorization(request);
        return ApiResponse.success(response);
    }
}
