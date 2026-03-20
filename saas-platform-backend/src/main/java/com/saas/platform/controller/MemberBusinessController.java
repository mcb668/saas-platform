package com.saas.platform.controller;

import com.saas.platform.dto.ApiResponse;
import com.saas.platform.dto.MemberBusinessRequest;
import com.saas.platform.service.MemberBusinessService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

/**
 * 成员业务控制器
 * SaaS0003接口
 */
@Slf4j
@RestController
@RequestMapping("/restful/services/member")
@RequiredArgsConstructor
@Tag(name = "成员业务接口", description = "SaaS0003接口 - 成员业务开通")
public class MemberBusinessController {

    private final MemberBusinessService memberBusinessService;

    @PostMapping("/business")
    @Operation(summary = "成员业务开通", description = "处理成员业务开通、变更、注销")
    public ApiResponse<Map<String, String>> handleBusiness(
            @RequestBody MemberBusinessRequest request) {
        
        log.info("成员业务请求: applyno={}, opttype={}, custid={}", 
                request.getApplyno(), request.getOpttype(), request.getCustid());
        
        String applyno = memberBusinessService.handleBusiness(request);
        
        Map<String, String> result = new HashMap<>();
        result.put("applyno", applyno);
        
        return ApiResponse.success(result);
    }
}
