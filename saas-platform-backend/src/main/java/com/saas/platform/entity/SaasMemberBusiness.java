package com.saas.platform.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 成员业务表（SaaS0003接口）
 */
@Data
@TableName("saas_member_business")
public class SaasMemberBusiness {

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

    /** 用户ID */
    private Integer userid;

    /** 用户名 */
    private String username;

    /** 产品编码 */
    private String productcode;

    /** 开始时间（unix毫秒） */
    private Long begintime;

    /** 结束时间（unix毫秒） */
    private Long endtime;

    /** 授权码 */
    private String authorizecode;

    /** 状态 */
    private Integer status;

    /** 错误信息 */
    private String errorMsg;

    /** 创建时间 */
    private LocalDateTime createTime;

    /** 更新时间 */
    private LocalDateTime updateTime;
}
