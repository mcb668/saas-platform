package com.saas.platform.service.impl;

import cn.hutool.core.util.StrUtil;
import com.saas.platform.dto.MemberStatusChangeRequest;
import com.saas.platform.entity.SaasMemberStatusChange;
import com.saas.platform.entity.SaasMemberStatusDetail;
import com.saas.platform.exception.SaaSException;
import com.saas.platform.mapper.SaasMemberStatusChangeMapper;
import com.saas.platform.mapper.SaasMemberStatusDetailMapper;
import com.saas.platform.service.MemberStatusChangeService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

/**
 * 成员业务状态变更服务实现
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class MemberStatusChangeServiceImpl implements MemberStatusChangeService {

    private final SaasMemberStatusChangeMapper statusChangeMapper;
    private final SaasMemberStatusDetailMapper statusDetailMapper;

    @Override
    @Transactional
    public String handleStatusChange(MemberStatusChangeRequest request) {
        // 验证必填参数
        if (StrUtil.isBlank(request.getApplyno())) {
            throw new SaaSException(400, "申请单号不能为空");
        }

        // 创建状态变更记录
        SaasMemberStatusChange statusChange = new SaasMemberStatusChange();
        statusChange.setApplyno(request.getApplyno());
        statusChange.setEcordercode(request.getEcOrderCode());
        statusChange.setOpttype(request.getOpttype());
        statusChange.setCustid(request.getCustid());
        statusChange.setCustcode(request.getCustcode());
        statusChange.setProductcode(request.getProductcode());
        statusChange.setOperatime(request.getOperatime());
        statusChange.setStatus(1);
        statusChange.setCreateTime(LocalDateTime.now());

        statusChangeMapper.insert(statusChange);

        // 保存成员状态变更详情
        if (request.getMembers() != null && !request.getMembers().isEmpty()) {
            for (MemberStatusChangeRequest.MemberStatusItem member : request.getMembers()) {
                SaasMemberStatusDetail detail = new SaasMemberStatusDetail();
                detail.setStatusChangeId(statusChange.getId());
                detail.setUserid(member.getUserid());
                detail.setOpttype(request.getOpttype());
                detail.setMemberStatus(member.getMemberstatus());
                detail.setCreateTime(LocalDateTime.now());
                statusDetailMapper.insert(detail);
            }
        }

        return request.getApplyno();
    }
}
