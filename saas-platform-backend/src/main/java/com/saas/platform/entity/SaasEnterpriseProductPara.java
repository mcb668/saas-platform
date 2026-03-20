package com.saas.platform.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 企业业务产品参数表
 */
@Data
@TableName("saas_enterprise_product_para")
public class SaasEnterpriseProductPara {

    @TableId(type = IdType.AUTO)
    private Long id;

    /** 关联saas_enterprise_business.id */
    private Long businessId;

    /** 参数key */
    private String paraKey;

    /** 参数value */
    private String paraValue;

    /** 创建时间 */
    private LocalDateTime createTime;
}
