package com.saas.platform.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.saas.platform.entity.SaasUserInfo;
import org.apache.ibatis.annotations.Mapper;

/**
 * 用户信息Mapper
 */
@Mapper
public interface SaasUserInfoMapper extends BaseMapper<SaasUserInfo> {
}