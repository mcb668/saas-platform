package com.saas.platform.service;

import com.saas.platform.dto.BandwidthPackageRequest;

/**
 * 带宽包业务服务接口
 */
public interface BandwidthPackageService {

    /**
     * 处理带宽包业务
     *
     * @param request 请求参数
     * @return 申请单号
     */
    String handleBusiness(BandwidthPackageRequest request);
}
