package com.saas.platform.service;

import com.saas.platform.dto.MemberStatusChangeRequest;

/**
 * 成员业务状态变更服务接口
 */
public interface MemberStatusChangeService {

    /**
     * 处理成员业务状态变更
     *
     * @param request 请求参数
     * @return 申请单号
     */
    String handleStatusChange(MemberStatusChangeRequest request);
}
