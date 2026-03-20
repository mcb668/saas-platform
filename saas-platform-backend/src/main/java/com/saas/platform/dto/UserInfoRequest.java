package com.saas.platform.dto;

import lombok.Data;

/**
 * 获取用户基本信息请求DTO
 */
@Data
public class UserInfoRequest {

    /** 访问令牌 */
    private String accessToken;

    /** 用户id */
    private Integer userid;

    /** 扩展key,多个是用逗号分割 头像key：headphoto */
    private String expandkeys;
}
