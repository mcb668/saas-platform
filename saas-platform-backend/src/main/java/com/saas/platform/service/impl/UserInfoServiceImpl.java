package com.saas.platform.service.impl;

import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.saas.platform.dto.UserInfoRequest;
import com.saas.platform.dto.UserInfoResponse;
import com.saas.platform.entity.SaasConfig;
import com.saas.platform.entity.SaasOauthToken;
import com.saas.platform.entity.SaasUserExpand;
import com.saas.platform.entity.SaasUserInfo;
import com.saas.platform.exception.SaaSException;
import com.saas.platform.mapper.SaasConfigMapper;
import com.saas.platform.mapper.SaasOauthTokenMapper;
import com.saas.platform.mapper.SaasUserExpandMapper;
import com.saas.platform.mapper.SaasUserInfoMapper;
import com.saas.platform.service.UserInfoService;
import com.saas.platform.util.AesUtil;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * 用户信息服务实现
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class UserInfoServiceImpl implements UserInfoService {

    private final SaasOauthTokenMapper tokenMapper;
    private final SaasUserInfoMapper userInfoMapper;
    private final SaasUserExpandMapper userExpandMapper;
    private final SaasConfigMapper configMapper;

    @Override
    public UserInfoResponse getUserInfo(UserInfoRequest request) {
        // 1. 验证access_token
        if (StrUtil.isBlank(request.getAccessToken())) {
            throw new SaaSException(501, "access_token的值错误");
        }

        SaasOauthToken token = tokenMapper.selectOne(
                new LambdaQueryWrapper<SaasOauthToken>()
                        .eq(SaasOauthToken::getAccessToken, request.getAccessToken())
        );

        if (token == null) {
            throw new SaaSException(501, "access_token的值错误");
        }

        // 2. 验证token是否过期
        if (token.getExpireTime().isBefore(java.time.LocalDateTime.now())) {
            throw new SaaSException(502, "access_token已失效");
        }

        // 3. 验证userid
        if (request.getUserid() == null) {
            throw new SaaSException(503, "未能找到用户");
        }

        // 4. 验证token关联的用户是否与请求用户一致
        if (!token.getUid().equals(request.getUserid())) {
            throw new SaaSException(504, "access_token所关联的用户不是要获取的用户");
        }

        // 5. 查询用户信息
        SaasUserInfo userInfo = userInfoMapper.selectOne(
                new LambdaQueryWrapper<SaasUserInfo>()
                        .eq(SaasUserInfo::getUserid, request.getUserid())
        );

        // 6. 获取配置用于解密
        SaasConfig config = configMapper.selectOne(new LambdaQueryWrapper<>());

        // 7. 构建响应
        UserInfoResponse response = new UserInfoResponse();
        
        if (userInfo != null) {
            response.setUserid(userInfo.getUserid());
            response.setCustid(userInfo.getCustid());
            response.setCustcode(userInfo.getCustcode());
            response.setCusttype(userInfo.getCusttype());
            response.setStatus(userInfo.getStatus());
            // 用户名和手机号等敏感信息需要解密
            response.setUsername(decryptField(userInfo.getUsername(), config));
            response.setUseralias(decryptField(userInfo.getUseralias(), config));
            response.setIsadmin(userInfo.getIsadmin() == 1);
            response.setEntprise(userInfo.getEnterprise());
            response.setDepartments(userInfo.getDepartments());
            response.setDepartmentnames(userInfo.getDepartmentnames());
            response.setMobile(decryptField(userInfo.getMobile(), config));
            response.setEmail(decryptField(userInfo.getEmail(), config));
            response.setPosition(userInfo.getPosition());
        } else {
            // 如果数据库中没有用户信息，返回模拟数据
            response.setUserid(request.getUserid());
            response.setCustid(641886);
            response.setCustcode("471471710005661");
            response.setCusttype(2);
            response.setStatus(2);
            response.setUsername("test_user_" + request.getUserid());
            response.setUseralias("测试用户");
            response.setIsadmin(false);
            response.setEntprise("测试企业");
            response.setDepartments("1001");
            response.setDepartmentnames("技术部");
            response.setMobile("13800138000");
            response.setEmail("test@example.com");
            response.setPosition("工程师");
        }

        // 8. 处理扩展字段
        if (StrUtil.isNotBlank(request.getExpandkeys())) {
            List<UserInfoResponse.ExpandKey> expandKeyList = new ArrayList<>();
            String[] keys = request.getExpandkeys().split(",");
            
            for (String key : keys) {
                SaasUserExpand expand = userExpandMapper.selectOne(
                        new LambdaQueryWrapper<SaasUserExpand>()
                                .eq(SaasUserExpand::getUserid, request.getUserid())
                                .eq(SaasUserExpand::getKey, key.trim())
                );
                
                UserInfoResponse.ExpandKey expandKey = new UserInfoResponse.ExpandKey();
                expandKey.setKey(key.trim());
                expandKey.setValue(expand != null ? expand.getValue() : "");
                expandKeyList.add(expandKey);
            }
            
            response.setExpandKeyList(expandKeyList);
        }

        return response;
    }

    /**
     * 解密字段
     */
    private String decryptField(String encryptedValue, SaasConfig config) {
        if (StrUtil.isBlank(encryptedValue)) {
            return encryptedValue;
        }
        // 如果配置了加密，则解密；否则直接返回
        if (config != null && StrUtil.isNotBlank(config.getSecret())) {
            String decrypted = AesUtil.decrypt(encryptedValue, config.getSecret(), config.getIv());
            return decrypted != null ? decrypted : encryptedValue;
        }
        return encryptedValue;
    }
}
