package com.saas.platform.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * OAuth2鉴权令牌表
 */
@Data
@TableName("saas_oauth_token")
public class SaasOauthToken {

    @TableId(type = IdType.AUTO)
    private Long id;

    /** 当前登录用户ID（SaaS返回的uid） */
    private Integer uid;

    /** 当前登录用户名（SaaS返回的username） */
    private String username;

    /** 访问令牌（调用API的凭据） */
    private String accessToken;

    /** 刷新令牌（access_token过期后使用） */
    private String refreshToken;

    /** access_token有效时间（单位：小时） */
    private Integer expires;

    /** refresh_token有效时间（单位：天） */
    private Integer refreshExpires;

    /** 令牌创建时间 */
    private LocalDateTime createTime;

    /** access_token过期时间 */
    private LocalDateTime expireTime;

    /** refresh_token过期时间 */
    private LocalDateTime refreshExpireTime;

    /** 令牌状态（1：有效 2：已失效 3：已刷新） */
    private Integer status;
}
