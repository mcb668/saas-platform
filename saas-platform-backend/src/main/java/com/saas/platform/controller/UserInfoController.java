package com.saas.platform.controller;

import com.saas.platform.dto.ApiResponse;
import com.saas.platform.dto.UserInfoRequest;
import com.saas.platform.dto.UserInfoResponse;
import com.saas.platform.service.UserInfoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

/**
 * 用户信息控制器
 * SaaS2001接口
 */
@Slf4j
@RestController
@RequestMapping("/restful/services")
@RequiredArgsConstructor
@Tag(name = "用户信息接口", description = "SaaS2001接口")
public class UserInfoController {

    private final UserInfoService userInfoService;

    @GetMapping("/user/info")
    @Operation(summary = "获取用户基本信息", description = "用户从SaaS平台单点到应用系统，OAuth2鉴权成功后，调用此接口获取当前登陆用户基本信息")
    public ApiResponse<UserInfoResponse> getUserInfo(
            @RequestParam String access_token,
            @RequestParam Integer userid,
            @RequestParam(required = false) String expandkeys) {
        
        log.info("获取用户信息请求: userid={}, expandkeys={}", userid, expandkeys);
        
        UserInfoRequest request = new UserInfoRequest();
        request.setAccessToken(access_token);
        request.setUserid(userid);
        request.setExpandkeys(expandkeys);
        
        UserInfoResponse response = userInfoService.getUserInfo(request);
        return ApiResponse.success(response);
    }
}
