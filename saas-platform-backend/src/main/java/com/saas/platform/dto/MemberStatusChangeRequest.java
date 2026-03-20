package com.saas.platform.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

import java.util.List;

/**
 * 成员业务状态变更请求DTO (SaaS0004)
 */
@Data
public class MemberStatusChangeRequest {

    /** 申请单号 */
    private String applyno;

    /** 企业应用订单编码 */
    @JsonProperty("ecordercode")
    private String ecOrderCode;

    /** 操作类型（0：取消授权 1：暂停 2：恢复） */
    private Integer opttype;

    /** 企业ID */
    private Integer custid;

    /** 企业编码 */
    private String custcode;

    /** 产品编码 */
    private String productcode;

    /** 操作时间（unix毫秒） */
    private Long operatime;

    /** 成员列表 */
    private List<MemberStatusItem> members;

    @Data
    public static class MemberStatusItem {
        /** 用户标识ID */
        private Integer userid;

        /** 变更后成员状态（0：取消授权 1：暂停 2：正常） */
        private Integer memberstatus;
    }
}
