package com.saas.platform.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

import java.util.List;

/**
 * 企业业务开通与变更请求DTO (SaaS0001)
 */
@Data
public class EnterpriseBusinessRequest {

    /** 申请单号 */
    private String applyno;

    /** 企业应用订单编码 */
    @JsonProperty("ecordercode")
    private String ecOrderCode;

    /** 操作类型（0：开通 1：变更 2：注销） */
    private Integer opttype;

    /** 是否试用（true：试用 false：非试用） */
    private Boolean trial;

    /** BOSS系统订单ID */
    @JsonProperty("bossorderid")
    private String bossOrderId;

    /** 企业ID */
    private Integer custid;

    /** 企业编码 */
    private String custcode;

    /** 注册来源（1：BBOSS 2：自服务门户） */
    private Integer registersource;

    /** 客户类型（1：个人 2：企业） */
    private Integer custtype;

    /** 企业名称 */
    private String custname;

    /** 用户ID */
    private Integer userid;

    /** 用户名 */
    private String username;

    /** 用户中文姓名 */
    private String useralias;

    /** 手机号 */
    private String mobile;

    /** 邮箱 */
    private String email;

    /** 产品编码 */
    private String productcode;

    /** 开始时间（unix毫秒） */
    private Long begintime;

    /** 结束时间（unix毫秒） */
    private Long endtime;

    /** 业务列表 */
    private List<ServiceItem> services;

    /** 产品参数列表 */
    private List<ProductPara> productparas;

    @Data
    public static class ServiceItem {
        /** 操作类型（0：新增业务 1：注销业务 2：修改业务） */
        private Integer opttype;

        /** 服务编码 */
        private String code;

        /** 开始时间（unix毫秒） */
        private Long begintime;

        /** 结束时间（unix毫秒） */
        private Long endtime;
    }

    @Data
    public static class ProductPara {
        /** 参数key */
        private String key;

        /** 参数value */
        private String value;
    }
}
