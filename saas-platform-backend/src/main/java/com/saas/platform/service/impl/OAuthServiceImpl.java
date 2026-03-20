package com.saas.platform.service.impl;

import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.saas.platform.dto.OAuth2Request;
import com.saas.platform.dto.OAuth2Response;
import com.saas.platform.entity.SaasConfig;
import com.saas.platform.entity.SaasOauthToken;
import com.saas.platform.exception.SaaSException;
import com.saas.platform.mapper.SaasConfigMapper;
import com.saas.platform.mapper.SaasOauthTokenMapper;
import com.saas.platform.service.OAuthService;
import com.saas.platform.util.TokenUtil;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

/**
 * OAuth2鉴权服务实现
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class OAuthServiceImpl implements OAuthService {

    private final SaasConfigMapper configMapper;
    private final SaasOauthTokenMapper tokenMapper;

    @Override
    @Transactional
    public OAuth2Response authorization(OAuth2Request request) {
        // 1. 验证grant_type
        if (!"authorization_code".equals(request.getGrantType())) {
            throw new SaaSException(501, "grant_type的值错误");
        }

        // 2. 验证client_id
        if (StrUtil.isBlank(request.getClientId())) {
            throw new SaaSException(502, "client_id的值错误");
        }

        SaasConfig config = configMapper.selectOne(
                new LambdaQueryWrapper<SaasConfig>()
                        .eq(SaasConfig::getClientId, request.getClientId())
        );

        if (config == null) {
            throw new SaaSException(502, "client_id的值错误");
        }

        // 3. 验证code
        if (StrUtil.isBlank(request.getCode())) {
            throw new SaaSException(505, "code的值错误");
        }

        // 4. 模拟用户登录（实际应该验证code并获取用户信息）
        // 这里使用模拟数据，实际应该调用SaaS平台验证code
        Integer uid = 1001;
        String username = "test_user_" + uid;

        // 5. 生成token
        String accessToken = TokenUtil.generateAccessToken();
        String refreshToken = TokenUtil.generateRefreshToken();

        // 6. 保存token到数据库
        SaasOauthToken token = new SaasOauthToken();
        token.setUid(uid);
        token.setUsername(username);
        token.setAccessToken(accessToken);
        token.setRefreshToken(refreshToken);
        token.setExpires(config.getTokenExpire());
        token.setRefreshExpires(config.getRefreshTokenExpire());
        token.setCreateTime(LocalDateTime.now());
        token.setExpireTime(LocalDateTime.now().plusHours(config.getTokenExpire()));
        token.setRefreshExpireTime(LocalDateTime.now().plusDays(config.getRefreshTokenExpire()));
        token.setStatus(1);

        tokenMapper.insert(token);

        // 7. 返回响应
        OAuth2Response response = new OAuth2Response();
        response.setAccessToken(accessToken);
        response.setExpires((long) config.getTokenExpire());
        response.setRefreshToken(refreshToken);
        response.setUid(uid);
        response.setUsername(username);

        return response;
    }
}
