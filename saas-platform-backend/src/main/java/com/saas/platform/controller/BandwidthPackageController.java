package com.saas.platform.controller;

import com.saas.platform.dto.ApiResponse;
import com.saas.platform.dto.BandwidthPackageRequest;
import com.saas.platform.service.BandwidthPackageService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

/**
 * 带宽包业务控制器
 * SaaS0002接口
 */
@Slf4j
@RestController
@RequestMapping("/restful/services/bandwidth")
@RequiredArgsConstructor
@Tag(name = "带宽包业务接口", description = "SaaS0002接口 - 带宽包业务开通")
public class BandwidthPackageController {

    private final BandwidthPackageService bandwidthPackageService;

    @PostMapping("/package")
    @Operation(summary = "带宽包业务开通", description = "处理带宽包业务开通、变更、注销")
    public ApiResponse<Map<String, String>> handlePackage(
            @RequestBody BandwidthPackageRequest request) {
        
        log.info("带宽包业务请求: applyno={}, opttype={}, custid={}", 
                request.getApplyno(), request.getOpttype(), request.getCustid());
        
        String applyno = bandwidthPackageService.handleBusiness(request);
        
        Map<String, String> result = new HashMap<>();
        result.put("applyno", applyno);
        
        return ApiResponse.success(result);
    }
}
