package com.saas.platform.controller;

import com.saas.platform.dto.ApiResponse;
import com.saas.platform.dto.MemberStatusChangeRequest;
import com.saas.platform.service.MemberStatusChangeService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

/**
 * 成员业务状态变更控制器
 * SaaS0004接口
 */
@Slf4j
@RestController
@RequestMapping("/restful/services/member/status")
@RequiredArgsConstructor
@Tag(name = "成员业务状态变更接口", description = "SaaS0004接口 - 成员业务状态变更")
public class MemberStatusChangeController {

    private final MemberStatusChangeService memberStatusChangeService;

    @PostMapping("/change")
    @Operation(summary = "成员业务状态变更", description = "处理成员业务状态变更：取消授权、暂停、恢复")
    public ApiResponse<Map<String, String>> handleStatusChange(
            @RequestBody MemberStatusChangeRequest request) {
        
        log.info("成员业务状态变更请求: applyno={}, opttype={}, custid={}", 
                request.getApplyno(), request.getOpttype(), request.getCustid());
        
        String applyno = memberStatusChangeService.handleStatusChange(request);
        
        Map<String, String> result = new HashMap<>();
        result.put("applyno", applyno);
        
        return ApiResponse.success(result);
    }
}
