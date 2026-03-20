package com.saas.platform.util;

import cn.hutool.core.util.IdUtil;

import java.util.UUID;

/**
 * 令牌生成工具类
 */
public class TokenUtil {

    /**
     * 生成Access Token
     * 格式：UUID格式
     */
    public static String generateAccessToken() {
        return UUID.randomUUID().toString().replace("-", "");
    }

    /**
     * 生成Refresh Token
     * 格式：UUID格式
     */
    public static String generateRefreshToken() {
        return UUID.randomUUID().toString().replace("-", "");
    }

    /**
     * 生成授权码
     * 格式：UUID格式
     */
    public static String generateAuthorizeCode() {
        return IdUtil.simpleUUID();
    }

    /**
     * 生成申请单号
     * 格式：CIDC-O-[UUID]
     */
    public static String generateApplyNo() {
        return "CIDC-O-" + IdUtil.simpleUUID();
    }
}
