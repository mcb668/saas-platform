package com.saas.platform.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * SaaS对接基础配置表
 */
@Data
@TableName("saas_config")
public class SaasConfig {

    @TableId(type = IdType.AUTO)
    private Long id;

    /** 消费方公钥（SaaS平台提供） */
    private String clientId;

    /** 消费方私钥（加密存储，SaaS平台提供） */
    private String clientKey;

    /** AES加密秘钥（SaaS平台提供） */
    private String secret;

    /** AES偏移量（AES-128-CBC要求16位） */
    private String iv;

    /** 授权回调地址（提供给SaaS平台） */
    private String redirectUri;

    /** access_token有效期（单位：小时，默认6小时） */
    private Integer tokenExpire;

    /** refresh_token有效期（单位：天，默认3个月） */
    private Integer refreshTokenExpire;

    /** 接口重发次数（默认3次） */
    private Integer retryTimes;

    /** 接口重发间隔（单位：秒，默认60秒） */
    private Integer retryInterval;

    /** 配置创建时间 */
    private LocalDateTime createTime;

    /** 配置更新时间 */
    private LocalDateTime updateTime;
}
