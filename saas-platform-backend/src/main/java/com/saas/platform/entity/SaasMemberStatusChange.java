package com.saas.platform.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 成员业务状态变更主表（SaaS0004接口）
 */
@Data
@TableName("saas_member_status_change")
public class SaasMemberStatusChange {

    @TableId(type = IdType.AUTO)
    private Long id;

    /** 申请单号 */
    private String applyno;

    /** 企业应用订单编码 */
    private String ecordercode;

    /** 操作类型（0：取消授权 1：暂停 2：恢复） */
    private Integer opttype;

    /** 企业ID */
    private Integer custid;

    /** 企业编码 */
    private String custcode;

    /** 产品编码 */
    private String productcode;

    /** 操作时间 */
    private Long operatime;

    /** 状态 */
    private Integer status;

    /** 错误信息 */
    private String errorMsg;

    /** 创建时间 */
    private LocalDateTime createTime;
}
