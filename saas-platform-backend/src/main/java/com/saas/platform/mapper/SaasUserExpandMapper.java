package com.saas.platform.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.saas.platform.entity.SaasUserExpand;
import org.apache.ibatis.annotations.Mapper;

/**
 * 用户扩展信息Mapper
 */
@Mapper
public interface SaasUserExpandMapper extends BaseMapper<SaasUserExpand> {
}
