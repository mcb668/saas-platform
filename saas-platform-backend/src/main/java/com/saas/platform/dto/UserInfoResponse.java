package com.saas.platform.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

import java.util.List;

/**
 * 用户基本信息响应DTO
 */
@Data
public class UserInfoResponse {

    /** 用户标识ID */
    private Integer userid;

    /** 企业id */
    private Integer custid;

    /** 企业编码 */
    private String custcode;

    /** 客户类型 1：个人用户 2：企业用户 */
    private Integer custtype;

    /** 用户状态 1：未激活 2：正常 3：挂起 4：已注销 5：非法 6：非法且挂起 */
    private Integer status;

    /** 用户名（加密值） */
    private String username;

    /** 用户中文姓名（加密值） */
    private String useralias;

    /** 是否管理员 */
    private Boolean isadmin;

    /** 企业名称 */
    private String entprise;

    /** 企业部门Id，多个部门使用,分割 */
    private String departments;

    /** 企业部门名称，多个部门使用,分割 */
    private String departmentnames;

    /** 用户手机号（加密值） */
    private String mobile;

    /** 用户邮箱（加密值） */
    private String email;

    /** 职位 */
    private String position;

    /** 扩展key集合 */
    @JsonProperty("expandkeys")
    private List<ExpandKey> expandKeyList;

    @Data
    public static class ExpandKey {
        /** 扩展key 头像key：headphoto */
        private String key;

        /** 扩展key对应的值 */
        private String value;
    }
}
