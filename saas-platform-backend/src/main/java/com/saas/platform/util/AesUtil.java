package com.saas.platform.util;

import cn.hutool.core.util.HexUtil;
import cn.hutool.crypto.SecureUtil;
import cn.hutool.crypto.symmetric.AES;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.nio.charset.StandardCharsets;

/**
 * AES加密解密工具类
 * 使用AES-128-CBC加密模式
 */
public class AesUtil {

    private static final Logger log = LoggerFactory.getLogger(AesUtil.class);

    /**
     * AES加密
     *
     * @param data   待加密数据
     * @param secret 密钥（32位十六进制字符串）
     * @param iv     偏移量（16位）
     * @return 加密后的十六进制字符串
     */
    public static String encrypt(String data, String secret, String iv) {
        try {
            byte[] keyBytes = HexUtil.decodeHex(secret);
            AES aes = SecureUtil.aes(keyBytes);
            byte[] encrypted = aes.encrypt(data.getBytes(StandardCharsets.UTF_8));
            return HexUtil.encodeHexStr(encrypted);
        } catch (Exception e) {
            log.error("AES加密失败", e);
            return null;
        }
    }

    /**
     * AES解密
     *
     * @param encryptedData 加密后的十六进制字符串
     * @param secret        密钥（32位十六进制字符串）
     * @param iv            偏移量（16位）
     * @return 解密后的原始字符串
     */
    public static String decrypt(String encryptedData, String secret, String iv) {
        try {
            byte[] keyBytes = HexUtil.decodeHex(secret);
            AES aes = SecureUtil.aes(keyBytes);
            byte[] decrypted = aes.decrypt(HexUtil.decodeHex(encryptedData));
            return new String(decrypted, StandardCharsets.UTF_8);
        } catch (Exception e) {
            log.error("AES解密失败", e);
            return null;
        }
    }
}
