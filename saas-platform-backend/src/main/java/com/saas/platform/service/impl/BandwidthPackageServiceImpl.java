package com.saas.platform.service.impl;

import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.saas.platform.dto.BandwidthPackageRequest;
import com.saas.platform.entity.SaasBandwidthPackage;
import com.saas.platform.entity.SaasBandwidthService;
import com.saas.platform.exception.SaaSException;
import com.saas.platform.mapper.SaasBandwidthPackageMapper;
import com.saas.platform.mapper.SaasBandwidthServiceMapper;
import com.saas.platform.service.BandwidthPackageService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

/**
 * 带宽包业务服务实现
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class BandwidthPackageServiceImpl implements BandwidthPackageService {

    private final SaasBandwidthPackageMapper packageMapper;
    private final SaasBandwidthServiceMapper serviceMapper;

    @Override
    @Transactional
    public String handleBusiness(BandwidthPackageRequest request) {
        // 验证必填参数
        if (StrUtil.isBlank(request.getApplyno())) {
            throw new SaaSException(400, "申请单号不能为空");
        }

        // 检查是否已存在
        SaasBandwidthPackage existingPackage = packageMapper.selectOne(
                new LambdaQueryWrapper<SaasBandwidthPackage>()
                        .eq(SaasBandwidthPackage::getApplyno, request.getApplyno())
        );

        if (existingPackage != null && existingPackage.getStatus() == 1) {
            return request.getApplyno();
        }

        // 创建带宽包记录
        SaasBandwidthPackage bandwidthPackage = new SaasBandwidthPackage();
        bandwidthPackage.setApplyno(request.getApplyno());
        bandwidthPackage.setEcordercode(request.getEcOrderCode());
        bandwidthPackage.setOpttype(request.getOpttype());
        bandwidthPackage.setCustid(request.getCustid());
        bandwidthPackage.setCustcode(request.getCustcode());
        bandwidthPackage.setProductcode(request.getProductcode());
        bandwidthPackage.setOperatime(request.getOperatime());
        bandwidthPackage.setEffecttime(request.getEffecttime());
        bandwidthPackage.setStatus(1);
        bandwidthPackage.setCreateTime(LocalDateTime.now());
        bandwidthPackage.setUpdateTime(LocalDateTime.now());

        packageMapper.insert(bandwidthPackage);

        // 保存服务包列表
        if (request.getPackages() != null && !request.getPackages().isEmpty()) {
            for (BandwidthPackageRequest.ServicePackage pkg : request.getPackages()) {
                SaasBandwidthService service = new SaasBandwidthService();
                service.setPackageId(bandwidthPackage.getId());
                service.setPackagecode(pkg.getPackagecode());
                service.setBossorderid(pkg.getBossOrderId());
                service.setStatus(1);
                service.setCreateTime(LocalDateTime.now());
                serviceMapper.insert(service);
            }
        }

        return request.getApplyno();
    }
}
