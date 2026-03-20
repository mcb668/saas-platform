package com.saas.platform.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.saas.platform.entity.SaasInterfaceLog;
import org.apache.ibatis.annotations.Mapper;

/**
 * 接口交互日志Mapper
 */
@Mapper
public interface SaasInterfaceLogMapper extends BaseMapper<SaasInterfaceLog> {
}
