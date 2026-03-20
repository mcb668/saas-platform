package com.saas.platform.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 企业业务表（SaaS0001接口）
 */
@Data
@TableName("saas_enterprise_business")
public class SaasEnterpriseBusiness {

    @TableId(type = IdType.AUTO)
    private Long id;

    /** 申请单号（格式：CIDC-O-[UUID]） */
    private String applyno;

    /** 企业应用订单编码（SaaS返回） */
    private String ecordercode;

    /** 操作类型（0：开通 1：变更 2：注销） */
    private Integer opttype;

    /** 是否试用（0：否 1：是） */
    private Integer trial;

    /** BOSS系统订单ID */
    private String bossorderid;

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

    /** 授权码（开通成功后SaaS返回） */
    private String authorizecode;

    /** 状态（0：待处理 1：成功 2：失败） */
    private Integer status;

    /** 错误信息 */
    private String errorMsg;

    /** 创建时间 */
    private LocalDateTime createTime;

    /** 更新时间 */
    private LocalDateTime updateTime;
}
