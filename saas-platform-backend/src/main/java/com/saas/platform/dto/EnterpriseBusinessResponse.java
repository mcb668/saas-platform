package com.saas.platform.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

/**
 * 企业业务开通与变更响应DTO
 */
@Data
public class EnterpriseBusinessResponse {

    /** 授权码（预开通时返回） */
    @JsonProperty("authorizecode")
    private String authorizeCode;

    /** 申请单号 */
    private String applyno;
}
