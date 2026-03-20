package com.saas.platform.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

import java.util.List;

/**
 * 成员业务开通请求DTO (SaaS0003)
 */
@Data
public class MemberBusinessRequest {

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

    /** 成员列表 */
    private List<MemberItem> members;

    @Data
    public static class MemberItem {
        /** 用户ID */
        private Integer userid;

        /** 用户名 */
        private String username;

        /** 开始时间（unix毫秒） */
        private Long begintime;

        /** 结束时间（unix毫秒） */
        private Long endtime;

        /** 业务列表 */
        private List<ServiceItem> services;
    }

    @Data
    public static class ServiceItem {
        /** 操作类型 */
        private Integer opttype;

        /** 服务编码 */
        private String code;

        /** 开始时间（unix毫秒） */
        private Long begintime;

        /** 结束时间（unix毫秒） */
        private Long endtime;
    }
}
