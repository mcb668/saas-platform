package com.saas.platform.service;

import com.saas.platform.dto.UserInfoRequest;
import com.saas.platform.dto.UserInfoResponse;

/**
 * 用户信息服务接口
 */
public interface UserInfoService {

    /**
     * 获取用户基本信息
     *
     * @param request 请求参数
     * @return 用户信息
     */
    UserInfoResponse getUserInfo(UserInfoRequest request);
}
