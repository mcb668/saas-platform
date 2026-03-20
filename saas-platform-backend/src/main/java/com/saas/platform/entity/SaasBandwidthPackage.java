package com.saas.platform.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 带宽包业务表（SaaS0002接口）
 */
@Data
@TableName("saas_bandwidth_package")
public class SaasBandwidthPackage {

    @TableId(type = IdType.AUTO)
    private Long id;

    /** 申请单号 */
    private String applyno;

    /** 企业应用订单编码 */
    private String ecordercode;

    /** 操作类型（0：开通 1：变更 2：注销） */
    private Integer opttype;

    /** 企业ID */
    private Integer custid;

    /** 企业编码 */
    private String custcode;

    /** 产品编码 */
    private String productcode;

    /** 操作时间（unix毫秒） */
    private Long operatime;

    /** 生效时间（unix毫秒） */
    private Long effecttime;

    /** 状态（0：待处理 1：成功 2：失败） */
    private Integer status;

    /** 错误信息 */
    private String errorMsg;

    /** 创建时间 */
    private LocalDateTime createTime;

    /** 更新时间 */
    private LocalDateTime updateTime;
}
