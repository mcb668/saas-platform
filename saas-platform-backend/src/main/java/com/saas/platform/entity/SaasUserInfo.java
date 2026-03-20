package com.saas.platform.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 用户基本信息表
 */
@Data
@TableName("saas_user_info")
public class SaasUserInfo {

    @TableId(type = IdType.AUTO)
    private Long id;

    /** 用户标识ID（SaaS返回的userid） */
    private Integer userid;

    /** 企业ID（SaaS返回的custid） */
    private Integer custid;

    /** 企业编码（SaaS返回的custcode） */
    private String custcode;

    /** 客户类型（1：个人用户 2：企业用户） */
    private Integer custtype;

    /** 用户状态（1：未激活 2：正常 3：挂起 4：已注销 5：非法 6：非法且挂起） */
    private Integer status;

    /** 用户名（SaaS加密值，解密后存储） */
    private String username;

    /** 用户中文姓名（SaaS加密值，解密后存储） */
    private String useralias;

    /** 是否管理员（0：否 1：是） */
    private Integer isadmin;

    /** 企业名称（企业用户必选，个人用户可选） */
    private String enterprise;

    /** 企业部门ID（多个用,分割） */
    private String departments;

    /** 企业部门名称（多个用,分割） */
    private String departmentnames;

    /** 用户手机号（SaaS加密值，解密后存储，用于短信通知） */
    private String mobile;

    /** 用户邮箱（SaaS加密值，解密后存储，用于通知） */
    private String email;

    /** 职位 */
    private String position;

    /** 记录创建时间 */
    private LocalDateTime createTime;

    /** 记录更新时间 */
    private LocalDateTime updateTime;
}
