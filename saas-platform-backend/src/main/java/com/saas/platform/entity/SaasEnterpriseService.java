package com.saas.platform.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 企业业务服务表
 */
@Data
@TableName("saas_enterprise_service")
public class SaasEnterpriseService {

    @TableId(type = IdType.AUTO)
    private Long id;

    /** 关联saas_enterprise_business.id */
    private Long businessId;

    /** 操作类型（0：开通 1：变更 2：注销） */
    private Integer opttype;

    /** 服务编码 */
    private String code;

    /** 开始时间（unix毫秒） */
    private Long begintime;

    /** 结束时间（unix毫秒） */
    private Long endtime;

    /** 状态 */
    private Integer status;

    /** 创建时间 */
    private LocalDateTime createTime;
}
