package com.saas.platform.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.saas.platform.entity.SaasOauthToken;
import org.apache.ibatis.annotations.Mapper;

/**
 * OAuth令牌Mapper
 */
@Mapper
public interface SaasOauthTokenMapper extends BaseMapper<SaasOauthToken> {
}
