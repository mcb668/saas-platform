package com.saas.platform.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * SaaS接口交互日志表
 */
@Data
@TableName("saas_interface_log")
public class SaasInterfaceLog {

    @TableId(type = IdType.AUTO)
    private Long id;

    /** 接口编码（SaaS1001/SaaS2001/SaaS0001-SaaS0004） */
    private String interfaceCode;

    /** 接口请求地址 */
    private String requestUrl;

    /** 请求方法（POST/GET） */
    private String requestMethod;

    /** 请求时间戳（unix毫秒） */
    private Long timestamp;

    /** 请求签名（MD5加密后32位） */
    private String sign;

    /** 请求报文（JSON字符串） */
    private String requestBody;

    /** 应答报文（JSON字符串） */
    private String responseBody;

    /** HTTP状态码 */
    private Integer httpStatus;

    /** 接口处理耗时（单位：毫秒） */
    private Long handleTime;

    /** 错误编码（接口返回的code，成功为0） */
    private Integer errorCode;

    /** 错误信息（接口返回的msg） */
    private String errorMsg;

    /** 日志创建时间 */
    private LocalDateTime createTime;
}
