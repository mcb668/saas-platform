package com.saas.platform.service.impl;

import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.saas.platform.dto.EnterpriseBusinessRequest;
import com.saas.platform.dto.EnterpriseBusinessResponse;
import com.saas.platform.entity.SaasEnterpriseBusiness;
import com.saas.platform.entity.SaasEnterpriseProductPara;
import com.saas.platform.entity.SaasEnterpriseService;
import com.saas.platform.exception.SaaSException;
import com.saas.platform.mapper.SaasEnterpriseBusinessMapper;
import com.saas.platform.mapper.SaasEnterpriseProductParaMapper;
import com.saas.platform.mapper.SaasEnterpriseServiceMapper;
import com.saas.platform.service.EnterpriseBusinessService;
import com.saas.platform.util.TokenUtil;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

/**
 * 企业业务服务实现
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class EnterpriseBusinessServiceImpl implements EnterpriseBusinessService {

    private final SaasEnterpriseBusinessMapper businessMapper;
    private final SaasEnterpriseServiceMapper serviceMapper;
    private final SaasEnterpriseProductParaMapper productParaMapper;

    @Override
    @Transactional
    public EnterpriseBusinessResponse handleBusiness(EnterpriseBusinessRequest request) {
        // 1. 验证必填参数
        if (StrUtil.isBlank(request.getApplyno())) {
            throw new SaaSException(400, "申请单号不能为空");
        }

        // 2. 检查申请单号是否已存在
        SaasEnterpriseBusiness existingBusiness = businessMapper.selectOne(
                new LambdaQueryWrapper<SaasEnterpriseBusiness>()
                        .eq(SaasEnterpriseBusiness::getApplyno, request.getApplyno())
        );

        if (existingBusiness != null) {
            // 如果已存在且状态为成功，直接返回
            if (existingBusiness.getStatus() == 1) {
                EnterpriseBusinessResponse response = new EnterpriseBusinessResponse();
                response.setApplyno(request.getApplyno());
                response.setAuthorizeCode(existingBusiness.getAuthorizecode());
                return response;
            }
            // 如果已存在但状态为待处理或失败，更新记录
            return updateBusiness(existingBusiness, request);
        }

        // 3. 创建新的业务记录
        return createBusiness(request);
    }

    /**
     * 创建新业务
     */
    @Transactional
    public EnterpriseBusinessResponse createBusiness(EnterpriseBusinessRequest request) {
        // 保存主业务记录
        SaasEnterpriseBusiness business = new SaasEnterpriseBusiness();
        business.setApplyno(request.getApplyno());
        business.setEcordercode(request.getEcOrderCode());
        business.setOpttype(request.getOpttype());
        business.setTrial(request.getTrial() != null && request.getTrial() ? 1 : 0);
        business.setBossorderid(request.getBossOrderId() != null ? request.getBossOrderId() : "");
        business.setCustid(request.getCustid());
        business.setCustcode(request.getCustcode());
        business.setRegistersource(request.getRegistersource());
        business.setCusttype(request.getCusttype());
        business.setCustname(request.getCustname());
        business.setUserid(request.getUserid());
        business.setUsername(request.getUsername());
        business.setUseralias(request.getUseralias() != null ? request.getUseralias() : "");
        business.setMobile(request.getMobile());
        business.setEmail(request.getEmail());
        business.setProductcode(request.getProductcode());
        business.setBegintime(request.getBegintime());
        business.setEndtime(request.getEndtime());
        business.setStatus(1); // 成功
        business.setCreateTime(LocalDateTime.now());
        business.setUpdateTime(LocalDateTime.now());

        // 生成授权码
        String authorizeCode = TokenUtil.generateAuthorizeCode();
        business.setAuthorizecode(authorizeCode);

        businessMapper.insert(business);

        // 保存服务列表
        if (request.getServices() != null && !request.getServices().isEmpty()) {
            for (EnterpriseBusinessRequest.ServiceItem item : request.getServices()) {
                SaasEnterpriseService service = new SaasEnterpriseService();
                service.setBusinessId(business.getId());
                service.setOpttype(item.getOpttype());
                service.setCode(item.getCode());
                service.setBegintime(item.getBegintime());
                service.setEndtime(item.getEndtime());
                service.setStatus(1);
                service.setCreateTime(LocalDateTime.now());
                serviceMapper.insert(service);
            }
        }

        // 保存产品参数
        if (request.getProductparas() != null && !request.getProductparas().isEmpty()) {
            for (EnterpriseBusinessRequest.ProductPara para : request.getProductparas()) {
                SaasEnterpriseProductPara productPara = new SaasEnterpriseProductPara();
                productPara.setBusinessId(business.getId());
                productPara.setParaKey(para.getKey());
                productPara.setParaValue(para.getValue());
                productPara.setCreateTime(LocalDateTime.now());
                productParaMapper.insert(productPara);
            }
        }

        // 返回响应
        EnterpriseBusinessResponse response = new EnterpriseBusinessResponse();
        response.setApplyno(request.getApplyno());
        response.setAuthorizeCode(authorizeCode);
        return response;
    }

    /**
     * 更新已有业务
     */
    @Transactional
    public EnterpriseBusinessResponse updateBusiness(SaasEnterpriseBusiness business, EnterpriseBusinessRequest request) {
        business.setOpttype(request.getOpttype());
        business.setUpdateTime(LocalDateTime.now());
        business.setStatus(1);
        
        if (StrUtil.isBlank(business.getAuthorizecode())) {
            business.setAuthorizecode(TokenUtil.generateAuthorizeCode());
        }
        
        businessMapper.updateById(business);

        EnterpriseBusinessResponse response = new EnterpriseBusinessResponse();
        response.setApplyno(request.getApplyno());
        response.setAuthorizeCode(business.getAuthorizecode());
        return response;
    }
}
