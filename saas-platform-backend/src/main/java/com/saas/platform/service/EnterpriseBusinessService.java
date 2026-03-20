package com.saas.platform.service;

import com.saas.platform.dto.EnterpriseBusinessRequest;
import com.saas.platform.dto.EnterpriseBusinessResponse;

/**
 * 企业业务服务接口
 */
public interface EnterpriseBusinessService {

    /**
     * 处理企业业务开通与变更
     *
     * @param request 请求参数
     * @return 响应结果
     */
    EnterpriseBusinessResponse handleBusiness(EnterpriseBusinessRequest request);
}
