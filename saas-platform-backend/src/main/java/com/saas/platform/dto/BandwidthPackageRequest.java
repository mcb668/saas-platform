package com.saas.platform.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

import java.util.List;

/**
 * 带宽包业务请求DTO (SaaS0002)
 */
@Data
public class BandwidthPackageRequest {

    /** 申请单号 */
    private String applyno;

    /** 企业应用订单编码 */
    @JsonProperty("ecordercode")
    private String ecOrderCode;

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

    /** 服务包列表 */
    private List<ServicePackage> packages;

    @Data
    public static class ServicePackage {
        /** 服务包编码 */
        private String packagecode;

        /** BOSS订单ID */
        @JsonProperty("bossorderid")
        private String bossOrderId;
    }
}
