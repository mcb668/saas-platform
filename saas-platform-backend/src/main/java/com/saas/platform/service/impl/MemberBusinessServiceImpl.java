package com.saas.platform.service.impl;

import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.saas.platform.dto.MemberBusinessRequest;
import com.saas.platform.entity.SaasMemberBusiness;
import com.saas.platform.entity.SaasMemberService;
import com.saas.platform.exception.SaaSException;
import com.saas.platform.mapper.SaasMemberBusinessMapper;
import com.saas.platform.mapper.SaasMemberServiceMapper;
import com.saas.platform.service.MemberBusinessService;
import com.saas.platform.util.TokenUtil;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

/**
 * 成员业务服务实现
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class MemberBusinessServiceImpl implements MemberBusinessService {

    private final SaasMemberBusinessMapper businessMapper;
    private final SaasMemberServiceMapper serviceMapper;

    @Override
    @Transactional
    public String handleBusiness(MemberBusinessRequest request) {
        // 验证必填参数
        if (StrUtil.isBlank(request.getApplyno())) {
            throw new SaaSException(400, "申请单号不能为空");
        }

        // 处理成员列表
        if (request.getMembers() != null && !request.getMembers().isEmpty()) {
            for (MemberBusinessRequest.MemberItem member : request.getMembers()) {
                // 创建成员业务记录
                SaasMemberBusiness memberBusiness = new SaasMemberBusiness();
                memberBusiness.setApplyno(request.getApplyno());
                memberBusiness.setEcordercode(request.getEcOrderCode());
                memberBusiness.setOpttype(request.getOpttype());
                memberBusiness.setCustid(request.getCustid());
                memberBusiness.setCustcode(request.getCustcode());
                memberBusiness.setUserid(member.getUserid());
                memberBusiness.setUsername(member.getUsername());
                memberBusiness.setProductcode(request.getProductcode());
                memberBusiness.setBegintime(member.getBegintime());
                memberBusiness.setEndtime(member.getEndtime());
                memberBusiness.setAuthorizecode(TokenUtil.generateAuthorizeCode());
                memberBusiness.setStatus(1);
                memberBusiness.setCreateTime(LocalDateTime.now());
                memberBusiness.setUpdateTime(LocalDateTime.now());

                businessMapper.insert(memberBusiness);

                // 保存服务列表
                if (member.getServices() != null && !member.getServices().isEmpty()) {
                    for (MemberBusinessRequest.ServiceItem item : member.getServices()) {
                        SaasMemberService service = new SaasMemberService();
                        service.setMemberId(memberBusiness.getId());
                        service.setOpttype(item.getOpttype());
                        service.setCode(item.getCode());
                        service.setBegintime(item.getBegintime());
                        service.setEndtime(item.getEndtime());
                        service.setStatus(1);
                        service.setCreateTime(LocalDateTime.now());
                        serviceMapper.insert(service);
                    }
                }
            }
        }

        return request.getApplyno();
    }
}
