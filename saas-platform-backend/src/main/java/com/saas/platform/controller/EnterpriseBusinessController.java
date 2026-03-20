package com.saas.platform.controller;

import com.saas.platform.dto.ApiResponse;
import com.saas.platform.dto.EnterpriseBusinessRequest;
import com.saas.platform.dto.EnterpriseBusinessResponse;
import com.saas.platform.service.EnterpriseBusinessService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

/**
 * 企业业务控制器
 * SaaS0001接口
 */
@Slf4j
@RestController
@RequestMapping("/restful/services/enterprise")
@RequiredArgsConstructor
@Tag(name = "企业业务接口", description = "SaaS0001接口 - 企业业务开通与变更")
public class EnterpriseBusinessController {

    private final EnterpriseBusinessService businessService;

    @PostMapping("/business")
    @Operation(summary = "企业业务开通与变更", description = "客户在SaaS应用管理平台开通或者变更应用业务，在Boss系统业务处理完成后，调用此接口向应用系统施工")
    public ApiResponse<EnterpriseBusinessResponse> handleBusiness(
            @RequestBody EnterpriseBusinessRequest request) {
        
        log.info("企业业务请求: applyno={}, opttype={}, custid={}", 
                request.getApplyno(), request.getOpttype(), request.getCustid());
        
        EnterpriseBusinessResponse response = businessService.handleBusiness(request);
        return ApiResponse.success(response);
    }
}
