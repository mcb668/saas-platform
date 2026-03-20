package com.saas.platform.service;

import com.saas.platform.dto.MemberBusinessRequest;

/**
 * 成员业务服务接口
 */
public interface MemberBusinessService {

    /**
     * 处理成员业务开通
     *
     * @param request 请求参数
     * @return 申请单号
     */
    String handleBusiness(MemberBusinessRequest request);
}
