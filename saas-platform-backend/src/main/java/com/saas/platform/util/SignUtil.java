package com.saas.platform.util;

import cn.hutool.crypto.digest.DigestUtil;

/**
 * 签名工具类
 */
public class SignUtil {

    /**
     * 生成签名
     * 对client_id（消费方公钥）和client_key(消费方私钥)加上timestamp(时间戳)，
     * 按照对应的顺序，并按key=value方式拼接起来，然后使用MD5加密
     *
     * @param clientId    消费方公钥
     * @param clientKey   消费方私钥
     * @param timestamp   时间戳
     * @return MD5加密后的32位字符串
     */
    public static String generateSign(String clientId, String clientKey, Long timestamp) {
        String rawString = String.format("client_id=%sclient_key=%stimestamp=%d", clientId, clientKey, timestamp);
        return DigestUtil.md5Hex(rawString).toUpperCase();
    }

    /**
     * 验证签名
     *
     * @param clientId    消费方公钥
     * @param clientKey   消费方私钥
     * @param timestamp   时间戳
     * @param sign        待验证的签名
     * @return 是否验证通过
     */
    public static boolean verifySign(String clientId, String clientKey, Long timestamp, String sign) {
        String calculatedSign = generateSign(clientId, clientKey, timestamp);
        return calculatedSign.equals(sign);
    }
}
